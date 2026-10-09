import json
from pathlib import Path
r=Path('src/main/resources'); A=r/'assets/kaydicraft'; models=A/'models'; tex=A/'textures/block'; bs=A/'blockstates'; errors=[]
report=json.loads(Path('kaydicraft_report.json').read_text()); expected=set()
for x in json.loads(Path('import_report.json').read_text())['included']:
    if x['kind'] in ('shutter','window') or x['group']=='doorframe': expected.add(x['id'])
actual={p.stem for p in bs.glob('*.json')}
if actual != expected: errors.append(f'block ID set mismatch expected={len(expected)} actual={len(actual)}')
for p in models.joinpath('block').glob('*.json'):
 d=json.loads(p.read_text()); raw=p.read_text()
 if 'minecraft:block/' in raw: errors.append(f'vanilla model ref {p}')
 for v in d.get('textures',{}).values():
  if isinstance(v,str) and v.startswith('kaydicraft:block/') and not (tex/(v.split('/')[-1]+'.png')).exists(): errors.append(f'missing {v} {p}')
total=0
for p in bs.glob('*.json'):
 d=json.loads(p.read_text()); n=len(d.get('variants',{})); total+=n
 is_shutter=p.stem in {x['id'] for x in json.loads(Path('import_report.json').read_text())['included'] if x['kind']=='shutter'}
 is_wall=p.stem in {x['id'] for x in json.loads(Path('import_report.json').read_text())['included'] if x['kind'] in ('shutter','window')}
 # Updated: 6 directions (N,E,S,W,UP,DOWN) * 4 segments = 24 for shutters
 # 6 directions * 1 = 6 for windows and doorframes
 wanted=24 if is_shutter else 6 if is_wall else 8
 if n != wanted: errors.append(f'bad state count {p}:{n} expected={wanted}')
for p in (r/'data/kaydicraft/loot_table/blocks').glob('*.json'):
 if json.loads(p.read_text())['pools'][0]['entries'][0]['name']!='kaydicraft:'+p.stem: errors.append('bad loot '+str(p))
if report['blocks'] != len(expected) or report['wall_blocks'] != 87: errors.append('report count mismatch')
if errors: raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_CHECK_OK: blocks={len(actual)} states={total} models={len(list(models.joinpath("block").glob("*.json")))} textures={len(list(tex.glob("*.png")))}')
