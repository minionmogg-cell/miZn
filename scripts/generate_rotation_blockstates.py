"""Give every shaped decorative block 24 saved orientations and diagonal yaw."""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCE = '\n'.join(p.read_text() for p in (ROOT / 'src/main/java/com/personal/mizunocraft').glob('*.java'))
IDS = re.findall(r'BLOCKS\.register\("([^"]+)", \(\) -> new ModelShapeBlock', SOURCE)

for block_id in IDS:
    path = ASSETS / 'blockstates' / f'{block_id}.json'
    original = json.loads(path.read_text())['variants']
    base = original.get('') or original.get('orientation=0,diagonal=false')
    if base is None:
        raise ValueError(f'No base model for {block_id}')
    variants = {}
    for orientation in range(24):
        for diagonal in (False, True):
            key = f'orientation={orientation},diagonal={str(diagonal).lower()}'
            variants[key] = base if orientation == 0 and not diagonal else {'model': 'mizunocraft:block/rotation_empty'}
    path.write_text(json.dumps({'variants': variants}, separators=(',', ':')) + '\n')

print(f'Generated 48 saved rotation states for {len(IDS)} decorative blocks')
