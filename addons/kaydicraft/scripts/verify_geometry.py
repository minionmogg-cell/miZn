"""Validate Kaydicraft model/state orientation and support alignment."""
import json, math, re
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/kaydicraft'; report=json.loads((ROOT/'import_report.json').read_text())
entries=[x for x in report['included'] if x['kind'] in ('shutter','window') or x['group'] in ('banister_railings','stair_railings')]
errors=[]
def boxes(model):
 out=[]
 for e in model.get('elements',[]):
  if e.get('faces'):
   a=e['from'];b=e['to'];out.append((min(a[0],b[0]),min(a[1],b[1]),min(a[2],b[2]),max(a[0],b[0]),max(a[1],b[1]),max(a[2],b[2])))
 return out
def rotate(b,y):
 ang=math.radians(-y); c=math.cos(ang);s=math.sin(ang); pts=[]
 for x in (b[0],b[3]):
  for z in (b[2],b[5]): pts.append((c*(x-8)-s*(z-8)+8,s*(x-8)+c*(z-8)+8))
 return min(x for x,z in pts),b[1],min(z for x,z in pts),max(x for x,z in pts),b[4],max(z for x,z in pts)
for x in entries:
 n=x['id']; p=A/'models/block'/f'{n}.json'; m=json.loads(p.read_text()); bb=boxes(m)
 if not bb: errors.append(f'{n}: no visible model elements'); continue
 st=json.loads((A/'blockstates'/f'{n}.json').read_text())['variants']
 expected=4 if x['kind'] in ('shutter','window') else 8
 if len(st)!=expected: errors.append(f'{n}: expected {expected} states, got {len(st)}')
 if x['kind'] in ('shutter','window'):
  ys={'facing=north':180,'facing=east':90,'facing=south':0,'facing=west':270}
  for key,y in ys.items():
   if key not in st or st[key].get('y',0)!=y: errors.append(f'{n}: bad {key} rotation')
   rb=[rotate(b,y) for b in bb]
   lo=min(b[2] for b in rb); hi=max(b[5] for b in rb); lx=min(b[0] for b in rb); hx=max(b[3] for b in rb)
   edge={'facing=south':abs(lo-0),'facing=north':abs(hi-16),'facing=east':abs(lx-0),'facing=west':abs(hx-16)}[key]
   if edge>0.01: errors.append(f'{n}: {key} back edge not flush ({edge:.3f}px)')
 else:
  for y in range(8):
   key=f'yaw={y}'
   if key not in st: errors.append(f'{n}: missing {key}')
   if y%2==0 and st.get(key,{}).get('y',0)!=(y//2)*90: errors.append(f'{n}: bad cardinal yaw')
 # legal JSON coordinate envelope after any supplied root transform
 for q in bb:
  if any(v < -16.001 or v > 32.001 for v in q): errors.append(f'{n}: source geometry outside -16..32: {q}')
if errors: raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_GEOMETRY_OK: checked={len(entries)} wall={sum(x["kind"] in ("shutter","window") for x in entries)} rail={sum(x["kind"] not in ("shutter","window") for x in entries)}')
