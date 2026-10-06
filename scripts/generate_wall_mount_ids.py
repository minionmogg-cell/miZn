from pathlib import Path
import re
root=Path(__file__).resolve().parents[1]; a=root/'src/main/resources/assets/mizunocraft'; ids=(a/'imported_ids.txt').read_text().splitlines()
names=sorted(x for x in ids if x.startswith('hananacraft_') and re.search(r'(drawer|cabinet)',x,re.I))
lines=['package com.personal.mizunocraft;','final class WallMountIds {','    private WallMountIds() {}','    static boolean contains(String id) {','        return switch (id) {']+[f'            case "{n}" -> true;' for n in names]+['            default -> false;','        };','    }','}']
(root/'src/main/java/com/personal/mizunocraft/WallMountIds.java').write_text('\n'.join(lines)+'\n');print(len(names))
