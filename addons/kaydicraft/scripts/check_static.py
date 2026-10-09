"""Strict local Kaydicraft completeness audit; no Gradle or JVM required."""
import json, re
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]; RES=ROOT/'src/main/resources'; A=RES/'assets/kaydicraft'; JAVA=ROOT/'src/main/java/com/personal/kaydicraft'; errors=[]
report=json.loads((ROOT/'import_report.json').read_text())
items=[x for x in report['included'] if x['kind'] in ('shutter','window') or x['group']=='doorframe']
expected={x['id'] for x in items}; shutter={x['id'] for x in items if x['kind']=='shutter'}; walls={x['id'] for x in items if x['kind'] in ('shutter','window')}
# Each split registrar is independently compilable and remains small.
registrars=sorted(JAVA.glob('KaydiReg*.java'))
if not registrars: errors.append('no KaydiReg*.java files')
registered=set()
for p in registrars:
 s=p.read_text(); n=len(re.findall(r'^add\("',s,re.M))
 if n>30: errors.append(f'{p.name}: {n} registrations (limit 30)')
 if 'import com.personal.mizunocraft.*;' not in s: errors.append(f'{p.name}: missing core helper import')
 if 'import static com.personal.kaydicraft.KaydicraftAddon.*;' not in s: errors.append(f'{p.name}: missing add/props/MODID static import')
 registered.update(re.findall(r'^add\("([^"]+)"',s,re.M))

main=(JAVA/'KaydicraftAddon.java').read_text()
if registered != expected: errors.append(f'registration IDs differ expected={len(expected)} registered={len(registered)}')
if 'ModelShapeBlock.registerExternalShape' not in main: errors.append('shape registration missing from add()')
add_start=main.index('static void add('); add_body=main[add_start:main.index('private void setup',add_start)]
if add_body.index('ModelShapeBlock.registerExternalShape') > add_body.index('BLOCKS.register'): errors.append('shape registration occurs after BLOCKS.register')
if 'DecorWorkbenchCatalog.registerExternal' not in add_body: errors.append('workbench catalog registration missing from add()')
if 'class KaydiShutterBlock' not in (JAVA/'KaydiWallBlock.java').read_text(): errors.append('missing dedicated shutter subclass')
wall_java=(JAVA/'KaydiWallBlock.java').read_text()
for p in JAVA.glob('Kaydi*.java'):
 s=p.read_text()
 if re.search(r'\bcanSurvive\s*\(',s): errors.append(f'{p.name}: canSurvive support check is forbidden')
 if re.search(r'\bupdateShape\s*\(',s): errors.append(f'{p.name}: updateShape neighbor removal is forbidden')
if 'b.add(SEGMENT)' not in wall_java: errors.append('shutter SEGMENT is not added in subclass state definition')
if 'super.createBlockStateDefinition(b)' not in wall_java: errors.append('shutter state definition does not retain FACING')
if 'facing=\"' in wall_java: errors.append('bad Java blockstate key')
# Every registered ID has the complete generated asset set.
for n in expected:
 st=A/'blockstates'/(n+'.json'); model=A/'models/block'/(n+'.json'); item=A/'models/item'/(n+'.json'); loot=RES/'data/kaydicraft/loot_table/blocks'/(n+'.json')
 for p in (st,model,item,loot):
  if not p.exists(): errors.append(f'{n}: missing {p.relative_to(ROOT)}')
 if st.exists():
  # Updated: 6 directions (N,E,S,W,UP,DOWN) * segments
  v=json.loads(st.read_text()).get('variants',{}); want=24 if n in shutter else 6 if n in walls else 8
  if len(v)!=want: errors.append(f'{n}: state count {len(v)} != {want}')
  if n in walls and any(not k.startswith('facing=') for k in v): errors.append(f'{n}: non-facing blockstate key')
 # exact language entries in both shipped locales
 for locale in ('en_us','ru_ru'):
  d=json.loads((A/'lang'/(locale+'.json')).read_text())
  if f'block.kaydicraft.{n}' not in d: errors.append(f'{n}: missing {locale} lang entry')
# Model texture references must resolve to existing local files (including parent chains).
seen=set()
def check_model(path):
 if path in seen:return
 seen.add(path); d=json.loads(path.read_text()); parent=d.get('parent','')
 if parent:
  if ':' in parent: ns,part=parent.split(':',1)
  else: ns,part='kaydicraft',parent
  if ns=='kaydicraft':
   q=A/'models'/(part+'.json')
   if q.exists(): check_model(q)
   elif not (A/'models/block'/(part.split('/',1)[-1]+'.json')).exists(): errors.append(f'{path.name}: missing parent {parent}')
  elif ns!='minecraft': errors.append(f'{path.name}: unsupported model namespace {ns}')
 for val in d.get('textures',{}).values():
  if not isinstance(val,str) or val.startswith('#'): continue
  if ':' in val:
   ns,part=val.split(':',1)
  else: ns,part='kaydicraft',val
  if ns=='kaydicraft':
   q=A/'textures'/(part+'.png')
   if not q.exists(): errors.append(f'{path.name}: missing texture {val}')
for p in (A/'models/block').glob('*.json'): check_model(p)
if errors: raise SystemExit('\n'.join(errors))
print(f'KAYDICRAFT_STATIC_OK: blocks={len(expected)} registrars={len(registrars)} walls={len(walls)} shutters={len(shutter)}')
