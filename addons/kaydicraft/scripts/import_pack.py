#!/usr/bin/env python3
"""Private recovery only. CI regenerates from the committed flattened source models."""
import copy,hashlib,json,posixpath,re,zipfile,collections
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/kaydicraft'
def write(p,d):
 p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(d,ensure_ascii=False,indent=2)+'\n')
def main():
 archive=ROOT/'source-packs/Kaydicraft.zip'; mizuno=ROOT/'source-packs/Mizunos16Craft.zip'
 z=zipfile.ZipFile(archive); mz=zipfile.ZipFile(mizuno); names=set(z.namelist()); pre='assets/minecraft/optifine/cit/'
 def resolve(n,seen=()):
  assert n not in seen,n
  m=json.loads(z.read(n)); result={}
  if m.get('parent'):
   v=m['parent']; parent=posixpath.normpath(posixpath.join(posixpath.dirname(n),v))+'.json' if v.startswith('.') else 'assets/minecraft/models/'+v.removeprefix('minecraft:')+'.json'
   result=resolve(parent,(*seen,n))
  result=copy.deepcopy(result);textures=result.get('textures',{}).copy()
  textures.update(m.get('textures',{}));result.update({k:v for k,v in m.items() if k not in ('parent','textures')});result['textures']=textures
  return result
 excluded=[];included=[];texture_records={}; repairs=[]
 exclude={'armchair':'chairs','chaiselounge':'chairs','canopybed':'beds','daybeds':'beds','left_sofas':'sofas','middle_sofas':'sofas','right_sofas':'sofas','midcushions':'cushions','sidecushions':'cushions','patternedquiltdouble':'blankets','patternedquiltssingle':'blankets'}
 paths=sorted(n for n in names if n.startswith(pre) and n.endswith('.json'))
 for n in paths:
  rel=n[len(pre):];group=rel.split('/')[0] if '/' in rel else 'other'
  if group in exclude: excluded.append({'source':rel,'category':exclude[group]});continue
  bid=re.sub('[^a-z0-9_]+','_',rel[:-5].lower());m=resolve(n)
  assert m.get('elements'),rel
  for slot,ref in list(m['textures'].items()):
   if ref.startswith('#'):continue
   original=ref;ref=ref.removeprefix('minecraft:').removeprefix('./')
   if ref=='block/acacicaheartshutters':ref='block/acaciaheartshutters'
   if ref=='block/stripped_acacica_log':ref='block/stripped_acacia_log'
   q='assets/minecraft/textures/'+ref+'.png'
   if q in names: data=z.read(q);owner='Kaydicraft'
   elif q in mz.namelist():data=mz.read(q);owner='Mizuno 16 Craft'
   else:
    # Unused Blockbench placeholders are removed; missing particles use a visible slot.
    used={f.get('texture') for e in m['elements'] for f in e.get('faces',{}).values()}
    if '#'+slot not in used:
     m['textures'].pop(slot);repairs.append({'source':rel,'repair':'removed unused unresolved slot '+slot+': '+original});continue
    raise ValueError((rel,slot,ref))
   dst=A/'textures'/ (ref+'.png');dst.parent.mkdir(parents=True,exist_ok=True);dst.write_bytes(data)
   source_zip=z if owner=='Kaydicraft' else mz
   if q+'.mcmeta' in source_zip.namelist():dst.with_suffix('.png.mcmeta').write_bytes(source_zip.read(q+'.mcmeta'))
   replacement='kaydicraft:'+ref;m['textures'][slot]=replacement
   rec=texture_records.setdefault(replacement,{'source':q,'pack':owner,'sha256':hashlib.sha256(data).hexdigest(),'original_references':[]})
   if original not in rec['original_references']:rec['original_references'].append(original)
   if original.removeprefix('minecraft:').removeprefix('./')!=ref:repairs.append({'source':rel,'repair':original+' -> '+replacement})
  m['textures'].setdefault('particle',next(v for v in m['textures'].values() if not v.startswith('#')))
  m['render_type']='minecraft:cutout'; m.pop('groups',None); m.pop('display',None)
  for e in m['elements']:
   for f in e.get('faces',{}).values(): f.pop('cullface',None)
  write(A/'models/source'/f'{bid}.json',m)
  included.append({'id':bid,'source':rel,'group':group,'kind':'shutter' if group in ('shutters','narrowshutters') else 'window' if group in ('windowframe','windowframekit') else 'decor'})
 assert len({r['id'] for r in included})==len(included)
 write(ROOT/'import_report.json',{'source_models':len(paths),'archive_sha256':hashlib.sha256(archive.read_bytes()).hexdigest(),'included':included,'excluded':excluded,'excluded_counts':dict(collections.Counter(r['category'] for r in excluded)),'benches':sum(r['group']=='tuftedbench' for r in included),'texture_records':texture_records,'repairs':repairs,'untransferred':[]})
 print('Imported',len(included),'excluded',len(excluded),'textures',len(texture_records),'Mizuno',sum(r['pack']=='Mizuno 16 Craft' for r in texture_records.values()))
if __name__=='__main__':main()
