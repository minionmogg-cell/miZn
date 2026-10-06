#!/usr/bin/env python3
"""Bake the tabletop-prop classification into Java and report state counts."""
from pathlib import Path
import re
from small_decor import is_small
root = Path(__file__).resolve().parents[1]
source = root / 'src/main/java/com/personal/mizunocraft/MizunoCraft.java'
java = source.read_text()
explicit = re.findall(r'(?:BLOCKS\.register|registerBlock)\("([^"]+)", \(\) -> new (?:Small)?ModelShapeBlock', java)
imported = (root / 'src/main/resources/assets/mizunocraft/imported_ids.txt').read_text().splitlines()
small = sorted(x for x in imported if is_small(x))
lines = ['package com.personal.mizunocraft;', 'final class SmallDecorIds {',
         '    private SmallDecorIds() {}', '    static boolean isSmall(String id) {', '        return switch (id) {']
lines += [f'            case "{x}" -> true;' for x in small]
lines += ['            default -> false;', '        };', '    }', '}']
(root / 'src/main/java/com/personal/mizunocraft/SmallDecorIds.java').write_text('\n'.join(lines)+'\n')
print(f'Explicit shapes: {len(explicit)}; imported shapes: {len(imported)}; small imported: {len(small)}')
