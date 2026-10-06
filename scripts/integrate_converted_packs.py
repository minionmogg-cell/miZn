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

def resolved_model(pack, relative, seen=None):
    """Resolve OptiFine's relative model inheritance before writing assets."""
    seen = set() if seen is None else seen
    path = (CONVERTED / pack / relative).resolve()
    if path in seen or not path.is_file():
        raise ValueError(f'Missing or cyclic parent model: {path}')
    seen.add(path)
    model = json.loads(path.read_text())
    parent = model.get('parent', '')
    if parent.startswith('.'):
        target = (path.parent / parent).with_suffix('.json')
        if not target.is_file():
            model.pop('parent')
            return model
        inherited = resolved_model(pack, str(target.relative_to(CONVERTED / pack)), seen)
        inherited.update({key: value for key, value in model.items() if key not in ('parent', 'textures')})
        inherited['textures'] = {**inherited.get('textures', {}), **model.get('textures', {})}
        return inherited
    return model

def readable_name(block_id, pack):
    raw = block_id.removeprefix(pack + '_')
    return re.sub(r'(?<=\D)(?=\d)', ' ', raw.replace('_', ' ')).title()

def main():
    registrations=[]; tabs=[]
    names = {}
    for pack, title in PACKS:
        manifest=json.loads((CONVERTED/pack/'manifest.json').read_text())
        ids=[]; seen=set()
        for entry in manifest['blocks']:
            block_id=sid(pack,entry['id'])
            if block_id in seen: continue
            seen.add(block_id); ids.append(block_id)
            model=resolved_model(pack, entry['model'])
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
            # In the source packs #missing marks intentionally absent faces.
            # Leaving it unresolved makes mobile renderers paint them white.
            for element in model.get('elements', []):
                faces = element.get('faces', {})
                for face, definition in list(faces.items()):
                    if definition.get('texture') == '#missing':
                        del faces[face]
            used = {face.get('texture', '')[1:] for element in model.get('elements', [])
                    for face in element.get('faces', {}).values()
                    if face.get('texture', '').startswith('#')}
            fallback = next((value for value in textures.values() if isinstance(value, str) and not value.startswith('#')),
                            'minecraft:block/oak_planks')
            for key in used - textures.keys():
                textures[key] = fallback
            model['textures'] = textures
            model['render_type'] = 'minecraft:cutout'
            out_model=SRC/'models/block'/f'{block_id}.json'; out_model.write_text(json.dumps(model,separators=(',',':'))+'\n')
            (SRC/'models/item'/f'{block_id}.json').write_text(json.dumps({'parent':f'mizunocraft:block/{block_id}'})+'\n')
            (SRC/'blockstates'/f'{block_id}.json').write_text(json.dumps({'multipart':[{'apply':{'model':f'mizunocraft:block/{block_id}'}}]},separators=(',',':'))+'\n')
            # Copy referenced textures under a unique pack prefix.
            for texture in entry.get('textures',[]):
                source=CONVERTED/pack/'textures'/(re.sub(r'[^a-z0-9_.-]+','_',Path(texture).name.lower()).removesuffix('.png') + '.png')
                if source.is_file(): shutil.copy2(source,SRC/'textures/block'/f'{pack}_{source.name}')
            registrations.append((block_id,pack));
            names[block_id] = readable_name(block_id, pack)
        tabs.append((pack,title,ids))
    (SRC/'imported_ids.txt').write_text('\n'.join(block_id for block_id,_ in registrations)+'\n')
    for locale in ('en_us', 'ru_ru'):
        path = SRC / 'lang' / f'{locale}.json'
        lang = json.loads(path.read_text())
        for block_id, pack in registrations:
            lang[f'block.mizunocraft.{block_id}'] = names[block_id]
            lang[f'item.mizunocraft.{block_id}'] = names[block_id]
        path.write_text(json.dumps(lang, ensure_ascii=False, indent=2) + '\n')
    for old in (ROOT/'src/main/java/com/personal/mizunocraft').glob('*_REG_*.java'):
        old.unlink()
    (ROOT/'src/main/java/com/personal/mizunocraft/ImportedPackTabs.java').unlink(missing_ok=True)
    resize_textures()
    print(f'Integrated {len(registrations)} blocks into four private tabs')
if __name__=='__main__': main()
