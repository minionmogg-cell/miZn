"""Private source recovery. CI validates committed assets and never runs this importer."""
from pathlib import Path
import json
import re
import shutil
import zipfile

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunoblocks'
JAVA = ROOT / 'src/main/java/com/personal/mizunoblocks/MizunoBlocksAddon.java'
archives = [Path('/tmp/mz-minecraft-1.21.1.jar'), Path('/tmp/perfectparitypg-1.3.0.jar'),
            ROOT / 'source-packs/Mizunos16Craft.zip', ROOT / 'source-packs/ModernMizunos.zip']
source = {}
for archive in archives:
    with zipfile.ZipFile(archive) as pack:
        for name in pack.namelist():
            if name.startswith('assets/minecraft/') and name.endswith(('.json', '.png', '.mcmeta')):
                source[name] = pack.read(name)
ids = re.findall(r'add\("([^\"]+)"', JAVA.read_text())
aliases = {'crimson_log': 'crimson_stem', 'warped_log': 'warped_stem',
           'stripped_crimson_log': 'stripped_crimson_stem', 'stripped_warped_log': 'stripped_warped_stem',
           'deepslate_slab': 'cobbled_deepslate_slab'}
staging = ROOT / 'build/imported-assets'
staging.mkdir(parents=True, exist_ok=True)
written = set()

def write_model(reference):
    namespace, path = reference.split(':', 1) if ':' in reference else ('minecraft', reference)
    if path.startswith('builtin/'):
        return 'minecraft:' + path
    assert namespace in ('minecraft', 'mizunoblocks'), reference
    name = 'assets/minecraft/models/' + path + '.json'
    if name not in source:
        raise ValueError('Missing source model: ' + name)
    if path not in written:
        written.add(path)
        doc = json.loads(source[name])
        if 'parent' in doc:
            doc['parent'] = write_model(doc['parent'])
        for slot, texture in doc.get('textures', {}).items():
            if not texture.startswith('#'):
                texture = texture.split(':', 1)[-1]
                texture_name = 'assets/minecraft/textures/' + texture + '.png'
                if texture_name not in source:
                    raise ValueError('Missing source texture: ' + texture_name)
                dest = staging / 'textures' / (texture + '.png')
                dest.parent.mkdir(parents=True, exist_ok=True)
                dest.write_bytes(source[texture_name])
                if texture_name + '.mcmeta' in source:
                    Path(str(dest) + '.mcmeta').write_bytes(source[texture_name + '.mcmeta'])
                doc['textures'][slot] = 'mizunoblocks:' + texture
        dest = staging / 'models' / (path + '.json')
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_text(json.dumps(doc, indent=2) + '\n')
    return 'mizunoblocks:' + path

def rewrite_models(node):
    if isinstance(node, list):
        for value in node:
            rewrite_models(value)
    elif isinstance(node, dict):
        for key, value in list(node.items()):
            if key == 'model':
                node[key] = write_model(value)
            else:
                rewrite_models(value)

for block_id in ids:
    analog = aliases.get(block_id, block_id)
    name = 'assets/minecraft/blockstates/' + analog + '.json'
    if name not in source:
        raise ValueError('No vanilla/backport blockstate: ' + analog)
    state = json.loads(source[name])
    rewrite_models(state)
    path = staging / 'blockstates' / (block_id + '.json')
    path.parent.mkdir(parents=True, exist_ok=True)
    path.write_text(json.dumps(state, indent=2) + '\n')
    item = source.get('assets/minecraft/models/item/' + analog + '.json')
    doc = json.loads(item) if item else {'parent': 'block/' + analog}
    if 'parent' in doc:
        doc['parent'] = write_model(doc['parent'])
    for slot, texture in doc.get('textures', {}).items():
        if texture.startswith('#'):
            continue
        texture = texture.split(':', 1)[-1]
        name = 'assets/minecraft/textures/' + texture + '.png'
        dest = staging / 'textures' / (texture + '.png')
        dest.parent.mkdir(parents=True, exist_ok=True)
        dest.write_bytes(source[name])
        doc['textures'][slot] = 'mizunoblocks:' + texture
    dest = staging / 'models/item' / (block_id + '.json')
    dest.parent.mkdir(parents=True, exist_ok=True)
    dest.write_text(json.dumps(doc, indent=2) + '\n')

for directory in ('blockstates', 'models', 'textures'):
    target = ASSETS / directory
    if target.exists():
        shutil.rmtree(target)
    shutil.copytree(staging / directory, target)
print('Imported full vanilla/backport state templates:', len(ids), 'blocks;', len(written), 'model dependencies')
