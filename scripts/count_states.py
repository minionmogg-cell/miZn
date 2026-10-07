"""Count registered runtime state combinations, including all attachment subclasses."""
import json,re
from pathlib import Path
from small_decor import is_small
from attachment_geometry import scoped_ids
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/mizunocraft';SOURCE=ROOT/'src/main/java/com/personal/mizunocraft'
s=(SOURCE/'MizunoCraft.java').read_text();explicit=dict(re.findall(r'registerBlock\("([^"]+)",\s*\(\) -> new (\w+)\(',s));imported=(A/'imported_ids.txt').read_text().splitlines()
def cases(name):return set(re.findall(r'case "([^"]+)"', (SOURCE/(name+'.java')).read_text()))
repaired=scoped_ids();vine=cases('VineDrawerIds');attachment=cases('FoliageIds')|cases('WallMountIds')
classes=dict(explicit)
for name in imported:
 classes[name]='AttachmentGeometryBlock' if name in repaired else 'VineDrawerBlock' if name in vine else 'AttachmentModelShapeBlock' if name in attachment else 'SmallModelShapeBlock' if is_small(name) else 'ModelShapeBlock'
assert len(classes)==len(explicit)+len(imported)
counts={};total=0
for name,cls in classes.items():
 count=24 if cls in ('AttachmentGeometryBlock','VineDrawerBlock','AttachmentModelShapeBlock','SmallModelShapeBlock') else 8 if cls in ('ModelShapeBlock','ContentFrameBlock') else 28 if cls=='LeafBlock' else 1
 if cls in ('AttachmentGeometryBlock','VineDrawerBlock','AttachmentModelShapeBlock','SmallModelShapeBlock','ModelShapeBlock','ContentFrameBlock'):
  actual=len(json.loads((A/'blockstates'/(name+'.json')).read_text())['variants'])
  assert actual==count,(name,count,actual)
 total+=count;counts[cls]=counts.get(cls,0)+1
assert total<=30000,total
print(f'Blocks: {len(classes)}; runtime states: {total}; repaired attachments: {len(repaired)} (24 per block); classes: {counts}')
(ROOT/'state_count_report.json').write_text(json.dumps({'blocks':len(classes),'states':total,'classes':counts},indent=2)+'\n')
