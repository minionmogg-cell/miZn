"""Shared geometry math, in model pixels. NeoForge root matrices use block units."""
import itertools, math
from pathlib import Path
import json
ROOT = Path(__file__).resolve().parents[1]
ASSETS = ROOT / 'src/main/resources/assets/mizunocraft'
SOURCES = ROOT / 'scripts/attachment_sources'
POSITIONS = ('floor', 'wall', 'ceiling')

def scoped_ids():
    return set(p.stem for p in SOURCES.glob('*.json'))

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

def state_matrix(source, position, odd):
    all_points = [p for e in source['model']['elements'] for p in element_vertices(e)]
    native = rotation('x', source['floor_x'])
    native_points = [[sum(native[i][j]*p[j] for j in range(3)) for i in range(3)] for p in all_points]
    b = bounds(native_points); spans=[b[i+3]-b[i] for i in range(3)]
    # Uniform scale preserves leaves, slopes and the furniture proportions.
    limits = [16, 32 if source['kind']=='furniture' else 16, 16]
    scale = min([1] + [limits[i]/spans[i] for i in range(3) if spans[i]])
    center=[(b[i]+b[i+3])/2 for i in range(3)]
    tilt = 0 if source['kind']=='furniture' else (-90 if position=='wall' else 180 if position=='ceiling' else 0)
    turn = multiply(rotation('y', -45 if odd else 0), rotation('x', tilt))
    linear = multiply(turn, native)
    linear = [[v*scale for v in row] for row in linear]
    # Start with floor geometry centred at (8, height/2, 8), then rotate about (8,8,8).
    floor_delta=[8-center[0]*scale, -b[1]*scale, 8-center[2]*scale]
    delta=[8+sum(turn[i][j]*(floor_delta[j]-8) for j in range(3)) for i in range(3)]
    mat=[linear[i]+[delta[i]/16] for i in range(3)]
    bb=bounds([apply(mat,p) for p in all_points]); shift=[0,0,0]
    if position=='floor': shift[1]=-bb[1]
    elif position=='ceiling': shift[1]=16-bb[4]
    else:
        shift[1]=(16-bb[1]-bb[4])/2
        shift[2]=16-bb[5]  # rear support face, before cardinal yaw
    for i in range(3): mat[i][3]+=shift[i]/16
    return [[round(v,10) for v in row] for row in mat], [round(v,6) for v in shift], scale

def variant_name(name, pos, odd):
    return (name if pos=='floor' else 'attachment_state/'+name+'/'+pos) + ('_y45' if odd else '')

def world_matrix(root, yaw):
    turn=rotation('y', -(yaw//2)*90)
    linear=multiply(turn,[row[:3] for row in root])
    delta=[8+sum(turn[i][j]*(root[j][3]*16-8) for j in range(3)) for i in range(3)]
    return [linear[i]+[delta[i]/16] for i in range(3)]
