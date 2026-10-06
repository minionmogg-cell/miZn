#!/usr/bin/env python3
"""Bake shape coordinates into small Java lookup classes at build time."""
import json
from pathlib import Path

root = Path(__file__).resolve().parents[1]
source = root / 'src/main/java/com/personal/mizunocraft'
data = json.loads((root / 'src/main/resources/assets/mizunocraft/shapes.json').read_text())
buckets = [[] for _ in range(256)]
for name, shape in sorted(data.items()):
    h = 0
    for char in name:
        h = (31 * h + ord(char)) & 0xffffffff
    buckets[h & 255].append((name, shape))
for index, entries in enumerate(buckets):
    lines = ['package com.personal.mizunocraft;', f'final class ShapeBucket{index} {{',
             f'    private ShapeBucket{index}() {{}}',
             '    static ModelShapeBlock.ShapeSpec find(String id) {', '        return switch (id) {']
    for name, shape in entries:
        boxes = ','.join('{' + ','.join(str(float(v)) for v in box) + '}' for box in shape['boxes'])
        lines.append(f'            case "{name}" -> new ModelShapeBlock.ShapeSpec(new double[][]{{{boxes}}}, {shape["x"]}, {shape["y"]}, {str(shape["passable"]).lower()});')
    lines += ['            default -> null;', '        };', '    }', '}']
    (source / f'ShapeBucket{index}.java').write_text('\n'.join(lines) + '\n')
lines = ['package com.personal.mizunocraft;', 'final class ShapeCatalog {',
         '    private ShapeCatalog() {}', '    static ModelShapeBlock.ShapeSpec find(String id) {',
         '        return switch (id.hashCode() & 255) {']
lines += [f'            case {i} -> ShapeBucket{i}.find(id);' for i in range(256)]
lines += ['            default -> null;', '        };', '    }', '}']
(source / 'ShapeCatalog.java').write_text('\n'.join(lines) + '\n')
print(f'Baked {len(data)} shapes into 256 Java buckets')
