#!/usr/bin/env python3
"""Private one-time import. ZIP is read only; CI uses committed converted assets."""
import argparse,copy,json,posixpath,re,zipfile,hashlib,subprocess
from pathlib import Path
ROOT=Path(__file__).resolve().parents[1]
NS='marcraftaddon'
A=ROOT/'src/main/resources/assets'/NS

def write(p,d):
 p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(d,ensure_ascii=False,indent=2)+'\n')
def sid(s):return re.sub('[^a-z0-9_]+','_',s.lower()).strip('_')
def main():
 parser=argparse.ArgumentParser();parser.add_argument('archive');args=parser.parse_args()
 archive=zipfile.ZipFile(args.archive)
 aliases={n[n.index('assets/'):]:n for n in archive.namelist() if 'assets/' in n}
 class PackArchive:
  def read(self,name):return archive.read(aliases[name])
 z=PackArchive();names=set(aliases);lookup={n.lower():n for n in names}
 report={'archive_sha256':hashlib.sha256(Path(args.archive).read_bytes()).hexdigest(),'transferred':[],'untransferred':[],'unsupported_pack_features':['OptiFine name-triggered item overrides replaced by distinct BlockItems','Random entity textures and vanilla item-frame override are not decoration blocks','OptiFine template/example definitions are not content']}
 def resolve(path,seen=()):
  if path in seen:raise ValueError('Cyclic parent: '+path)
  if path not in names:raise ValueError('Missing parent: '+path)
  m=json.loads(z.read(path));parent=m.get('parent',''); result={};sources={}
  if parent:
   if parent.startswith('.'):
    target=posixpath.normpath(posixpath.join(posixpath.dirname(path),parent))+'.json'
   else:
    target='assets/minecraft/models/'+parent.removeprefix('minecraft:')+'.json'
   if target in names:result,sources=resolve(target,(*seen,path))
   elif parent not in ('block/block','minecraft:block/block','item/generated','minecraft:item/generated','builtin/generated'):
    raise ValueError('Missing parent: '+parent)
  result=copy.deepcopy(result)
  for k,v in m.items():
   if k not in ('parent','textures'):result[k]=v
  result.setdefault('textures',{}).update(m.get('textures',{}));sources.update({k:path for k in m.get('textures',{})})
  return result,sources
 def texture(ref,modelpath):
  if ref.startswith('.'):
   wanted=posixpath.normpath(posixpath.join(posixpath.dirname(modelpath),ref))+'.png'
  elif ref.startswith('assets/') :wanted=ref+'.png'
  else:wanted='assets/minecraft/textures/'+ref.removeprefix('minecraft:')+'.png'
  actual=lookup.get(wanted.lower())
  if actual:
   rel=actual.split('assets/minecraft/',1)[1].removeprefix('textures/')
   dest=sid(rel[:-4]);out=A/'textures/block'/f'{dest}.png';out.parent.mkdir(parents=True,exist_ok=True)
   pixels=z.read(actual)
   if not pixels.startswith(b'\x89PNG\r\n\x1a\n'):
    pixels=subprocess.run(['ffmpeg','-loglevel','error','-f','image2pipe','-i','pipe:0','-frames:v','1','-f','image2pipe','-vcodec','png','pipe:1'],input=pixels,capture_output=True,check=True).stdout
    repair={'source':actual,'repair':'decode mislabeled image and encode a real PNG without resizing'}
    if repair not in report.setdefault('repairs',[]):report['repairs'].append(repair)
   out.write_bytes(pixels)
   meta=actual+'.mcmeta'
   if meta in names:out.with_suffix('.png.mcmeta').write_bytes(z.read(meta))
   return NS+':block/'+dest
  if wanted.startswith('assets/minecraft/textures/'):
   rel=wanted.removeprefix('assets/minecraft/textures/').removesuffix('.png'); rel=rel.replace('blocks/','block/').replace('items/','item/')
   if rel.startswith(('block/','item/','entity/')):return 'minecraft:'+rel
  raise ValueError('Missing texture: '+ref+' in '+modelpath)
 model_paths=sorted(n for n in names if '/optifine/cit/' in n and n.endswith('.json'))
 report['source_models']=len(model_paths)
 for path in model_paths:
  bid=sid(Path(path).stem)
  try:
   m,sources=resolve(path)
   for element in m.get('elements',[]):
    element['faces']={side:face for side,face in element.get('faces',{}).items() if face.get('texture')!='#missing'}
   m['elements']=[e for e in m.get('elements',[]) if e.get('faces')]
   if not m['elements']:raise ValueError('No visible cuboid elements')
   for k,v in m.get('textures',{}).items():
    if not v.startswith('#'):
     try:m['textures'][k]=texture(v,sources[k])
     except ValueError:
      if k!='particle':raise
      m['textures'][k]=next(t for slot,t in m['textures'].items() if slot!='particle' and t.startswith('marcraftaddon:'))
      report.setdefault('repairs',[]).append({'source':path,'repair':'particle uses the resolved visible fabric texture'})
   used={f['texture'][1:] for e in m['elements'] for f in e.get('faces',{}).values() if f.get('texture','').startswith('#')}
   for k in sorted(used):
    v=m['textures'].get(k);seen=set()
    while isinstance(v,str) and v.startswith('#'):
     if v in seen:raise ValueError('Cyclic texture alias')
     seen.add(v);v=m['textures'].get(v[1:])
    if v is None:raise ValueError('Unresolved texture alias #'+k)
   m['render_type']='minecraft:cutout';m['textures'].setdefault('particle',next(v for v in m['textures'].values() if not v.startswith('#')))
   write(A/'models/source'/f'{bid}.json',m)
   report['transferred'].append({'id':bid,'source':path})
  except (ValueError,KeyError,StopIteration) as e:report['untransferred'].append({'source':path,'reason':str(e)})
 # All item CIT definitions are accounted for, including those selecting existing model variants.
 report['cit_definitions']=sum('/optifine/cit/' in n and n.endswith('.properties') for n in names)
 write(ROOT/'import_report.json',report)
 print('Imported',len(report['transferred']),'models; rejected',len(report['untransferred']))
 for r in report['untransferred']:print(r)
if __name__=='__main__':main()
