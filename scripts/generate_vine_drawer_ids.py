from pathlib import Path
import re
root=Path(__file__).resolve().parents[1]; a=root/'src/main/resources/assets/mizunocraft';
ids=(a/'imported_ids.txt').read_text().splitlines(); src=(root/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text(); ids += re.findall(r'registerBlock\("([^"]+)"',src)
names=sorted({x for x in ids if 'vine' in x or re.search(r'(drawer|cabinet)',x,re.I)})
lines=['package com.personal.mizunocraft;','final class VineDrawerIds {','    private VineDrawerIds() {}','    static boolean contains(String id) {','        return switch (id) {']+[f'            case "{n}" -> true;' for n in names]+['            default -> false;','        };','    }','}']
(root/'src/main/java/com/personal/mizunocraft/VineDrawerIds.java').write_text('\n'.join(lines)+'\n');print(len(names))
