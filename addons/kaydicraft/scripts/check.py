import json,re
from pathlib import Path
r=Path('src/main/resources'); models=r/'assets/kaydicraft/models/block'; tex=r/'assets/kaydicraft/textures'; bs=r/'assets/kaydicraft/blockstates'
errors=[]
for p in models.glob('*.json'):
 d=json.load(open(p))
 raw=p.read_text()
 if 'minecraft:' in raw: errors.append(f'minecraft texture/model ref: {p}')
 for v in d.get('textures',{}).values():
  if isinstance(v,str) and v.startswith('kaydicraft:block/') and not (tex/'block'/(v.split('/')[-1]+'.png')).exists(): errors.append(f'missing texture {v} in {p}')
for p in bs.glob('*.json'):
 d=json.load(open(p));
 if len(d.get('variants',{}))!=8: errors.append(f'state count {p}')
if errors: raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_CHECK_OK: models={len(list(models.glob("*.json")))} blockstates={len(list(bs.glob("*.json")))} textures={len(list(tex.rglob("*.png")))}')
