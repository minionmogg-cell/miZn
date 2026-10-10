#!/usr/bin/env python3
"""Generate independent addon assets and Java from committed Cocricot sources."""
import json, math
from pathlib import Path
from geometry import element_vertices, bounds, shape_box, rotation

ROOT = Path(__file__).resolve().parents[1]
NS = 'cocriotfood'
A = ROOT / 'src/main/resources/assets' / NS
D = ROOT / 'src/main/resources/data' / NS
J = ROOT / 'src/main/java/com/personal/cocriotfood'

# Blocks registered as item racks: right-click swaps any held item onto a
# shelf via our own RightClickBlock handler, BE type and renderer.
CONTENT_FRAMES = {'panrack_empty'}
# Two-block racks: the original cocricot rack is a double block; the upper
# half ships as a paired top block so clicks and collision reach both shelves.
TWO_BLOCK = ('panrack', 'panrack_empty')


def write(p, d):
    p.parent.mkdir(parents=True, exist_ok=True)
    p.write_text(json.dumps(d, ensure_ascii=False, indent=1) + '\n')


def category(bid):
    return 'food'


def compact(points, maxboxes=12):
    if len(points) <= maxboxes:
        return [shape_box(ps) for ps in points]
    ordered = sorted(points, key=lambda ps: bounds(ps)[0] + bounds(ps)[3])
    size = math.ceil(len(ordered) / maxboxes)
    return [shape_box([p for ps in ordered[i:i + size] for p in ps])
            for i in range(0, len(ordered), size)]


def corners(lo, hi):
    return [[lo[0], lo[1], lo[2]], [lo[0], lo[1], hi[2]], [lo[0], hi[1], lo[2]],
            [lo[0], hi[1], hi[2]], [hi[0], lo[1], lo[2]], [hi[0], lo[1], hi[2]],
            [hi[0], hi[1], lo[2]], [hi[0], hi[1], hi[2]]]


def clip(elements, shift=0.0):
    """Collision boxes clipped into the own 0..16 cell."""
    out = []
    for e in elements:
        if not e.get('faces'):
            continue
        lo = [max(0.0, min(e['from'][i], e['to'][i]) - (shift if i == 1 else 0)) for i in range(3)]
        hi = [min(16.0, max(e['from'][i], e['to'][i]) - (shift if i == 1 else 0)) for i in range(3)]
        if all(hi[i] - lo[i] > 0.05 for i in range(3)):
            out.append(corners(lo, hi))
    return out


