#!/usr/bin/env python3
import json,re
from attachment_geometry import scoped_ids
from pathlib import Path
root=Path(__file__).resolve().parents[1]; assets=root/'src/main/resources/assets/mizunocraft';
names=set(re.findall(r'case "([^"]+)" -> true;', (root/'src/main/java/com/personal/mizunocraft/VineDrawerIds.java').read_text()))
for name in sorted(names - scoped_ids()):
 # The diagonal copy is generated deterministically afterwards. Rewriting it
 # here would make the CI generated-source check non-idempotent.
 for suffix in ('',):
  p=assets/'models/block'/(name+suffix+'.json')
  if not p.is_file():continue
  m=json.loads(p.read_text()); es=m.get('elements',[])
  pts=[v for e in es for v in (e.get('from',[]),e.get('to',[]))]
  if not pts:continue
  lo=[min(q[i] for q in pts) for i in range(3)]; hi=[max(q[i] for q in pts) for i in range(3)]
  # Keep these two families in the vanilla block coordinate box.  Vines use
  # a deliberately thin wall plane whose rear edge is exactly Z=16; this
  # makes the visual plane and the cached wall shape use the same anchor.
  scale=[min(1.0,16/(hi[i]-lo[i])) if hi[i]>lo[i] else 1.0 for i in range(3)]
  if 'vine' in name:
   scale[2]=0.02 / (hi[2]-lo[2]) if hi[2] > lo[2] else 1.0
  center=[(lo[i]+hi[i])/2 for i in range(3)]
  # Keep the whole thin plane inside the legal [0,16] model box while its
  # rear edge touches the Z=16 face.
  target=[8,8,15.99 if 'vine' in name else 8]
  for e in es:
   e['from']=[round(target[i]+(e['from'][i]-center[i])*scale[i],4) for i in range(3)]
   e['to']=[round(target[i]+(e['to'][i]-center[i])*scale[i],4) for i in range(3)]
   if 'rotation' in e and 'origin' in e['rotation']:
    e['rotation']['origin']=[round(target[i]+(e['rotation']['origin'][i]-center[i])*scale[i],4) for i in range(3)]
  p.write_text(json.dumps(m,separators=(',',':'))+'\n')
print(f'Normalized {len(names - scoped_ids())} legacy vine/drawer IDs; repaired attachments use root transforms')
