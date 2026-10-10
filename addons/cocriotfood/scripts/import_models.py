#!/usr/bin/env python3
"""Import pristine Cocricot models into the addon.

Reads the Cocricot resource pack, resolves each blockstate's canonical
(first-listed) variant model, walks cocricot-namespaced parent chains,
retargets texture references to the addon namespace and stores flattened
standalone models in assets/cocriotfood/models/source. The two flat
cross-models (apple basket, softcream) are skipped: they carry no
collision geometry and the port ships only collidable blocks.
Run once; generate.py treats the output as committed, immutable sources.
"""
import json, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
PACK = ROOT.parent.parent / 'cocricot_forMOD-1.20.4-snapshot1.1.1.zip'
NS = 'cocriotfood'
SRC = 'cocricot'
zp = zipfile.ZipFile(PACK)

ids = sorted(p[len('assets/cocricot/blockstates/'):-5] for p in zp.namelist()
             if p.startswith('assets/cocricot/blockstates/')
             and (p.split('/')[-1].startswith('food_')
                  or p.split('/')[-1].startswith('menu_')
                  or p.split('/')[-1].startswith('panrack')))

def model(ref):
    return json.loads(zp.read('assets/cocricot/models/block/%s.json' % ref.split('/')[-1]))

# Vanilla block/block display: applied when the cocricot chain has none, so
# item forms (creative tab, hands) render at a sane size instead of raw cubes.
VANILLA_DISPLAY = {
    'thirdperson_righthand': {'rotation': [75, 45, 0], 'translation': [0, 2.5, 0], 'scale': [0.375, 0.375, 0.375]},
    'thirdperson_lefthand': {'rotation': [75, 45, 0], 'translation': [0, 2.5, 0], 'scale': [0.375, 0.375, 0.375]},
    'firstperson_righthand': {'rotation': [0, 45, 0], 'scale': [0.4, 0.4, 0.4]},
    'firstperson_lefthand': {'rotation': [0, 225, 0], 'scale': [0.4, 0.4, 0.4]},
    'ground': {'translation': [0, 3, 0], 'scale': [0.25, 0.25, 0.25]},
    'gui': {'rotation': [30, 225, 0], 'scale': [0.625, 0.625, 0.625]},
    'fixed': {'scale': [0.5, 0.5, 0.5]},
}

def flatten(ref):
    m = model(ref)
    elements = list(m.get('elements', []))
    textures = dict(m.get('textures', {}))
    render = m.get('render_type')
    display = m.get('display')
    par = m.get('parent')
    while par and par.startswith(SRC + ':'):
        try:
            pm = model(par)
        except KeyError:
            break
        if not elements and pm.get('elements'):
            elements = pm['elements']
        textures = {**pm.get('textures', {}), **textures}
        render = render or pm.get('render_type')
        display = display or pm.get('display')
        par = pm.get('parent')
    return {'elements': elements, 'textures': textures,
            'render_type': render or 'minecraft:cutout',
            'display': display or VANILLA_DISPLAY}

def canonical(bid):
    """First variant model of the blockstate, flattened over parents."""
    bs = json.loads(zp.read('assets/cocricot/blockstates/%s.json' % bid))
    v = list(bs['variants'].values())[0]
    ref = v[0]['model'] if isinstance(v, list) else v['model']
    return flatten(ref)

def retarget(m):
    out = {}
    for k, v in m['textures'].items():
        if isinstance(v, str):
            if ':' not in v:
                v = SRC + ':' + v
            if v.startswith(SRC + ':'):
                v = NS + ':' + v[len(SRC) + 1:]
        out[k] = v
    m['textures'] = out
    return m

def merge_halves(low, up):
    """Cocricot panrack is a two-block column: lower and upper halves
    each modelled in 0..16. Merge into one standalone model."""
    els = [dict(e) for e in low['elements']]
    for e in up['elements']:
        e = dict(e)
        e['from'] = [e['from'][0], e['from'][1] + 16, e['from'][2]]
        e['to'] = [e['to'][0], e['to'][1] + 16, e['to'][2]]
        if 'rotation' in e:
            e['rotation'] = dict(e['rotation'])
            e['rotation']['origin'] = [e['rotation']['origin'][0],
                                       e['rotation']['origin'][1] + 16,
                                       e['rotation']['origin'][2]]
        els.append(e)
    return els

imported = {}
for bid in ids:
    if bid == 'panrack':
        full = canonical('panrack')          # chain carries the textures
        low = flatten(SRC + ':block/panrack_l')
        up = flatten(SRC + ':block/panrack_u')
        m = retarget(dict(full, elements=merge_halves(low, up)))
    elif bid == 'panrack_empty':
        full = canonical('panrack_empty')
        low = flatten(SRC + ':block/panrack_empty_l')
        up = flatten(SRC + ':block/panrack_empty_u')
        m = retarget(dict(full, elements=merge_halves(low, up)))
    else:
        m = retarget(canonical(bid))
    if not m['elements']:
        print('skip (no geometry):', bid)
        continue
    imported[bid] = m

# The original food_bread_woodtray picks one of five models at random on
# placement. Ship each variant as its own standalone block instead.
for suffix in ('1', '2', '3', '4'):
    bid = 'food_bread_woodtray' + suffix
    try:
        m = retarget(flatten(SRC + ':block/' + bid))
    except KeyError:
        print('no variant model:', bid)
        continue
    if m['elements']:
        imported[bid] = m

src_dir = ROOT / 'src/main/resources/assets' / NS / 'models/source'
src_dir.mkdir(parents=True, exist_ok=True)
tex_needed = set()
for bid, m in imported.items():
    (src_dir / (bid + '.json')).write_text(json.dumps(m, indent=1) + '\n')
    for v in m['textures'].values():
        if isinstance(v, str) and v.startswith(NS + ':block/'):
            tex_needed.add(v[len(NS + ':block/'):])

tex_dir = ROOT / 'src/main/resources/assets' / NS / 'textures/block'
tex_dir.mkdir(parents=True, exist_ok=True)
missing = []
for name in sorted(tex_needed):
    try:
        (tex_dir / (name + '.png')).write_bytes(
            zp.read('assets/%s/textures/block/%s.png' % (SRC, name)))
    except KeyError:
        missing.append(name)
# stone_color_darkbrown exists nowhere (used only as food_steak's particle);
# fall back to the steak texture so the model has no dangling reference.
for name in missing:
    for path in src_dir.glob('*.json'):
        m = json.loads(path.read_text())
        changed = False
        for k, v in m['textures'].items():
            if v == NS + ':block/' + name:
                m['textures'][k] = NS + ':block/food_steak'
                changed = True
        if changed:
            path.write_text(json.dumps(m, indent=1) + '\n')
    print('fell back particle texture:', name)
print('imported %d blocks, %d textures' % (len(imported), len(tex_needed)))
if missing:
    print('MISSING textures:', missing)
