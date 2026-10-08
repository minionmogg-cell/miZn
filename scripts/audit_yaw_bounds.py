#!/usr/bin/env python3
"""Check legal JSON element coordinates for all registered yaw variants."""
import hashlib
import json
from pathlib import Path

from attachment_geometry import ASSETS

ROOT = Path(__file__).resolve().parents[1]
MODELS = ASSETS / 'models/block'
STATES = ASSETS / 'blockstates'
BASELINE = ROOT / 'yaw_unaffected_digest.txt'
FIXED_IDS = set(json.loads((ROOT / 'yaw_overflow_ids.json').read_text()))
FIXED_IDS.update(json.loads((ROOT / 'yaw_intentional_ids.json').read_text()))

def bad_coordinates(model):
    return any(not -16 <= value <= 32
               for element in model.get('elements', [])
               for side in ('from', 'to') for value in element[side])

def digest(path):
    actual = hashlib.sha256(path.read_bytes()).hexdigest()
    # Explicit texture/model repair: verify the new bytes, then retain the original
    # aggregate baseline so all other models and every blockstate remain protected.
    repairs = json.loads((ROOT / 'approved_model_repairs.json').read_text())
    approved = repairs.get(str(path.relative_to(ROOT)))
    if approved:
        if actual != approved['repaired_sha256']:
            raise SystemExit('Approved repaired model changed: ' + str(path))
        return approved['baseline_sha256']
    return actual

def main():
    affected = {}
    unaffected = {}
    checked = 0
    for path in sorted(STATES.glob('*.json')):
        base_path = MODELS / f'{path.stem}.json'
        if not base_path.exists(): continue
        variants = json.loads(path.read_text()).get('variants', {})
        yaws = {int(key.split(',', 1)[0][4:]) for key in variants if key.startswith('yaw=')}
        if yaws != set(range(8)): continue
        checked += 1
        base = json.loads(base_path.read_text())
        names = {yaw: {spec['model'].split(':block/', 1)[1]
                      for key, spec in variants.items() if key.startswith(f'yaw={yaw},') or key == f'yaw={yaw}'}
                 for yaw in range(8)}
        broken = []
        for yaw, variants_for_yaw in names.items():
            for name in variants_for_yaw:
                model = json.loads((MODELS / f'{name}.json').read_text())
                if bad_coordinates(model): broken.append(yaw)
        if broken:
            elements = base.get('elements', [])
            affected[path.stem] = {
                'bad_yaws': sorted(set(broken)),
                'element_count': len(elements),
                'inclined_elements': sum(e.get('rotation', {}).get('axis') in ('x', 'z') for e in elements),
                'rescale_elements': sum(bool(e.get('rotation', {}).get('rescale')) for e in elements),
                'base_out_of_range': bad_coordinates(base),
            }
        if not any(path.stem == fixed or (fixed.endswith('_') and path.stem.startswith(fixed[:-1])) for fixed in FIXED_IDS):
            unaffected[str(path.relative_to(ROOT))] = digest(path)
            for name in sorted(set.union(*names.values())):
                if any(name == fixed or (fixed.endswith('_') and name.startswith(fixed[:-1])) for fixed in FIXED_IDS):
                    continue
                candidate = MODELS / f'{name}.json'
                unaffected[str(candidate.relative_to(ROOT))] = digest(candidate)
    aggregate = hashlib.sha256()
    for path, sha in sorted(unaffected.items()):
        aggregate.update(path.encode() + b'\0' + sha.encode() + b'\n')
    current = aggregate.hexdigest()
    if BASELINE.exists():
        if BASELINE.read_text().strip() != current:
            raise SystemExit('An unaffected blockstate or model changed')
    else:
        BASELINE.write_text(current + '\n')
    report = {'checked_blocks': checked, 'checked_yaws': checked * 8,
              'affected_count': len(affected), 'affected': affected}
    (ROOT / 'yaw_bounds_report.json').write_text(json.dumps(report, indent=2) + '\n')
    print(f'Checked {checked} blocks / {checked*8} yaw states; invalid JSON coordinates: {len(affected)} blocks')
    print('Affected IDs:', ', '.join(affected))
    return affected

if __name__ == '__main__': main()
