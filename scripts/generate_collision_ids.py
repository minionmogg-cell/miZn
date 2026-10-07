from pathlib import Path
# Reuse the reviewed classifier without importing /tmp at CI.
import json,re
from attachment_geometry import SOURCES, scoped_ids
REPAIRED = {name: (json.loads((SOURCES/(name+'.json')).read_text())['kind'] if (SOURCES/(name+'.json')).is_file() else 'furniture') for name in scoped_ids()}
root=Path(__file__).resolve().parents[1]; a=root/'src/main/resources/assets/mizunocraft'; s=(root/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text(); ids=sorted(set((a/'imported_ids.txt').read_text().splitlines()+re.findall(r'registerBlock\("([^"]+)"',s)))
fol=re.compile(r'(?:^|_)(?:vine|vines|ivy|leaf|leaves|mushroom|flower|flowers|sapling|fern|grass|hanging|plant)(?:_|$)',re.I); exclude=re.compile(r'(basket|planter|windowbox|bike|doormat|expo|bell|sign|sofa|table|chair|cabinet|drawer|stool|furniture|pottery)',re.I); forced=re.compile(r'(trapdoor|plantstand|vase|easel|columpio)',re.I)
def model(n,seen=None):
 p=a/'models/block'/(n+'.json');
 if not p.exists():return {}
 m=json.loads(p.read_text());
 if m.get('elements'):return m
 par=m.get('parent','');return model(par.split('/',1)[1],set() if seen is None else seen) if par.startswith('mizunocraft:block/') else m
def classify(n):
 if n in REPAIRED:
  return 'foliage' if REPAIRED[n]=='plant' else 'solid'
 m=model(n); es=m.get('elements',[]); ys=[v for e in es for v in (e.get('from',[0,0,0])[1],e.get('to',[0,0,0])[1]) if e.get('from') and e.get('to')]; span=max(ys)-min(ys) if ys else 99
 isfol=bool(fol.search(n)) and not exclude.search(n) and 'flower_pot' not in n
 if n=='oak_leaves_0' or n=='mushroom_stew_0' or forced.search(n) or 'awning' in n:return 'solid'
 if isfol or re.search(r'(vine|hanging|wisteria)',n,re.I):return 'foliage'
 return 'flat' if span<=2 else 'solid'
sets={k:sorted(n for n in ids if classify(n)==k) for k in ('foliage','flat')}
for label,names in sets.items():
 cls='FoliageIds' if label=='foliage' else 'FlatIds'; lines=['package com.personal.mizunocraft;','final class '+cls+' {','    private '+cls+'() {}','    static boolean contains(String id) {','        return switch (id) {']+[f'            case "{n}" -> true;' for n in names]+['            default -> false;','        };','    }','}']
 (root/'src/main/java/com/personal/mizunocraft'/f'{cls}.java').write_text('\n'.join(lines)+'\n')
 print(label,len(names))
