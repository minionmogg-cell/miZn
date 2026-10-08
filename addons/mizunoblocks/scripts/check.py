from pathlib import Path
import json
import re

root = Path(__file__).resolve().parents[1]
resources = root / 'src/main/resources'
assets = resources / 'assets/mizunoblocks'
java = (root / 'src/main/java/com/personal/mizunoblocks/MizunoBlocksAddon.java').read_text()
ids = re.findall(r'add\("([^\"]+)"', java)
assert len(ids) == 267 and len(set(ids)) == 267
for folder in ('recipe', 'recipes'):
    assert not (resources / 'data/mizunoblocks' / folder).exists(), 'Ordinary crafting recipes forbidden'

outputs = []
for group in ('stone', 'furniture', 'glass'):
    tag = json.loads((resources / 'data/mizunocraft/tags/block/decor_outputs' / f'{group}.json').read_text())
    assert tag['replace'] is False
    outputs.extend(tag['values'])
assert len(outputs) == len(set(outputs)) == len(ids)
assert set(outputs) == {'mizunoblocks:' + i for i in ids}
assert 'category(id)' in java and 'ModList.get().isLoaded("perfectparitypg")' in java

for block_id in ids:
    ref = 'mizunoblocks:' + block_id
    assert (assets / 'blockstates' / f'{block_id}.json').is_file(), block_id
    assert (assets / 'models/item' / f'{block_id}.json').is_file(), block_id
    loot = json.loads((resources / 'data/mizunoblocks/loot_table/blocks' / f'{block_id}.json').read_text())
    pools = loot['pools']
    assert len(pools) == 1 and pools[0]['rolls'] == 1, block_id
    pool = pools[0]
    self_drop = {'type': 'minecraft:item', 'name': ref}
    if block_id.endswith('_door'):
        assert pool['entries'] == [self_drop], block_id
        assert {'condition': 'minecraft:block_state_property', 'block': ref,
                'properties': {'half': 'lower'}} in pool['conditions'], block_id
        assert len(pool['conditions']) == 2, block_id
    elif block_id.endswith('_slab'):
        assert len(pool['entries']) == 1, block_id
        alternatives = pool['entries'][0]
        assert alternatives['type'] == 'minecraft:alternatives', block_id
        double, single = alternatives['children']
        assert single == self_drop, block_id
        assert double['name'] == ref and double['type'] == 'minecraft:item', block_id
        assert double['functions'] == [{'function': 'minecraft:set_count', 'count': 2}], block_id
        assert double['conditions'] == [{'condition': 'minecraft:block_state_property',
                                         'block': ref, 'properties': {'type': 'double'}}], block_id
    else:
        assert pool['entries'] == [self_drop], block_id

# Check every addon model and texture reference, including inherited models.
def check_references(node):
    if isinstance(node, list):
        for value in node:
            check_references(value)
    elif isinstance(node, dict):
        for key, value in node.items():
            if key in ('parent', 'model') and isinstance(value, str) and value.startswith('mizunoblocks:'):
                path = assets / 'models' / (value.split(':', 1)[1] + '.json')
                assert path.is_file(), str(path)
            elif key == 'textures' and isinstance(value, dict):
                for texture in value.values():
                    if isinstance(texture, str) and texture.startswith('mizunoblocks:'):
                        path = assets / 'textures' / (texture.split(':', 1)[1] + '.png')
                        assert path.is_file(), str(path)
            else:
                check_references(value)

for directory in ('blockstates', 'models/block', 'models/item'):
    for path in (assets / directory).glob('*.json'):
        check_references(json.loads(path.read_text()))
print('Mizuno Blocks checks passed: 267 blocks; runtime state count is verified by the dedicated-server log; category tags, loot conditions and model dependencies verified')
