"""Check model-derived seating scope, every upright yaw and distinct bench slots."""
import json,math,re
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/mizunocraft'
data=json.loads((A/'seats.json').read_text());report=json.loads((ROOT/'seating_report.json').read_text());states=places=0
for name,entries in data.items():
 assert re.search('chair|stool|bench|sofa|seat|ottoman|couch',name),name
 assert not (name.startswith('garden_breeze_outdoor_chair_') and 'pillow' not in name),name
 variants=json.loads((A/'blockstates'/(name+'.json')).read_text())['variants']
 expected={key for key in variants if ('face=' not in key or 'face=normal' in key) and ('attachment=' not in key or 'attachment=floor' in key)}
 assert set(entries)==expected and len(entries)==8,name
 for key,points in entries.items():
  assert points and all(len(point)==3 and all(math.isfinite(v) for v in point) for point in points),name
  assert all(-2<=v<=4 for p in points for v in p),name
  if len(points)>1:assert math.dist(points[0],points[1])>.5,(name,key,'overlapping bench seats')
  states+=1;places+=len(points)
assert len([n for n in data if n.startswith('garden_breeze_outdoor_chair_pillow_')])==11
assert not report['skipped']
print(f'Validated seats: {len(data)} blocks, {states} yaw states, {places} transformed sitting locations; outdoor pillow chairs: 11')
