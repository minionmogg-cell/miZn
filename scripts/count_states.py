#!/usr/bin/env python3
"""Count blockstate combinations from registered block classes and generated variants."""
import json
import re
from pathlib import Path
from small_decor import is_small
root = Path(__file__).resolve().parents[1]
java = (root/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
assets = root/'src/main/resources/assets/mizunocraft'
explicit = re.findall(r'registerBlock\("([^"]+)", \(\) -> new (\w+)\(', java)
imported = (assets/'imported_ids.txt').read_text().splitlines()
classes = {name: cls for name, cls in explicit}
foliage_ids = set(re.findall(r'case "([^"]+)" -> true;', (root/'src/main/java/com/personal/mizunocraft/FoliageIds.java').read_text()))
attachment_ids = foliage_ids | set(re.findall(r'case "([^"]+)" -> true;', (root/'src/main/java/com/personal/mizunocraft/WallMountIds.java').read_text()))
classes.update({name: 'AttachmentModelShapeBlock' if name in attachment_ids else ('SmallModelShapeBlock' if is_small(name) else 'ModelShapeBlock') for name in imported})
assert len(classes) == len(explicit)+len(imported)
old = sum(192 if cls in ('ModelShapeBlock','SmallModelShapeBlock') else 28 if cls=='LeafBlock' else 1 for cls in classes.values())
new = sum(24 if cls in ('SmallModelShapeBlock','AttachmentModelShapeBlock') else 8 if cls=='ModelShapeBlock' else 28 if cls=='LeafBlock' else 1 for cls in classes.values())
for name, cls in classes.items():
    if cls in ('ModelShapeBlock','SmallModelShapeBlock'):
        state = json.loads((assets/'blockstates'/f'{name}.json').read_text())
        assert len(state['variants']) == (24 if cls in ('SmallModelShapeBlock','AttachmentModelShapeBlock') else 8), name
assert new <= 40000, new
print(f'Blocks: {len(classes)}; old states: {old}; new states: {new}; small props: {sum(c=="SmallModelShapeBlock" for c in classes.values())}')
