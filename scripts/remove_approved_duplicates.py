"""Remove the 17 duplicate egg/apple blocks approved for version 1.0.8."""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / "src/main/resources/assets/mizunocraft"
IDS = (
    "egg_0", "egg_2", "egg_3", "egg_4", "egg_4a", "egg_5", "egg_5a",
    "enchanted_golden_apple_0_top", "enchanted_golden_apple_0_wall",
    "golden_apple_0_top", "golden_apple_0_wall", "golden_apple_1", "golden_apple_1_top",
    "apple_0_top", "apple_0_wall", "apple_1", "apple_1_top",
)

source = ROOT / "src/main/java/com/personal/mizunocraft/MizunoCraft.java"
lines = source.read_text().splitlines(keepends=True)
for block_id in IDS:
    matches = [line for line in lines if re.search(r'(?:BLOCKS|ITEMS)\.register\("' + block_id + r'"', line)]
    if len(matches) != 2:
        raise ValueError(f"Expected block and item registration for {block_id}, got {len(matches)}")
lines = [line for line in lines if not any(re.search(r'(?:BLOCKS|ITEMS)\.register\("' + block_id + r'"', line) for block_id in IDS)]
source.write_text(''.join(lines))

for block_id in IDS:
    for folder in ('blockstates', 'models/block', 'models/item'):
        (ASSETS / folder / f'{block_id}.json').unlink()

for locale in ('en_us', 'ru_ru'):
    path = ASSETS / 'lang' / f'{locale}.json'
    data = json.loads(path.read_text())
    for block_id in IDS:
        data.pop(f'block.mizunocraft.{block_id}', None)
        data.pop(f'item.mizunocraft.{block_id}', None)
    path.write_text(json.dumps(data, ensure_ascii=False, indent=2) + '\n')

for path in (ROOT / 'src/main/resources/data').rglob('*.json'):
    data = path.read_text()
    if any(f'mizunocraft:{block_id}' in data for block_id in IDS):
        raise ValueError(f"Review reference in {path}")

print(f'Removed {len(IDS)} approved block/item pairs')
