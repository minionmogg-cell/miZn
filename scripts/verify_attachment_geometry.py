#!/usr/bin/env python3
"""Compare shipped model vertices with runtime shape data in every attachment/yaw.

Does not assume that the base AABB can be rotated, and never substitutes missing
model geometry with expected shape bounds. The JUnit test additionally executes
Minecraft's actual VoxelShape implementation in Actions.
"""
import argparse,json,math
from attachment_geometry import *

def main():
    parser=argparse.ArgumentParser();parser.add_argument('--ids',nargs='*');args=parser.parse_args()
    ids=sorted(args.ids or scoped_ids()); errors=[];checked=0;worst=0; rows=[]
    for name in ids:
        variants=json.loads((ASSETS/'blockstates'/(name+'.json')).read_text())['variants']
        spec=json.loads((ASSETS/'attachment_shapes'/(name+'.json')).read_text())
        assert len(variants)==24 and len(spec['states'])==24,name
        for pos in POSITIONS:
            for yaw in range(8):
                key=f'yaw={yaw},attachment={pos}';variant=variants[key]
                wrapper=json.loads((ASSETS/'models'/(variant['model'].split(':',1)[1]+'.json')).read_text())
                model=json.loads((ASSETS/'models'/(wrapper['parent'].split(':',1)[1]+'.json')).read_text())
                root=wrapper['transform']['matrix']
                turn=rotation('y',-variant.get('y',0))
                rendered=[]
                for e in model['elements']:
                    for p in element_vertices(e):
                        q=apply(root,p)
                        rendered.append([8+sum(turn[i][j]*(q[j]-8) for j in range(3)) for i in range(3)])
                mb=bounds(rendered)
                state=spec['states'][POSITIONS.index(pos)*8+yaw]
                boxes=[shape_box([apply(state['matrix'],p) for p in vertices]) for vertices in spec['elements']]
                sb=bounds([b[:3] for b in boxes]+[b[3:] for b in boxes])
                delta=max(abs(a-b) for a,b in zip(mb,sb)); worst=max(worst,delta)
                # Actual runtime algorithm is mirrored only on the shape side; model side resolves shipped references.
                if delta>.063:errors.append(f'{name} {key}: model={mb}, shape={sb}')
                if max(abs(a-b) for a,b in zip(mb,state['bounds']))>1e-5: errors.append(f'{name} {key}: stale expected bounds')
                anchor=mb[1] if pos=='floor' else mb[4]-16 if pos=='ceiling' else None
                if anchor is not None and abs(anchor)>1e-5:errors.append(f'{name} {key}: support gap {anchor}')
                if pos=='wall':
                    # Undo cardinal yaw: rear support edge must be at Z=16.
                    local=bounds([apply(root,p) for e in model['elements'] for p in element_vertices(e)])
                    if abs(local[5]-16)>1e-5: errors.append(f'{name} {key}: wall gap {local[5]-16}')
                if yaw==0 and pos=='floor':
                    for e in model['elements']:
                        if not e.get('faces'): errors.append(f'{name}: element without textured faces')
                        for face in e['faces'].values():
                            tex=face['texture'];seen=set()
                            while tex.startswith('#'):
                                if tex in seen: raise ValueError(f'Texture cycle: {name} {tex}')
                                seen.add(tex);tex=model['textures'].get(tex[1:],'')
                            if not tex: errors.append(f'{name}: missing texture slot')
                            if tex.startswith('mizunocraft:') and not (ASSETS/'textures'/(tex.split(':',1)[1]+'.png')).exists():errors.append(f'{name}: missing {tex}')
                rows.append({'id':name,'state':key,'model_bounds_px':[round(v,6) for v in mb],'shape_bounds_px':sb,'max_error_px':round(delta,6)})
                checked+=1
    (ROOT/'attachment_bounds_report.json').write_text(json.dumps({'blocks':len(ids),'states':checked,'max_error_px':worst,'errors':errors,'results':rows},separators=(',',':'))+'\n')
    print(f'Checked {len(ids)} models / {checked} states; max model/shape bound error {worst:.6f} px (flat selection thickness tolerance 0.063 px); failures: {len(errors)}')
    for row in rows:
        if row['id'] in ('vine_0','hananacraft_cabinet3') and row['state'].startswith('yaw=0,'):print(row)
    if errors: raise SystemExit('\n'.join(errors[:30]))
if __name__=='__main__':main()
