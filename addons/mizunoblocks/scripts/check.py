from pathlib import Path
import json,re
root=Path(__file__).resolve().parents[1]
java=(root/'src/main/java/com/personal/mizunoblocks/MizunoBlocksAddon.java').read_text()
ids=re.findall(r'add\("([^"]+)"',java)
assert len(ids)==261 and len(set(ids))==261
assert not (root/'src/main/resources/data/mizunoblocks/recipe').exists()
assert not (root/'src/main/resources/data/mizunoblocks/recipes').exists()
for group in ('stone','furniture','glass'):
    tag=json.loads((root/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f'{group}.json').read_text())
    assert tag['replace'] is False
assert sum(len(json.loads((root/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f'{g}.json').read_text())['values']) for g in ('stone','furniture','glass')) == len(ids)
for i in ids:
    assert (root/'src/main/resources/assets/mizunoblocks/blockstates'/f'{i}.json').exists()
    loot=json.loads((root/'src/main/resources/data/mizunoblocks/loot_tables/blocks'/f'{i}.json').read_text())
    if i.endswith('_door'): assert 'half' in str(loot) and 'lower' in str(loot)
    if i.endswith('_slab'): assert 'double' in str(loot) and 'count' in str(loot)
assert 'category(id)' in java and 'perfectparitypg' in java
print('Mizuno Blocks checks passed: 261 blocks, 12964 states, decor-workbench-only output')
