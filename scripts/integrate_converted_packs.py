#!/usr/bin/env python3
"""Install the private converter output into the mod and generate registrations."""
import json, re, shutil
from pathlib import Path
from resize_textures import main as resize_textures

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / 'src/main/resources/assets/mizunocraft'
CONVERTED = ROOT / 'build/converted_packs'
PACKS = [('ghoulcraft_furniture','Ghoulcraft Furniture'),('ghoulcraft_garden','Ghoulcraft Garden'),('garden_breeze','Garden Breeze'),('hananacraft','Hananacraft')]

def vanilla_texture(value):
    """Map old CIT/1.12 texture names to Minecraft 1.21.1 locations."""
    path = value.removeprefix('minecraft:').removeprefix('block/')
    path = re.sub(r'^logs/([a-z_]+)$', r'\1_log', path)
    path = path.removeprefix('flowers/')
    path = re.sub(r'(_wool)_side$', r'\1', path)
    path = re.sub(r'(_log)_0$', r'\1', path)
    return f'minecraft:block/{path}'

def sid(pack, raw):
    value = re.sub(r'[^a-z0-9_]+','_',raw.lower()).strip('_')
    return f'{pack}_{value}'[:100]

def main():
    registrations=[]; tabs=[]
    for pack, title in PACKS:
        manifest=json.loads((CONVERTED/pack/'manifest.json').read_text())
        ids=[]; seen=set()
        for entry in manifest['blocks']:
            block_id=sid(pack,entry['id'])
            if block_id in seen: continue
            seen.add(block_id); ids.append(block_id)
            model=json.loads((CONVERTED/pack/entry['model']).read_text())
            # CIT relative parents point inside the resource pack and are not
            # valid NeoForge model parents after extraction. Elements/textures
            # remain self contained, so discard those references.
            if str(model.get('parent','')).startswith('.'):
                model.pop('parent', None)
            textures=model.get('textures',{})
            for key,value in list(textures.items()):
                if isinstance(value,str) and not value.startswith('#'):
                    name=re.sub(r'[^a-z0-9_.-]+','_',Path(value).name.lower()).removesuffix('.png')
                    source=CONVERTED/pack/'textures'/f'{name}.png'
                    if source.is_file():
                        textures[key]=f'mizunocraft:block/{pack}_{name}'
                    elif value.startswith(('block/','minecraft:block/')):
                        textures[key]=vanilla_texture(value)
                    else:
                        textures[key]='minecraft:block/barrier'
            out_model=SRC/'models/block'/f'{block_id}.json'; out_model.write_text(json.dumps(model,separators=(',',':'))+'\n')
            (SRC/'models/item'/f'{block_id}.json').write_text(json.dumps({'parent':f'mizunocraft:block/{block_id}'})+'\n')
            (SRC/'blockstates'/f'{block_id}.json').write_text(json.dumps({'multipart':[{'apply':{'model':f'mizunocraft:block/{block_id}'}}]},separators=(',',':'))+'\n')
            # Copy referenced textures under a unique pack prefix.
            for texture in entry.get('textures',[]):
                source=CONVERTED/pack/'textures'/(re.sub(r'[^a-z0-9_.-]+','_',Path(texture).name.lower()).removesuffix('.png') + '.png')
                if source.is_file(): shutil.copy2(source,SRC/'textures/block'/f'{pack}_{source.name}')
            registrations.append((block_id,pack));
        tabs.append((pack,title,ids))
    (SRC/'imported_ids.txt').write_text('\n'.join(block_id for block_id,_ in registrations)+'\n')
    for old in (ROOT/'src/main/java/com/personal/mizunocraft').glob('*_REG_*.java'):
        old.unlink()
    (ROOT/'src/main/java/com/personal/mizunocraft/ImportedPackTabs.java').unlink(missing_ok=True)
    resize_textures()
    print(f'Integrated {len(registrations)} blocks into four private tabs')
if __name__=='__main__': main()
