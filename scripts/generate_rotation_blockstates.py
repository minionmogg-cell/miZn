"""Give every shaped decorative block 24 saved orientations and diagonal yaw."""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCE = '\n'.join(p.read_text() for p in (ROOT / 'src/main/java/com/personal/mizunocraft').glob('*.java'))
IDS = re.findall(r'BLOCKS\.register\("([^"]+)", \(\) -> new ModelShapeBlock', SOURCE)
IDS += (ASSETS / 'imported_ids.txt').read_text().splitlines()

for block_id in IDS:
    path = ASSETS / 'blockstates' / f'{block_id}.json'
    state = json.loads(path.read_text())
    original = state.get('variants', {})
    base = original.get('') or original.get('orientation=0,diagonal=false')
    if base is None and state.get('multipart'):
        base = state['multipart'][0]['apply']
    if base is None:
        raise ValueError(f'No base model for {block_id}')
    parts = []
    for facing, yaw in (('north', 0), ('east', 90), ('south', 180), ('west', 270)):
        apply = dict(base)
        apply['y'] = (apply.get('y', 0) + yaw) % 360
        parts.append({'when': {'facing': facing, 'orientation': '0', 'diagonal': 'false'}, 'apply': apply})
    path.write_text(json.dumps({'multipart': parts}, separators=(',', ':')) + '\n')

print(f'Generated compact blockstates for {len(IDS)} decorative blocks')
