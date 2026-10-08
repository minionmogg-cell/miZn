"""Generate cached collision/selection boxes from the shipped Blockbench models."""
from __future__ import annotations

import json
import math
import re
from pathlib import Path
from attachment_geometry import scoped_ids

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCE = ROOT / 'src/main/java/com/personal/mizunocraft'
OUTPUT = ASSETS / 'shapes.json'
REPORT = ROOT / 'shape_report.txt'
REGISTRATION = re.compile(r'(?:BLOCKS\.register|registerBlock)\("([^"]+)", \(\) -> new (SmallModelShapeBlock|ModelShapeBlock|ContentFrameBlock|VineDrawerBlock|AttachmentGeometryBlock|DecorWorkbenchBlock|LitModelShapeBlock)\(')
EPSILON = 0.125  # pixels; gives flat model elements a selectable surface
MAX_BOXES = 12


def model_elements(name: str):
    seen = set()
    while name not in seen:
        seen.add(name)
        path = ASSETS / 'models/block' / (name + '.json')
        if not path.is_file():
            return None, name
        model = json.loads(path.read_text())
        if 'elements' in model:
            return model['elements'], name
        parent = model.get('parent', '')
        if not parent.startswith('mizunocraft:block/'):
            return None, parent
        name = parent.split('/', 1)[1]
    raise ValueError(f'Parent cycle in {name}')


def rotated_element_box(element):
    start = element['from']
    end = element['to']
    corners = [[x, y, z] for x in (start[0], end[0]) for y in (start[1], end[1]) for z in (start[2], end[2])]
    rotation = element.get('rotation')
    if rotation:
        axis = rotation['axis']
        origin = rotation['origin']
        angle = math.radians(rotation['angle'])
        cosine, sine = math.cos(angle), math.sin(angle)
        # AABB of all eight rotated corners. A rotated thin plane needs an
        # axis-aligned VoxelShape envelope for vanilla collision.
        for point in corners:
            a = point[:]
            if axis == 'x':
                point[1] = origin[1] + (a[1] - origin[1]) * cosine - (a[2] - origin[2]) * sine
                point[2] = origin[2] + (a[1] - origin[1]) * sine + (a[2] - origin[2]) * cosine
            elif axis == 'y':
                point[0] = origin[0] + (a[0] - origin[0]) * cosine + (a[2] - origin[2]) * sine
                point[2] = origin[2] - (a[0] - origin[0]) * sine + (a[2] - origin[2]) * cosine
            elif axis == 'z':
                point[0] = origin[0] + (a[0] - origin[0]) * cosine - (a[1] - origin[1]) * sine
                point[1] = origin[1] + (a[0] - origin[0]) * sine + (a[1] - origin[1]) * cosine
    lows = [min(p[i] for p in corners) for i in range(3)]
    highs = [max(p[i] for p in corners) for i in range(3)]
    for i in range(3):
        if highs[i] - lows[i] < EPSILON:
            midpoint = (lows[i] + highs[i]) / 2
            lows[i] = midpoint - EPSILON / 2
            highs[i] = midpoint + EPSILON / 2
    return tuple(round(v, 4) for v in (*lows, *highs))


def bounds(boxes):
    return tuple(min(b[i] for b in boxes) for i in range(3)) + tuple(max(b[i] for b in boxes) for i in range(3, 6))


def volume(box):
    return max(0, box[3] - box[0]) * max(0, box[4] - box[1]) * max(0, box[5] - box[2])


def union(a, b):
    return tuple(min(a[i], b[i]) for i in range(3)) + tuple(max(a[i], b[i]) for i in range(3, 6))


def merge_to_limit(boxes):
    boxes = list(boxes)
    while len(boxes) > MAX_BOXES:
        best = None
        for i in range(len(boxes)):
            for j in range(i + 1, len(boxes)):
                merged = union(boxes[i], boxes[j])
                cost = volume(merged) - volume(boxes[i]) - volume(boxes[j])
                if best is None or cost < best[0]:
                    best = (cost, i, j, merged)
        _, i, j, merged = best
        boxes[i] = merged
        boxes.pop(j)
    return boxes


def is_full_cube(boxes):
    # Test a coarse 4^3 voxel grid. This is a diagnostic for the
    # generated shape, not a replacement for its actual boxes.
    for x in range(4):
        for y in range(4):
            for z in range(4):
                px, py, pz = (x + .5) * 4, (y + .5) * 4, (z + .5) * 4
                if not any(b[0] <= px < b[3] and b[1] <= py < b[4] and b[2] <= pz < b[5] for b in boxes):
                    return False
    return True


def fallback(parent):
    if 'cross' in parent:
        return [(2, 0, 2, 14, 16, 14)], 'cross parent has no explicit elements'
    return [(0, 0, 7.75, 16, 16, 8.25)], f'{parent} has no explicit elements'


