"""Check the model, blockstate, and atlas paths used by registered blocks."""
import json
import re
from pathlib import Path
from small_decor import is_small
from attachment_geometry import scoped_ids, variant_name
REPAIRED = scoped_ids()

root = Path(__file__).resolve().parents[1]
assets = root / 'src/main/resources/assets/mizunocraft'
source = '\n'.join(p.read_text() for p in (root / 'src/main/java/com/personal/mizunocraft').glob('*.java'))
imported_ids = (assets / 'imported_ids.txt').read_text().splitlines()
shape_ids_pending = {'decor_workbench'} | set(re.findall(r'new (?:Small)?(?:ModelShapeBlock|VineDrawerBlock|AttachmentGeometryBlock|DecorWorkbenchBlock|LitModelShapeBlock)\("([^"]+)"', source)) | set(imported_ids)
foliage_ids = set(re.findall(r'case "([^"]+)" -> true;', (root / 'src/main/java/com/personal/mizunocraft/FoliageIds.java').read_text()))
attachment_ids = REPAIRED | foliage_ids | set(re.findall(r'case "([^"]+)" -> true;', (root / 'src/main/java/com/personal/mizunocraft/WallMountIds.java').read_text()))
block_ids = re.findall(r'(?:BLOCKS\.register|registerBlock)\("([^"]+)"', source) + imported_ids
item_ids = re.findall(r'(?:ITEMS\.register|registerItem)\("([^"]+)"', source) + imported_ids
errors = []

if set(block_ids) != set(item_ids) - {'rotation_key'}:
    errors.append('Registered blocks and items differ, excluding rotation key')

