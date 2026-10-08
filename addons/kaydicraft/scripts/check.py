import json
from pathlib import Path
r=Path('src/main/resources'); A=r/'assets/kaydicraft'; models=A/'models';tex=A/'textures/block';bs=A/'blockstates';errors=[];total=0
for p in (models/'block').glob('*.json'):
 d=json.load(open(p)); raw=p.read_text()
 if 'minecraft:block/' in raw: errors.append(f'vanilla model ref {p}')
 for v in d.get('textures',{}).values():
  if isinstance(v,str) and v.startswith('kaydicraft:block/') and not (tex/(v.split('/')[-1]+'.png')).exists():errors.append(f'missing {v} {p}')
for p in bs.glob('*.json'):
 d=json.load(open(p)); n=len(d.get('variants',{})); total+=n
 if n not in (8,4,16): errors.append(f'bad state count {p}:{n}')
for p in (r/'data/kaydicraft/loot_table/blocks').glob('*.json'):
 if json.load(open(p))['pools'][0]['entries'][0]['name']!='kaydicraft:'+p.stem:errors.append('bad loot '+str(p))
if errors:raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_CHECK_OK: blocks={len(list(bs.glob("*.json")))} states={total} models={len(list((models/"block").glob("*.json")))} textures={len(list(tex.glob("*.png")))}')
