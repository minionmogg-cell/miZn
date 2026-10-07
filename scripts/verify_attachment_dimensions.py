#!/usr/bin/env python3
"""Compare every generated state's bounds to independently transformed source vertices."""
import json,sys
from pathlib import Path
sys.path.insert(0,str(Path(__file__).resolve().parent));from attachment_geometry import *

def expected(source,pos,yaw,name):
 mat,_,scale=state_matrix(source,pos,yaw%2,name)
 world=world_matrix(mat,yaw)
 pts=[apply(world,q) for e in source['model']['elements'] for q in element_vertices(e)]
 return bounds(pts)
errors=[];checked=0;max_error=0
for p in sorted(SOURCES.glob('*.json')):
 n=p.stem;src=json.loads(p.read_text());states=json.loads((ASSETS/'attachment_shapes'/(n+'.json')).read_text())['states']
 for pi,pos in enumerate(POSITIONS):
  for yaw in range(8):
   actual=states[pi*8+yaw]['bounds'];want=expected(src,pos,yaw,n);err=max(abs(a-b) for a,b in zip(actual,want));max_error=max(max_error,err);checked+=1
   if err>.01:errors.append(f'{n} {pos} yaw={yaw}: expected={want} state={actual}')
   if pos=='floor' and abs(actual[1])>.01:errors.append(f'{n} floor bottom {actual[1]}')
   if pos=='ceiling' and abs(actual[4]-16)>.01:errors.append(f'{n} ceiling top {actual[4]}')
   if pos=='ceiling' and yaw == 0 and src['kind'] != 'furniture':
    # The source's low-Y attachment end must map to the ceiling; the free end
    # (higher source Y) must be below it. This catches an upside-down hang.
    raw=[q for e in src['model']['elements'] for q in element_vertices(e)]
    native=rotation('x',src['floor_x'])
    native_points=[[sum(native[i][j]*q[j] for j in range(3)) for i in range(3)] for q in raw]
    axis = 2 if n.endswith('_vine_8') and src.get('ceiling_x') == 90 else 1
    ymin=min(q[axis] for q in native_points); ymax=max(q[axis] for q in native_points)
    mat,_,_=state_matrix(src,pos,yaw%2,n); world=world_matrix(mat,yaw)
    low_points=[(q,t) for q,t in zip(native_points,raw) if q[axis] <= ymin+.01]
    high_points=[(q,t) for q,t in zip(native_points,raw) if q[axis] >= ymax-.01]
    low=sum(apply(world,t)[1] for q,t in low_points)/max(1,len(low_points))
    high=sum(apply(world,t)[1] for q,t in high_points)/max(1,len(high_points))
    if src.get('ceiling_attachment') == 'high':
     if high < low: errors.append(f'{n} ceiling hangs upward: attachment_y={high}, free_end_y={low}')
    elif low < high: errors.append(f'{n} ceiling hangs upward: attachment_y={low}, free_end_y={high}')
Path(ROOT/'attachment_dimension_report.json').write_text(json.dumps({'blocks':len(list(SOURCES.glob('*.json'))),'states':checked,'max_error_px':max_error,'failures':errors},indent=2)+'\n')
print(f'Compared source dimensions/transforms: {len(list(SOURCES.glob("*.json")))} blocks, {checked} states; max error {max_error:.5f}px; failures {len(errors)}')
for e in errors[:20]:print(e)
if errors:raise SystemExit(1)
