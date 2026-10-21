"""Generate eight yaw states from base and 45-degree block models."""
import json
import re
from pathlib import Path
from small_decor import is_small
from attachment_geometry import scoped_ids, rotation

ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCE = (ROOT / 'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
IDS = re.findall(r'(?:BLOCKS\.register|registerBlock)\("([^"]+)", \(\) -> new (?:Small)?(?:ModelShapeBlock|DecorWorkbenchBlock)', SOURCE)
IDS += (ASSETS / 'imported_ids.txt').read_text().splitlines()
IDS += re.findall(r'case "([^"]+)" -> true;', (ROOT / 'src/main/java/com/personal/mizunocraft/VineDrawerIds.java').read_text())
IDS = sorted(set(IDS))
IDS.append('decor_workbench')
FOLIAGE = set(re.findall(r'case "([^"]+)" -> true;', (ROOT / 'src/main/java/com/personal/mizunocraft/FoliageIds.java').read_text()))
ATTACHMENT = FOLIAGE | set(re.findall(r'case "([^"]+)" -> true;', (ROOT / 'src/main/java/com/personal/mizunocraft/WallMountIds.java').read_text()))

def inherited_elements(model, seen=None):
    if model.get('elements'):
        return model['elements']
    parent = model.get('parent', '')
    if not parent.startswith('mizunocraft:block/'):
        return []
    name = parent.split('/', 1)[1]
    seen = set() if seen is None else seen
    if name in seen:
        raise ValueError(f'Cyclic model parent: {name}')
    seen.add(name)
    path = ASSETS / 'models/block' / (name + '.json')
    if not path.is_file():
        raise ValueError(f'Missing model parent: {path}')
    return inherited_elements(json.loads(path.read_text()), seen)


def diagonal_element(element):
    """Turn a cuboid around the block centre, retaining supported element angles."""
    from math import cos, sin, radians
    part = json.loads(json.dumps(element))
    start, end = element['from'], element['to']
    center = [(a + b) / 2 for a, b in zip(start, end)]
    size = [b - a for a, b in zip(start, end)]
    original = element.get('rotation')
    axis = original.get('axis') if original else None
    angle = original.get('angle', 0) if original else 0
    origin = original.get('origin', center) if original else center
    # The rotated cuboid centre can differ from the raw box centre.
    if axis == 'y':
        radians_old = radians(angle)
        ox, oz = center[0] - origin[0], center[2] - origin[2]
        center[0] = origin[0] + ox*cos(radians_old) + oz*sin(radians_old)
        center[2] = origin[2] - ox*sin(radians_old) + oz*cos(radians_old)
    dx, dz = center[0] - 8, center[2] - 8
    c = cos(radians(45)); sn = sin(radians(45))
    center[0], center[2] = 8 + dx*c + dz*sn, 8 - dx*sn + dz*c
    if axis in (None, 'y'):
        total = angle + 45
        quarter = round(total / 90)
        residual = total - quarter*90
        if quarter % 2:
            size[0], size[2] = size[2], size[0]
        # Existing y rotation is absorbed into the new centre and box angle.
        part['rotation'] = {'origin': center, 'axis': 'y', 'angle': residual}
    else:
        # Vanilla JSON supports one rotation axis per element. Preserve its
        # existing x/z inclination while rotating the element's location.
        moved_origin = list(origin)
        ox, oz = origin[0] - 8, origin[2] - 8
        moved_origin[0], moved_origin[2] = 8 + ox*c + oz*sn, 8 - ox*sn + oz*c
        part['rotation']['origin'] = moved_origin
    part['from'] = [round(center[i] - size[i]/2, 4) for i in range(3)]
    part['to'] = [round(center[i] + size[i]/2, 4) for i in range(3)]
    return part


TEXTURE_REPAIRS = set(json.loads((ASSETS / 'texture_repair_ids.json').read_text()))
OVERFLOW_IDS = set(json.loads((ROOT / 'yaw_overflow_ids.json').read_text()))

def has_inclined_elements(model):
    inherited = inherited_elements(model)
    elements = inherited[0] if isinstance(inherited, tuple) else inherited
    return any(isinstance(element, dict)
               and element.get('rotation', {}).get('axis') in ('x', 'z')
               for element in elements or [])

for block_id in IDS:
    if block_id in scoped_ids():
        continue
    path = ASSETS / 'blockstates' / f'{block_id}.json'
    model_path = ASSETS / 'models/block' / f'{block_id}.json'
    model = json.loads(model_path.read_text())
    diagonal = json.loads(json.dumps(model))
    elements = inherited_elements(model)
    if elements:
        diagonal['elements'] = [diagonal_element(e) for e in elements]
    elif model.get('parent') == 'mizunocraft:block/cit_generated':
        diagonal['parent'] = 'minecraft:block/block'
        plane = {'from': [0, 0, 7.99], 'to': [16, 16, 8.01],
                 'faces': {side: {'uv': [0, 0, 16, 16], 'texture': '#layer0'}
                           for side in ('north', 'south')}}
        diagonal['elements'] = [diagonal_element(plane)]
    else:
        # A small number of models inherit vanilla geometry. Their parent is
        # retained so both files resolve, even where a 45-degree JSON rewrite
        # cannot represent the inherited geometry.
        pass
    # Rotating each inclined cuboid changes its face orientation while leaving
    # UVs authored for the original slope. Rotate the complete model instead;
    # this preserves UVs and the source X/Z inclination for every such prop.
    if block_id in TEXTURE_REPAIRS or block_id in OVERFLOW_IDS or has_inclined_elements(model):
        # Transform the entire original model, preserving face UVs and every X/Z slope.
        r = rotation('y', -45)
        matrix = [r[i] + [.5 - sum(r[i][j] * .5 for j in range(3))] for i in range(3)]
        diagonal = {'parent': f'mizunocraft:block/{block_id}',
                    'transform': {'matrix': matrix}, 'render_type': 'minecraft:cutout'}
    # Imported models are validated as cutout blocks, including generated
    # diagonal variants. Keep the derived file explicit even when the source
    # model has no inclined elements and is copied above.
    diagonal['render_type'] = 'minecraft:cutout'
    diagonal_path = model_path.with_name(f'{block_id}_y45.json')
    diagonal_path.write_text(json.dumps(diagonal, separators=(',', ':')) + '\n')
    variants = {}
    faces = ('floor', 'wall', 'ceiling') if block_id in ATTACHMENT or block_id in set(re.findall(r'case "([^"]+)" -> true;', (ROOT / 'src/main/java/com/personal/mizunocraft/VineDrawerIds.java').read_text())) else (('normal', 'side', 'upside_down') if is_small(block_id) else ('normal',))
    for face in faces:
        for yaw in range(8):
            key = f'yaw={yaw}' + (f',attachment={face}' if block_id in ATTACHMENT else (f',face={face}' if is_small(block_id) else ''))
            apply = {'model': f'mizunocraft:block/{block_id}' + ('_y45' if yaw % 2 else '')}
            if yaw // 2:
                apply['y'] = (yaw // 2) * 90
            if block_id in ATTACHMENT:
                # Base attachment model is floor aligned.  Wall and ceiling
                # are explicit rotations; floor keeps the model unrotated.
                if face == 'wall':
                    apply['x'] = 90
                elif face == 'ceiling':
                    apply['x'] = 180
            elif face != 'normal':
                apply['x'] = 90 if face == 'side' else 180
            variants[key] = apply
    path.write_text(json.dumps({'variants': variants}, separators=(',', ':')) + '\n')

print(f'Generated eight yaw states and two model files for {len(IDS)} decorative blocks')
