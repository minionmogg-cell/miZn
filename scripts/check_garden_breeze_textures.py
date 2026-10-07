import json
from pathlib import Path
root=Path(__file__).resolve().parents[1];a=root/'src/main/resources/assets/mizunocraft';errors=[]
def textures(path,seen=None):
 seen=set() if seen is None else seen
 if path in seen: raise ValueError(path)
 seen.add(path);m=json.loads(path.read_text());result={};parent=m.get('parent','')
 if parent.startswith('mizunocraft:'):result.update(textures(a/'models'/(parent.split(':',1)[1]+'.json'),seen))
 result.update(m.get('textures',{}));return result
for p in a.glob('models/block/garden_breeze_outdoor_chair_pillow_*.json'):
 available=textures(p)
 for slot in ('0','1','particle'):
  t=available.get(slot,'')
  if not t: errors.append(f'{p.name}: missing {slot}')
  elif t.startswith('mizunocraft:') and not (a/'textures'/(t.split(':',1)[1]+'.png')).is_file():errors.append(f'{p.name}: missing {t}')
if errors: raise SystemExit('\n'.join(errors))
print(f'Checked {len(list(a.glob("models/block/garden_breeze_outdoor_chair_pillow_*.json")))} outdoor pillow chair models and inherited texture slots')
