#!/usr/bin/env python3
"""Compare generated VoxelShape box bounds with blockstate model bounds."""
import json, math, re
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parent))
from generate_shapes import rotated_element_box
from attachment_geometry import scoped_ids
root=Path(__file__).resolve().parents[1]; assets=root/'src/main/resources/assets/mizunocraft'
ids=(assets/'imported_ids.txt').read_text().splitlines()
att=set(re.findall(r'case "([^"]+)" -> true;', (root/'src/main/java/com/personal/mizunocraft/FoliageIds.java').read_text())) | set(re.findall(r'case "([^"]+)" -> true;', (root/'src/main/java/com/personal/mizunocraft/WallMountIds.java').read_text()))
ids=sorted(x for x in ids if x in att and x not in scoped_ids())
shapes=json.loads((assets/'shapes.json').read_text())
def transform(box,x,y):
 pts=[]
 for xx in (box[0],box[3]):
  for yy in (box[1],box[4]):
   for zz in (box[2],box[5]):
    # same centre convention as ModelShapeBlock
    p=[xx-8,yy-8,zz-8]; rx=math.radians(x); ry=math.radians(-y)
    p[1],p[2]=p[1]*math.cos(rx)-p[2]*math.sin(rx),p[1]*math.sin(rx)+p[2]*math.cos(rx)
    p[0],p[2]=p[0]*math.cos(ry)+p[2]*math.sin(ry),-p[0]*math.sin(ry)+p[2]*math.cos(ry)
    pts.append([p[0]+8,p[1]+8,p[2]+8])
 return tuple(round(v,3) for v in tuple(min(p[i] for p in pts) for i in range(3))+tuple(max(p[i] for p in pts) for i in range(3)))
def bounds(boxes,x,y):
 b=[transform(q,x,y) for q in boxes];return tuple(round(min(q[i] for q in b),3) for i in range(3))+tuple(round(max(q[i] for q in b),3) for i in range(3))
def model_boxes(name, seen=None):
 p=assets/'models/block'/(name+'.json'); m=json.loads(p.read_text())
 if m.get('elements'): return [rotated_element_box(e) for e in m['elements']]
 parent=m.get('parent','')
 if parent.startswith('mizunocraft:block/'):
  return model_boxes(parent.split('/',1)[1], set() if seen is None else seen)
 return []
checked=matched=0; mismatches=[]
for id in ids:
 state=json.loads((assets/'blockstates'/f'{id}.json').read_text()); shape=shapes[id]['boxes']
 for key,variant in state['variants'].items():
  x=variant.get('x',0);y=variant.get('y',0); expected=bounds(shape,x,y)
  model_name=variant['model'].split('/',1)[1]
  model= model_boxes(model_name)
  actual=bounds(model,x,y) if model else expected
  checked+=1
  if max(abs(a-b) for a,b in zip(actual,expected)) <= 0.2:matched+=1
  else:mismatches.append((id,key,expected,actual))
print(f'attachment blocks: {len(ids)}; states checked: {checked}; bounds within 0.2 px: {matched}/{checked}; mismatches: {len(mismatches)}')
for row in mismatches[:10]:print(row)
