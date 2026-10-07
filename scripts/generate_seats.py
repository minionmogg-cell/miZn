#!/usr/bin/env python3
"""Pick actual seat surfaces in existing furniture; bake each yaw's visible-model anchor."""
import json,re
from attachment_geometry import *

def resolve(name, seen=None):
    seen=set() if seen is None else seen
    if name in seen:raise ValueError(name)
    seen.add(name);m=json.loads((ASSETS/'models/block'/(name+'.json')).read_text())
    parent=m.get('parent','')
    if not m.get('elements') and parent.startswith('mizunocraft:block/'):
        base=resolve(parent.split('/',1)[1],seen);m={**base,**m};m['elements']=base['elements']
    return m

def transform_point(p,model,variant):
    if 'matrix' in model.get('transform',{}):p=apply(model['transform']['matrix'],p)
    # Actual blockstate transforms around block centre.
    mat=multiply(rotation('y',-variant.get('y',0)),rotation('x',-variant.get('x',0)))
    return [8+sum(mat[i][j]*(p[j]-8) for j in range(3)) for i in range(3)]

def main():
    ids=(ASSETS/'imported_ids.txt').read_text().splitlines();java=(ROOT/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text();ids+=re.findall(r'registerBlock\("([^"]+)"',java)
    candidates=sorted(n for n in set(ids) if re.search('chair|bench|stool|sofa|couch|seat|ottoman',n) and not re.search('toy|mini|doll|table',n))
    output={};report={};skipped={}
    for name in candidates:
        model=resolve(name);es=model.get('elements',[]);eligible=[]
        for i,e in enumerate(es):
            if 'up' not in e.get('faces',{}):continue
            size=[e['to'][j]-e['from'][j] for j in range(3)];rot=e.get('rotation',{})
            if size[0]>=5 and size[2]>=1.5 and size[1]<=5 and not (rot.get('axis') in ('x','z') and abs(rot.get('angle',0))>22.5):
                p=[(e['from'][0]+e['to'][0])/2,e['to'][1],(e['from'][2]+e['to'][2])/2]
                if rot:
                    origin=rot['origin'];r=rotation(rot['axis'],rot['angle']);p=[origin[j]+sum(r[j][k]*(p[k]-origin[k]) for k in range(3)) for j in range(3)]
                area=size[0]*size[2];eligible.append((i,p,area))
        if not eligible:skipped[name]='No broad upward seat surface';continue
        # Prefer the substantial sitting platform, then keep planks at the same level.
        best=max(eligible,key=lambda v:v[2]);selected=[v for v in eligible if abs(v[1][1]-best[1][1])<1.5 and v[2]>=best[2]*.12]
        if name.startswith('garden_breeze_outdoor_chair_pillow_'):
            selected=[v for v in eligible if v[0] in (3,4,5)]
        total=sum(v[2] for v in selected);anchor=[sum(v[1][j]*v[2] for v in selected)/total for j in range(3)]
        seat_bounds=bounds([p for i,_,_ in selected for p in element_vertices(es[i])]);width=seat_bounds[3]-seat_bounds[0]
        count=2 if 'bench' in name and width>=22 else 1
        offsets=[anchor] if count==1 else [[seat_bounds[0]+width*.25,anchor[1],anchor[2]],[seat_bounds[0]+width*.75,anchor[1],anchor[2]]]
        variants=json.loads((ASSETS/'blockstates'/(name+'.json')).read_text()).get('variants',{})
        states={}
        for key,v in variants.items():
            if 'attachment=' in key and 'attachment=floor' not in key:continue
            if 'face=' in key and 'face=normal' not in key:continue
            m=resolve(v['model'].split('/',1)[1])
            # For standard rewritten diagonal elements, find the same chosen indices
            # so seat anchors follow what is actually rendered, not an ideal yaw.
            points=[]
            for offset in offsets:
                if 'transform' in m:
                    p=transform_point(offset,m,v)
                elif int(re.search(r'yaw=(\d+)',key).group(1))%2:
                    # Legacy models with x/z slopes cannot represent a full yaw;
                    # use the centre of their visible seat elements.
                    boxes=[bounds(element_vertices(m['elements'][i])) for i,_,_ in selected]
                    b=bounds([q[:3] for q in boxes]+[q[3:] for q in boxes]);p=[(b[0]+b[3])/2,b[4],(b[2]+b[5])/2]
                    yaw45=rotation('y',-45)
                    difference=[offset[j]-anchor[j] for j in range(3)]
                    p=[p[j]+sum(yaw45[j][k]*difference[k] for k in range(3)) for j in range(3)]
                    p=transform_point(p,m,v)
                else:p=transform_point(offset,m,v)
                points.append([round(q/16,6) for q in p])
            states[key]=points
        if not states:skipped[name]='No upright yaw states';continue
        output[name]=states;report[name]={'seat_elements':[v[0] for v in selected],'anchor_px':anchor,'seats':count,'states':len(states)}
    (ASSETS/'seats.json').write_text(json.dumps(output,separators=(',',':'))+'\n')
    (ROOT/'seating_report.json').write_text(json.dumps({'selected':report,'skipped':skipped},indent=2)+'\n')
    print(f'Seating: {len(output)} furniture blocks, {sum(d["seats"] for d in report.values())} places; skipped {len(skipped)}')
if __name__=='__main__':main()
