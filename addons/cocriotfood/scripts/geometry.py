"""Shared geometry math, in model pixels. NeoForge root matrices use block units."""
import itertools, math
from pathlib import Path
import json
ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCES = ROOT / 'scripts/attachment_sources'
POSITIONS = ('floor', 'wall', 'ceiling')

def scoped_ids():
    return set(p.stem for p in SOURCES.glob('*.json')) | {p.stem for p in (ASSETS / 'models/block').glob('*barrel*.json') if not p.stem.endswith('_y45')}

def multiply(a, b):
    return [[sum(a[i][k]*b[k][j] for k in range(3)) for j in range(3)] for i in range(3)]

def rotation(axis, angle):
    c, s = math.cos(math.radians(angle)), math.sin(math.radians(angle))
    if axis == 'x': return [[1,0,0],[0,c,-s],[0,s,c]]
    if axis == 'y': return [[c,0,s],[0,1,0],[-s,0,c]]
    return [[c,-s,0],[s,c,0],[0,0,1]]

def apply(matrix, point):
    return [sum(matrix[i][j]*point[j] for j in range(3)) + matrix[i][3]*16 for i in range(3)]

def element_vertices(e):
    points = [list(p) for p in itertools.product(*zip(e['from'], e['to']))]
    r = e.get('rotation')
    if r:
        mat = rotation(r['axis'], r['angle']); origin = r['origin']
        # Vanilla rescales perpendicular axes before rotating the element.
        scale = 1/math.cos(math.radians(r['angle'])) if r.get('rescale') else 1
        axis = 'xyz'.index(r['axis'])
        for p in points:
            q = [(p[i]-origin[i]) * (1 if i == axis else scale) for i in range(3)]
            p[:] = [origin[i]+sum(mat[i][j]*q[j] for j in range(3)) for i in range(3)]
    return points

def bounds(points):
    return [min(p[i] for p in points) for i in range(3)] + [max(p[i] for p in points) for i in range(3)]

def shape_box(points):
    b = bounds(points)
    for i in range(3):
        if b[i+3]-b[i] < .125:
            mid=(b[i+3]+b[i])/2; b[i]=mid-.0625; b[i+3]=mid+.0625
    return [round(v, 6) for v in b]

def state_matrix(source, position, odd, name=''):
    all_points = [p for e in source['model']['elements'] for p in element_vertices(e)]
    native = rotation('x', source['floor_x'])
    if position == 'wall' and (source['kind'] != 'furniture' or 'barrel' in name):
        attachment = multiply(rotation('x', -90), native)
    elif position == 'ceiling' and name.endswith('_vine_8') and source.get('ceiling_x') == 90:
        # Garden Breeze vines are authored along Z, with the attached end at
        # low Z.  +90 X maps that end to the ceiling and high Z downward.
        attachment = rotation('x', 90)
    elif position == 'ceiling' and (source['kind'] != 'furniture' or 'barrel' in name):
        # Plants that are placed on a ceiling must hang from their source
        # attachment end. This is the only family that is inverted.
        attachment = multiply(rotation('x', 180), native) if source.get('ceiling_flip', True) else native
    else:
        # Furniture keeps its normal upright orientation on every support.
        attachment = native
    linear = multiply(rotation('y', -45 if odd else 0), attachment)
    transformed = [[sum(linear[i][j] * p[j] for j in range(3)) for i in range(3)] for p in all_points]
    raw = bounds(transformed)
    target = [8, 8, 8]
    if position == 'floor':
        target[1] = -raw[1]
    elif position == 'ceiling':
        target[1] = 16 - raw[4]
    else:
        target[1] = (16 - raw[1] - raw[4]) / 2
        target[2] = 16 - raw[5]
    target[0] -= (raw[0] + raw[3]) / 2
    if position != 'wall': target[2] -= (raw[2] + raw[5]) / 2
    mat = [linear[i] + [target[i] / 16] for i in range(3)]
    return [[round(v, 10) for v in row] for row in mat], [round(v, 6) for v in target], 1.0

def variant_name(name, pos, odd):
    return (name if pos=='floor' else 'attachment_state/'+name+'/'+pos) + ('_y45' if odd else '')

def world_matrix(root, yaw):
    turn=rotation('y', -(yaw//2)*90)
    linear=multiply(turn,[row[:3] for row in root])
    delta=[8+sum(turn[i][j]*(root[j][3]*16-8) for j in range(3)) for i in range(3)]
    return [linear[i]+[delta[i]/16] for i in range(3)]
