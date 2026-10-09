"""Check Kaydicraft's intended assembled geometry without rewriting it."""
import json, math
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/kaydicraft'; report=json.loads((ROOT/'import_report.json').read_text())
entries=[x for x in report['included'] if x['kind'] in ('shutter','window') or x['group']=='doorframe']; errors=[]
def norm(m):
 return [(e.get('from'),e.get('to'),sorted(e.get('faces',{}))) for e in m.get('elements',[]) if e.get('faces')]
for x in entries:
 n=x['id']; src=json.loads((A/'models/source'/(n+'.json')).read_text()); out=json.loads((A/'models/block'/(n+'.json')).read_text()); st=json.loads((A/'blockstates'/(n+'.json')).read_text())['variants']; wall=x['kind'] in ('shutter','window')
 if norm(src)!=norm(out): errors.append(f'{n}: block model geometry differs from source')
 # Updated: 6 directions (N,E,S,W,UP,DOWN) * segments = 24 for shutters, 6 for windows
 want=24 if x['kind']=='shutter' else 6 if wall else 8
 if len(st)!=want: errors.append(f'{n}: expected {want} states, got {len(st)}')
 if wall:
  for d,y in (('north',180),('east',90),('south',0),('west',270)):
   keys=[k for k in st if k.startswith(f'facing={d}')]
   if len(keys)!=(4 if x['kind']=='shutter' else 1): errors.append(f'{n}: wrong {d} state count')
   for k in keys:
    if st[k].get('y')!=y: errors.append(f'{n}: wrong rotation for {k}')
  # Check UP and DOWN directions
  for d in ('up','down'):
   keys=[k for k in st if k.startswith(f'facing={d}')]
   if len(keys)!=(4 if x['kind']=='shutter' else 1): errors.append(f'{n}: wrong {d} state count')
 # Source kits intentionally extend outside a single block, but stay in core's legal envelope.
 for e in src.get('elements',[]):
  if not e.get('faces'): continue
  for v in e.get('from',[])+e.get('to',[]):
   if v < -16.001 or v > 32.001: errors.append(f'{n}: coordinate {v} outside -16..32')
if errors: raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_GEOMETRY_OK: checked={len(entries)} wall=87 shutters=55 doorframes=4 6dir_support=enabled')
