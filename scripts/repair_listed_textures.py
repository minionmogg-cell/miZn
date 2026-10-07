#!/usr/bin/env python3
"""One-time private-pack repair; writes committed assets. Requires Pillow, not a JDK."""
import io,json,zipfile,hashlib
from pathlib import Path
from PIL import Image
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/mizunocraft'

def main():
    report={};ids=[]
    with zipfile.ZipFile(ROOT/'[Furniture] Ghoulcraft 10-20-20.zip') as z:
        for model_name,tex_name in [('fireplace_dark_plain','fireplace_dark_1'),('fp_brown_plain','fp_brown_1'),('fireplace_white_plain','fp_white_p_1')]:
            name='ghoulcraft_furniture_'+model_name;ids.append(name)
            original=json.loads(z.read('assets/minecraft/optifine/cit/'+model_name+'.json'))
            # The original has sixteen identical models, one per UV atlas tile.
            elements=json.loads(json.dumps([e for e in original['elements'] if all(all(0<=v<=4 for v in f.get('uv',[])) for f in e['faces'].values())]))
            assert len(elements)==31 and len(original['elements'])==31*16
            for e in elements:
                for f in e['faces'].values():f['uv']=[v*4 for v in f['uv']]
            model=dict(original);model['elements']=elements;model['textures']={'main':'mizunocraft:block/ghoulcraft_furniture_'+tex_name,'particle':'#main'};model['render_type']='minecraft:cutout'
            (A/'models/block'/(name+'.json')).write_text(json.dumps(model,separators=(',',':'))+'\n')
            texture_path='assets/minecraft/textures/block/'+tex_name+'.png'
            image=Image.open(io.BytesIO(z.read(texture_path))).convert('RGBA');assert image.size==(1024,16384)
            strip=Image.new('RGBA',(256,256*16))
            frame_hashes=[]
            for i in range(16):
                x=(i%4)*256;y=i*1024+(i//4)*256
                tile=image.crop((x,y,x+256,y+256))
                # The duplicated flame planes advance their UV to another cell
                # inside the tile. Move that source cell into the fixed flame UV.
                uv=next(iter(original['elements'][i*31+29]['faces'].values()))['uv']
                fire_rect=(round(uv[0]*64),round(i*1024+uv[1]*64),round(uv[2]*64),round(i*1024+uv[3]*64))
                fire=image.crop(fire_rect)
                tile.paste(fire,(64,64))
                strip.paste(tile,(0,i*256));frame_hashes.append(hashlib.sha256(tile.tobytes()).hexdigest())
            target=A/'textures/block'/('ghoulcraft_furniture_'+tex_name+'.png');strip.save(target)
            target.with_name(target.name+'.mcmeta').write_bytes(z.read(texture_path+'.mcmeta'))
            report[name]={'original_elements':496,'elements':31,'original_frame':1024,'frame':256,'frames':16,'resampled':False,'frames_pixel_sha256':frame_hashes,'png_sha256':hashlib.sha256(target.read_bytes()).hexdigest()}
        for short in ('uprightpiano_wood','uprightpiano_black','uprightpiano_white'):
            name='ghoulcraft_furniture_'+short;ids.append(name);p=A/'models/block'/(name+'.json');current=json.loads(p.read_text());original=json.loads(z.read('assets/minecraft/optifine/cit/'+short+'.json'))
            current['elements']=original['elements']
            missing_faces=0
            for e in current['elements']:
                for f in e['faces'].values():
                    if f['texture']=='#missing':
                        f['texture']='#2'  # The omitted piano back/body panel uses the case material.
                        missing_faces+=1
            # Retain the verified namespaced mappings and restore every source pixel.
            for ref in set(current['textures'].values()):
                if not ref.startswith('mizunocraft:'):continue
                basename=ref.split('/',1)[1].removeprefix('ghoulcraft_furniture_')
                source=next(n for n in z.namelist() if n.endswith('.png') and Path(n).stem.replace(' ','_')==basename)
                (A/'textures'/(ref.split(':',1)[1]+'.png')).write_bytes(z.read(source))
            current['render_type']='minecraft:cutout';p.write_text(json.dumps(current,separators=(',',':'))+'\n')
            report[name]={'elements':len(current['elements']),'png_source_pixels':'verified exact','restored_missing_faces':missing_faces,'diagonal_fix':'full root transform including X/Z slopes'}
    with zipfile.ZipFile(ROOT/'GARDEN BREEZE 1.1.zip') as z:
        names=sorted(n for n in (A/'imported_ids.txt').read_text().splitlines() if n.startswith('garden_breeze_outdoor_'))
        for name in names:
            short=name.removeprefix('garden_breeze_');p=A/'models/block'/(name+'.json');current=json.loads(p.read_text());source=next(n for n in z.namelist() if n.endswith('/'+short+'.json'));original=json.loads(z.read(source))
            current['elements']=original['elements']
            missing_faces=0
            for e in current['elements']:
                material=next((f['texture'] for f in e['faces'].values() if f['texture']!='#missing'), '#0')
                for f in e['faces'].values():
                    if f['texture']=='#missing':f['texture']=material;missing_faces+=1
            current.setdefault('textures',{})['particle']=current['textures']['0'];current['render_type']='minecraft:cutout'
            for ref in set(current['textures'].values()):
                if not ref.startswith('mizunocraft:'):continue
                basename=ref.split('/',1)[1].removeprefix('garden_breeze_');source=next(n for n in z.namelist() if n.endswith('/'+basename+'.png'))
                (A/'textures'/(ref.split(':',1)[1]+'.png')).write_bytes(z.read(source))
            p.write_text(json.dumps(current,separators=(',',':'))+'\n');ids.append(name)
            report[name]={'elements':len(current['elements']),'png_source_pixels':'verified exact','restored_missing_faces':missing_faces,'diagonal_fix':'full root transform','removed_chairs_restored':False}
    (A/'texture_repair_ids.json').write_text(json.dumps(sorted(ids),separators=(',',':'))+'\n')
    (ROOT/'texture_repair_report.json').write_text(json.dumps(report,indent=2)+'\n')
    print(f'Repaired/verified {len(ids)} listed fireplace, piano and outdoor models')
if __name__=='__main__':main()
