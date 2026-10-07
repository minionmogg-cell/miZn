#!/usr/bin/env python3
"""Generate six root-transform models and 24 exact vertex transforms per attachment."""
import argparse, json
from attachment_geometry import *

def write(path, value):
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(value, separators=(',', ':'))+'\n')

def main():
    parser=argparse.ArgumentParser(); parser.add_argument('--ids', nargs='*'); args=parser.parse_args()
    ids=sorted(args.ids or scoped_ids()); report={}
    for name in ids:
        source_path = SOURCES/(name+'.json')
        if source_path.is_file(): source=json.loads(source_path.read_text())
        else:
            model_path=ASSETS/'models/block/attachment_source'/(name+'.json')
            if not model_path.is_file(): model_path=ASSETS/'models/block'/(name+'.json')
            source={'kind':'furniture','floor_x':0,'ceiling_flip':False,'model':json.loads(model_path.read_text())}
        model=source['model']
        raw_name='attachment_source/'+name
        raw=dict(model); raw.pop('transform',None); raw.pop('loader',None)
        # Item-only CIT display transforms do not move world block geometry.
        raw['render_type']='minecraft:cutout'; raw.setdefault('textures',{}).setdefault('particle', next(iter(model.get('textures',{}).values()), 'minecraft:block/oak_planks'))
        for e in raw['elements']:
            for f in e['faces'].values(): f.pop('cullface',None)
        write(ASSETS/'models/block'/(raw_name+'.json'),raw)
        variants={}; states=[]; details={}; matrices={}
        vertices=[element_vertices(e) for e in model['elements']]
        for pos in POSITIONS:
            for odd in (0,1):
                mat,offset,scale=state_matrix(source,pos,odd,name)
                matrices[pos,odd]=mat
                wrapper={'parent':'mizunocraft:block/'+raw_name,'transform':{'matrix':mat},'render_type':'minecraft:cutout'}
                write(ASSETS/'models/block'/(variant_name(name,pos,odd)+'.json'), wrapper)
                details[pos+('_45' if odd else '')]={'matrix':mat,'anchor_shift_px':offset,'translation_px':[round(row[3]*16,6) for row in mat],'scale':scale}
            for yaw in range(8):
                mat=matrices[pos,yaw%2]
                variant={'model':'mizunocraft:block/'+variant_name(name,pos,yaw%2)}
                if yaw//2: variant['y']=yaw//2*90
                variants[f'yaw={yaw},attachment={pos}']=variant
                world=world_matrix(mat,yaw)
                states.append({'matrix':world,'bounds':bounds([apply(world,p) for element in vertices for p in element])})
        write(ASSETS/'blockstates'/(name+'.json'),{'variants':variants})
        write(ASSETS/'attachment_shapes'/(name+'.json'),{'passable':source['kind']=='plant','elements':vertices, 'states':states})
        report[name]={'kind':source['kind'],'elements':len(model['elements']),'states':24,'positions':details}
    write(ROOT/'attachment_transform_report.json',report)
    print(f'Attachment geometry: {len(ids)} blocks, {len(ids)*24} states; no extra state properties')
if __name__=='__main__': main()