def main():
    entries = {}
    tops = {}
    java = ['package com.personal.cocriotfood;',
            'import com.personal.mizunocraft.ModelShapeBlock;',
            'import com.personal.mizunocraft.DecorWorkbenchCatalog;',
            'import net.minecraft.resources.ResourceLocation;',
            'final class GeneratedContent {',
            '    static void register() {']
    registermeta = []
    for path in sorted((A / 'models/source').glob('*.json')):
        bid = path.stem
        m = json.loads(path.read_text())
        for e in m['elements']:
            for f in e.get('faces', {}).values():
                f.pop('cullface', None)
        model = dict(m)
        upper = None
        if bid in TWO_BLOCK:
            # Like the original pack: each half renders its own slice of the
            # rack, shifted to its own 0..16 cell. The full merged model is
            # only the item/creative icon form.
            upper = [dict(e) for e in m['elements'] if e['from'][1] >= 16]
            for e in upper:
                e['from'] = [e['from'][0], e['from'][1] - 16, e['from'][2]]
                e['to'] = [e['to'][0], e['to'][1] - 16, e['to'][2]]
                if 'rotation' in e:
                    e['rotation'] = dict(e['rotation'])
                    e['rotation']['origin'] = [e['rotation']['origin'][0],
                                               e['rotation']['origin'][1] - 16,
                                               e['rotation']['origin'][2]]
            model = dict(m, elements=[e for e in m['elements'] if e['from'][1] < 16])
        ps = [element_vertices(e) for e in model['elements'] if e.get('faces')]
        flat = [p for es in ps for p in es]
        bb = bounds(flat)
        extent = max(bb[i + 3] - bb[i] for i in range(3))
        boxes = ([shape_box(cps) for cps in clip(model['elements'])]
                 if bid in TWO_BLOCK else compact(clip(model['elements'])))
        write(A / 'models/block' / f'{bid}.json', model)
        mat = rotation('y', -45)
        translation = [.5 - sum(row) * .5 for row in mat]
        write(A / 'models/block' / f'{bid}_y45.json',
              {'parent': NS + ':block/' + bid,
               'transform': {'matrix': [row + [t] for row, t in zip(mat, translation)]},
               'render_type': m.get('render_type', 'minecraft:cutout')})
        if upper is not None:
            tm = dict(m, elements=upper)
            write(A / 'models/block' / f'{bid}_top.json', tm)
            write(A / 'models/block' / f'{bid}_top_y45.json',
                  {'parent': NS + ':block/' + bid + '_top',
                   'transform': {'matrix': [row + [t] for row, t in zip(mat, translation)]},
                   'render_type': m.get('render_type', 'minecraft:cutout')})
            write(A / 'blockstates' / f'{bid}_top.json',
                  {'variants': {'yaw=' + str(y): {'model': NS + ':block/' + bid + '_top' + ('_y45' if y % 2 else ''),
                                                  **({'y': y // 2 * 90} if y // 2 else {})} for y in range(8)}})
            write(D / 'loot_table/blocks' / f'{bid}_top.json', {'type': 'minecraft:block', 'pools': []})
            tops[bid] = ','.join('{' + ','.join(str(v) for v in b) + '}'
                                 for b in [shape_box(cps) for cps in clip(upper, shift=0.0)]
                                 ) if False else None
            tops[bid] = []
        write(A / 'models/item' / f'{bid}.json', {'parent': NS + ':block/' + bid})
        write(A / 'blockstates' / f'{bid}.json',
              {'variants': {'yaw=' + str(y): {'model': NS + ':block/' + bid + ('_y45' if y % 2 else ''),
                                              **({'y': y // 2 * 90} if y // 2 else {})} for y in range(8)}})
        write(D / 'loot_table/blocks' / f'{bid}.json',
              {'type': 'minecraft:block', 'pools': [{'rolls': 1, 'entries': [
                  {'type': 'minecraft:item', 'name': NS + ':' + bid}],
                  'conditions': [{'condition': 'minecraft:survives_explosion'}]}]})
        arr = ','.join('{' + ','.join(str(v) for v in b) + '}' for b in boxes)
        light = 0
        method = 'register_' + bid
        java.append('        ' + method + '();')
        registermeta.append((method, bid, arr, light, extent))
        entries[bid] = {'category': category(bid), 'extent': round(extent, 6),
                        'boxes': boxes, 'source_elements': len(ps),
                        'light': light,
                        'content_frame': bid in TWO_BLOCK,
                        'top_block': bid in TWO_BLOCK}
    java += ['        registerTops();',
             '        registerRacks();',
             '    }',
             '    static void registerTops() {']
    for bid in TWO_BLOCK:
        src = json.loads((A / 'models/source' / f'{bid}.json').read_text())
        top_boxes = [shape_box(cps) for cps in clip([e for e in src['elements'] if e['from'][1] >= 16], shift=16.0)]
        arr = ','.join('{' + ','.join(str(v) for v in b) + '}' for b in top_boxes)
        java += [f'        ModelShapeBlock.registerExternalShape("{NS}:{bid}_top", new double[][]{{{arr}}}, 0, 0, false);',
                 f'        CocriotFoodAddon.registerTop("{bid}_top", 0);',
                 f'        CocriotFoodAddon.registerPair("{bid}", "{bid}_top");']
    java += ['    }',
             '    static void registerRacks() {',
             '        CocriotFoodAddon.registerRack("panrack_empty", new double[]{8, 6, 8, 8, 11.5, 8});',
             '        CocriotFoodAddon.registerRack("panrack_empty_top", new double[]{8, 1.5, 8, 8, 8, 8});',
             '    }',
             '    static void registerCatalog() {']
    for _, bid, _, _, extent in registermeta:
        java.append(f'        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "{bid}"), "{category(bid)}", {extent});')
    java += ['    }']
    for method, bid, arr, light, extent in registermeta:
        frame = bid in TWO_BLOCK
        java += ['    private static void ' + method + '() {',
                 f'        ModelShapeBlock.registerExternalShape("{NS}:{bid}", new double[][]{{{arr}}}, 0, 0, false);']
        if frame:
            java.append(f'        CocriotFoodAddon.registerFrame("{bid}", {light});')
        else:
            java.append(f'        CocriotFoodAddon.register("{bid}", {light});')
        java.append('    }')
    java += ['}']
    (J / 'GeneratedContent.java').write_text('\n'.join(java) + '\n')
    names = {'itemGroup.' + NS: 'Cocriot Food'}
    for bid in entries:
        names['block.' + NS + '.' + bid] = bid.replace('_', ' ').title()
    for lang in ('en_us', 'ru_ru'):
        write(A / 'lang' / f'{lang}.json', names)
    groups = {}
    for bid, e in entries.items():
        groups.setdefault(e['category'], []).append(NS + ':' + bid)
    for cat, ids in groups.items():
        write(ROOT / 'src/main/resources/data/mizunocraft/tags/block/decor_outputs' / f'{cat}.json',
              {'replace': False, 'values': ids})
    write(A / 'catalog.json', entries)
    write(ROOT / 'content_report.json',
          {'blocks': len(entries), 'items': len(entries),
           'states': len(entries) * 8 + 4 * 8,
           'top_blocks': [bid + '_top' for bid in TWO_BLOCK],
           'categories': {k: len(v) for k, v in groups.items()},
           'content_frames': sorted(CONTENT_FRAMES),
           'shape_policy': 'Rack halves use exact per-element boxes clipped to the own cell; other models at most 12 envelopes; 8 yaw states; panrack_empty accepts any item on its four shelves'})
    print('Generated', len(entries), 'blocks /', len(entries) * 8, 'states +', len(tops), 'rack tops')


if __name__ == '__main__':
    main()