main_java = (root / 'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
if main_java.find('registerImportedPacks();') < 0 or main_java.find('registerImportedPacks();') > main_java.find('BLOCKS.register(bus);'):
    errors.append('Imported DeferredRegister entries must be added before registry bus attachment')
if len(imported_ids) != len(set(imported_ids)):
    errors.append('Duplicate imported IDs')
categories = ('furniture','plants','textiles','frames','kitchen_food','lighting','decor','workbench_tools','stone_metal','misc')
for category in categories:
    if f'registerCategoryTab("{category}"' not in main_java:
        errors.append(f'Missing creative category tab for {category}')
if len(categories) > 12:
    errors.append('Too many creative tabs')

for block_id in block_ids:
    state_path = assets / 'blockstates' / f'{block_id}.json'
    model_path = assets / 'models/block' / f'{block_id}.json'
    item_path = assets / 'models/item' / f'{block_id}.json'
    for path in (state_path, model_path, item_path):
        if not path.is_file():
            errors.append(f'Missing {path.relative_to(root)}')
    if state_path.is_file():
        state = json.loads(state_path.read_text())
        applies = list(state.get('variants', {}).values()) + [part.get('apply', {}) for part in state.get('multipart', [])]
        for apply in applies:
            for variant in (apply if isinstance(apply, list) else [apply]):
                reference = variant.get('model', '')
                if reference != reference.lower():
                    errors.append(f'Uppercase blockstate model path: {block_id}: {reference}')
                if reference.startswith('mizunocraft:block/'):
                    target = assets / 'models/block' / (reference.split('/', 1)[1] + '.json')
                    if not target.is_file():
                        errors.append(f'Missing blockstate model: {block_id}: {reference}')
        expected = f'mizunocraft:block/{block_id}'
        variants = state.get('variants', {})
        base_key = 'yaw=0,attachment=floor' if block_id in attachment_ids else ('yaw=0,face=normal' if is_small(block_id) else 'yaw=0')
        base = variants.get(base_key, variants.get('', {}))
        if base.get('model') != expected:
            errors.append(f'Bad blockstate model: {block_id}')
        if block_id in shape_ids_pending:
            expected_variants = {f'yaw={yaw}' + (f',attachment={face}' if block_id in attachment_ids else (f',face={face}' if is_small(block_id) else ''))
                                 for yaw in range(8)
                                 for face in (('floor', 'wall', 'ceiling') if block_id in attachment_ids else (('normal', 'side', 'upside_down') if is_small(block_id) else ('normal',)))}
            if set(variants) != expected_variants:
                errors.append(f'Decorative blockstate has missing or extra variants: {block_id}')
            for key, value in variants.items():
                yaw = int(re.search(r'yaw=(\d+)', key).group(1))
                expected_model = f'mizunocraft:block/{block_id}' + ('_y45' if yaw % 2 else '')
                if block_id in REPAIRED:
                    pos = re.search(r'attachment=([a-z]+)', key).group(1)
                    expected_model = 'mizunocraft:block/' + variant_name(block_id, pos, yaw % 2)
                if value.get('model') != expected_model or value.get('y', 0) != yaw // 2 * 90 or value.get('x', 0) % 90:
                    errors.append(f'Bad yaw model: {block_id}: {key}')
    if item_path.is_file():
        item = json.loads(item_path.read_text())
        if item.get('parent') != f'mizunocraft:block/{block_id}' and 'textures' not in item:
            errors.append(f'Bad item model: {block_id}')

models = list((assets / 'models').rglob('*.json'))
for model_path in models:
    for element in json.loads(model_path.read_text()).get('elements', []):
        if not 1 <= len(element.get('faces', {})) <= 6:
            errors.append(f'Invalid Minecraft element face count: {model_path.relative_to(root)}')

texture_cache = {}
def inherited_textures(path, visiting=None):
    if path in texture_cache:
        return texture_cache[path]
    visiting = set() if visiting is None else visiting
    if path in visiting:
        errors.append(f'Cyclic model parent: {path.name}')
        return {}
    visiting.add(path)
    model = json.loads(path.read_text())
    result = {}
    parent = model.get('parent', '')
    if parent.startswith('mizunocraft:'):
        target = assets / 'models' / (parent.split(':', 1)[1] + '.json')
        if target.is_file():
            result.update(inherited_textures(target, visiting))
    result.update(model.get('textures', {}))
    texture_cache[path] = result
    visiting.remove(path)
    return result

for path in models:
    if path.name != path.name.lower() or any(c.isupper() for c in path.relative_to(assets).as_posix()):
        errors.append(f'Uppercase model path: {path.relative_to(assets)}')
    model = json.loads(path.read_text())
    if path.parent.name == 'block':
        available = inherited_textures(path)
        for element in model.get('elements', []):
            for face in element.get('faces', {}).values():
                slot = face.get('texture', '')
                if slot.startswith('#') and slot[1:] not in available:
                    errors.append(f'Undefined inherited texture slot: {path.name}: {slot}')
    if path.parent.name == 'block' and path.stem in imported_ids:
        if model.get('render_type') != 'minecraft:cutout':
            errors.append(f'Missing cutout render type: {path.name}')
        if not model.get('elements') and not model.get('parent'):
            errors.append(f'Empty imported block model: {path.name}')
        textures = model.get('textures', {})
        for element in model.get('elements', []):
            for face in element.get('faces', {}).values():
                slot = face.get('texture', '')
                if slot.startswith('#') and slot[1:] not in textures:
                    errors.append(f'Undefined texture slot: {path.name}: {slot}')
    parent = model.get('parent', '')
    if parent.startswith('mizunocraft:'):
        target = assets / 'models' / (parent.split(':', 1)[1] + '.json')
        if not target.is_file():
            errors.append(f'Missing parent {parent} in {path.name}')
    for texture in model.get('textures', {}).values():
        if texture != texture.lower():
            errors.append(f'Uppercase texture path: {path.name}: {texture}')
        if texture.startswith('#'):
            continue
        if texture != texture.strip():
            errors.append(f'Invalid whitespace in {path.name}: {texture!r}')
        if texture.startswith('mizunocraft:'):
            rel = texture.split(':', 1)[1]
            if not rel.startswith(('block/', 'item/')):
                errors.append(f'Texture outside block/item atlas: {path.name}: {texture}')
            if not (assets / 'textures' / (rel + '.png')).is_file():
                errors.append(f'Missing texture {path.name}: {texture}')
        elif ':' in texture and not re.fullmatch(r'[a-z0-9_.-]+:[a-z0-9/._-]+', texture):
            errors.append(f'Invalid texture location {path.name}: {texture}')
        if texture.startswith('minecraft:block/') and re.search(r'/(?:logs|flowers)/|_wool_side$|_log_0$', texture):
            errors.append(f'Legacy vanilla texture path: {path.name}: {texture}')

leaves = set(re.findall(r'(?:BLOCKS\.register|registerBlock)\("([^"]+)", \(\) -> new LeafBlock', source))
tag_path = root / 'src/main/resources/data/minecraft/tags/block/leaves.json'
tag = json.loads(tag_path.read_text())
tag_ids = {value.split(':', 1)[1] for value in tag['values']}
if leaves != tag_ids:
    errors.append('Leaf block registrations and Minecraft leaves tag differ')

shape_ids = {'decor_workbench'} | set(re.findall(r'new (?:Small)?(?:ModelShapeBlock|ContentFrameBlock|VineDrawerBlock|AttachmentGeometryBlock|DecorWorkbenchBlock|LitModelShapeBlock)\("([^"]+)"', source)) | set(imported_ids)
shape_data = json.loads((assets / 'shapes.json').read_text())
if shape_ids - REPAIRED != set(shape_data):
    errors.append('Generated shapes and shaped block registrations differ')
if shape_ids & leaves:
    errors.append('Leaf blocks must not use generated shapes')
for block_id, data in shape_data.items():
    boxes = data.get('boxes', [])
    if not boxes or len(boxes) > 12:
        errors.append(f'Empty or overly complex shape: {block_id}')
    for box in boxes:
        if len(box) != 6 or any(box[i] >= box[i + 3] for i in range(3)):
            errors.append(f'Invalid box: {block_id}: {box}')

if errors:
    raise SystemExit('\n'.join(errors[:50]) + f'\nTotal errors: {len(errors)}')
print(f'Checked {len(block_ids)} blocks, {len(models)} models, {len(shape_data)} legacy shapes, and {len(leaves)} leaves')