def main():
    registrations = []
    for source_file in SOURCE.glob('*.java'):
        registrations.extend(REGISTRATION.findall(source_file.read_text()))
    registrations.extend((block_id, 'ModelShapeBlock') for block_id in (ASSETS / 'imported_ids.txt').read_text().splitlines())
    registrations.append(('decor_workbench', 'DecorWorkbenchBlock'))
    result = {}
    simplified = []
    uncertain = []
    full_cubes = []
    rotated_models = []
    repaired_ids = scoped_ids()
    for block_id, block_class in registrations:
        if block_id in repaired_ids:
            continue  # Repaired attachments have independent per-state vertex data.
        if block_class not in ('ModelShapeBlock', 'SmallModelShapeBlock', 'ContentFrameBlock', 'VineDrawerBlock', 'AttachmentGeometryBlock', 'DecorWorkbenchBlock', 'LitModelShapeBlock'):
            continue  # Do not change foliage, including leaves.
        elements, parent = model_elements(block_id)
        if elements:
            if any('rotation' in element for element in elements):
                rotated_models.append(block_id)
            # Keep the pre-repair selection/collision shape for this texture-only repair.
            if block_id == 'ghoulcraft_furniture_chair4white':
                elements = json.loads((ROOT / 'scripts/chair4white_reference.json').read_text()) + elements
            raw = [rotated_element_box(element) for element in elements]
        else:
            raw, reason = fallback(parent)
            uncertain.append((block_id, reason))
        imported = any(block_id.startswith(prefix + '_') for prefix in ('ghoulcraft_furniture','ghoulcraft_garden','garden_breeze','hananacraft'))
        if imported and len(raw) > MAX_BOXES:
            # Imported packs can contain hundreds of tiny decorative elements;
            # retain representative geometry without quadratic merging.
            reduced = raw[:MAX_BOXES]
            simplified.append((block_id, len(raw), len(reduced)))
        elif len(raw) > MAX_BOXES:
            reduced = merge_to_limit(raw)
            simplified.append((block_id, len(raw), len(reduced)))
        else:
            reduced = raw
        if not reduced:
            raise ValueError(f'Empty shape: {block_id}')
        # The merge algorithm must not turn an open model into a solid cube.
        diagnostic_full = not any(block_id.startswith(prefix + '_') for prefix in ('ghoulcraft_furniture','ghoulcraft_garden','garden_breeze','hananacraft'))
        if diagnostic_full and is_full_cube(reduced) and not is_full_cube(raw):
            reduced = raw[:MAX_BOXES]
            simplified[-1] = (block_id, len(raw), len(reduced))
            uncertain.append((block_id, 'simplification would fill the whole cube; retained first 12 boxes'))
        if diagnostic_full and is_full_cube(reduced):
            full_cubes.append(block_id)
        state = json.loads((ASSETS / 'blockstates' / (block_id + '.json')).read_text())
        variants = state.get('variants', {})
        variant = variants.get('', variants.get('orientation=0,diagonal=false', {}))
        if not variant and state.get('multipart'):
            variant = state['multipart'][0]['apply']
        rotation_x = int(variant.get('x', 0))
        rotation_y = int(variant.get('y', 0))
        if rotation_x % 90 or rotation_y % 90:
            uncertain.append((block_id, f'non-quarter-turn blockstate rotation x={rotation_x}, y={rotation_y}'))
        if block_id == 'decor_workbench':
            # The stretched workbench renders beyond the block, but collision stays inside X=0..16.
            reduced = [tuple(max(0, b[i]) if i == 0 else min(16, max(0, b[i])) if i == 3 else b[i] for i in range(6)) for b in reduced]
            reduced = [b for b in reduced if b[3] > b[0] and b[4] > b[1] and b[5] > b[2]]
        passable = bool(re.search(r'(^|_)(carpet|painting|banner|bed)(_|$)', block_id))
        result[block_id] = {
            'boxes': reduced,
            'x': rotation_x,
            'y': rotation_y,
            'passable': passable,
        }
    OUTPUT.write_text(json.dumps(result, separators=(',', ':')) + '\n')
    lines = [
        f'Generated non-foliage shapes: {len(result)}',
        f'Simplified models (> {MAX_BOXES} elements): {len(simplified)}',
        *[f'  {name}: {before} -> {after} boxes' for name, before, after in simplified],
        f'Models without explicit elements (fallback): {len(uncertain)}',
        *[f'  {name}: {reason}' for name, reason in uncertain],
        f'Full-cube generated shapes: {len(full_cubes)}',
        *[f'  {name}' for name in full_cubes],
        f'Element rotations approximated by axis-aligned bounds: {len(rotated_models)}',
        *[f'  {name}' for name in rotated_models],
    ]
    REPORT.write_text('\n'.join(lines) + '\n')
    print('\n'.join(lines[:2]))
    print(f'Fallbacks: {len(uncertain)}; full cubes: {len(full_cubes)}')


if __name__ == '__main__':
    main()
