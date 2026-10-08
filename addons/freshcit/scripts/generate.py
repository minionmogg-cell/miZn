#!/usr/bin/env python3
"""Generate independent addon assets and Java from recovered, committed models."""
import json,re,math,hashlib
from pathlib import Path
from geometry import element_vertices,bounds,shape_box,rotation
ROOT=Path(__file__).resolve().parents[1];NS='freshcitaddon'; A=ROOT/'src/main/resources/assets'/NS;D=ROOT/'src/main/resources/data'/NS;J=ROOT/'src/main/java/com/personal/freshcit'
def write(p,d):
 p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(d,ensure_ascii=False,indent=2)+'\n')
def category(n):
 for cat,pat in [('textiles','couch|cloth|rug|pile'),('plants','leaf|branch|roots|cactus'),('glass','glass'),('metal','rail|anvil|chain|faucet|fan|lamp|camera'),('paper','painting|book|clock'),('stone','stone|retaining'),('furniture','bracing|bench|chair|table|hammer|tripod|wood')]:
  if re.search(pat,n):return cat
 return 'misc'
def compact(points,maxboxes=12):
 if len(points)<=maxboxes:return [shape_box(ps) for ps in points]
 ordered=sorted(points,key=lambda ps:bounds(ps)[0]+bounds(ps)[3]);size=math.ceil(len(ordered)/maxboxes)
 return [shape_box([p for ps in ordered[i:i+size] for p in ps]) for i in range(0,len(ordered),size)]
def repair_model(bid, model):
 if bid.startswith('firewood_'):
  model['textures'].update({'wood_bark':'minecraft:block/oak_log','wood_end':'minecraft:block/oak_log_top'})
  for element in model['elements']:
   length_axis=max(range(3),key=lambda i:element['to'][i]-element['from'][i])
   end_faces=(('west','east'),('down','up'),('north','south'))[length_axis]
   for side,face in element['faces'].items():
    face.pop('cullface',None)
    face['texture']='#wood_end' if side in end_faces else '#wood_bark'
    if side in end_faces:face['uv']=[6,6,10,10]
 if bid=='tripod_1':
  model['textures']['pot']='freshcitaddon:block/optifine_cit_campfire_tripod_1a'
  for element in model['elements'][6:]:
   for face in element['faces'].values():face['texture']='#pot'
 if bid.startswith('leaf_pile_1'):
  model.setdefault('display',{})['gui']={'rotation':[60,0,0],'translation':[0,5,0],'scale':[0.85,0.85,0.85]}
 return model

def main():
 entries={};java=['package com.personal.freshcit;','import com.personal.mizunocraft.ModelShapeBlock;','import com.personal.mizunocraft.DecorWorkbenchCatalog;','import net.minecraft.resources.ResourceLocation;','final class GeneratedContent {','    static void register() {']; registermeta=[];groups={}
 for path in sorted((A/'models/source').glob('*.json')):
  bid=path.stem;m=repair_model(bid,json.loads(path.read_text()));ps=[element_vertices(e) for e in m['elements'] if e.get('faces')];flat=[p for es in ps for p in es];bb=bounds(flat);extent=max(bb[i+3]-bb[i] for i in range(3));cat=category(bid)
  # Normalize only the JSON coordinate representation; invert the scale in the root matrix.
  raw=[v for e in m['elements'] for side in ('from','to') for v in e[side]];lo=min(raw);hi=max(raw);scale=min(1,48/(hi-lo)) if hi>lo else 1;offset=(8-(lo+hi)*scale/2) if lo < -16 or hi >32 else 0
  if offset or scale!=1:
   for e in m['elements']:
    for side in ('from','to'):e[side]=[v*scale+offset for v in e[side]]
    if 'rotation' in e:e['rotation']['origin']=[v*scale+offset for v in e['rotation']['origin']]
   m['transform']={'matrix':[[1/scale,0,0,-offset/scale/16],[0,1/scale,0,-offset/scale/16],[0,0,1/scale,-offset/scale/16]]}
  write(A/'models/block'/f'{bid}.json',m)
  mat=rotation('y',-45);translation=[.5-sum(row)*.5 for row in mat];write(A/'models/block'/f'{bid}_y45.json',{'parent':NS+':block/'+bid,'transform':{'matrix':[row+[t] for row,t in zip(mat,translation)]},'render_type':'minecraft:cutout'})
  write(A/'models/item'/f'{bid}.json',{'parent':NS+':block/'+bid})
  write(A/'blockstates'/f'{bid}.json',{'variants':{'yaw='+str(y):{'model':NS+':block/'+bid+('_y45' if y%2 else ''),**({'y':y//2*90} if y//2 else {})} for y in range(8)}})
  write(D/'loot_table/blocks'/f'{bid}.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':NS+':'+bid}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
  boxes=compact(ps);arr=','.join('{'+','.join(str(v) for v in b)+'}' for b in boxes);passable=cat=='plants';light=14 if 'torch' in bid else 15 if 'lamp' in bid else 0
  method='register_'+bid
  java.append('        '+method+'();')
  registermeta.append((method,bid,arr,passable,light,cat,extent))
  entries[bid]={'category':cat,'extent':round(extent,6),'boxes':boxes,'source_elements':len(ps),'light':light};groups.setdefault(cat,[]).append(NS+':'+bid)
 java+=['    }','    static void registerCatalog() {']
 for _,bid,_,_,_,cat,extent in registermeta:java.append(f'        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(FreshCitAddon.MODID, "{bid}"), "{cat}", {extent});')
 java+=['    }']
 for method,bid,arr,passable,light,cat,extent in registermeta:
  java += ['    private static void '+method+'() {',f'        ModelShapeBlock.registerExternalShape("{NS}:{bid}", new double[][]{{{arr}}}, 0, 0, {str(passable).lower()});',f'        FreshCitAddon.register("{bid}", {light}, {str(passable).lower()});','    }']
 java+=['}'];(J/'GeneratedContent.java').write_text('\n'.join(java)+'\n')
 names={'itemGroup.'+NS:'FreshCIT'}
 for bid in entries:names['block.'+NS+'.'+bid]=bid.replace('_',' ').title()
 for lang in ('en_us','ru_ru'):write(A/'lang'/f'{lang}.json',names)
 # Merge into the core tags so the existing 30 recipes, server verifier and GUI handle all addon entries.
 for cat,ids in groups.items():write(ROOT/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f'{cat}.json',{'replace':False,'values':ids})
 write(A/'catalog.json',entries);write(ROOT/'content_report.json',{'blocks':len(entries),'items':len(entries),'states':len(entries)*8,'categories':{k:len(v) for k,v in groups.items()},'shape_policy':'At most 12 spatial envelopes per model; 8 existing yaw states; plants have no collision'})
 print('Generated',len(entries),'blocks /',len(entries)*8,'states')
if __name__=='__main__':main()
