import json,collections,math
from pathlib import Path
from geometry import element_vertices,bounds,rotation
ROOT=Path(__file__).resolve().parents[1];A=ROOT/'src/main/resources/assets/kaydicraft';report=json.loads((ROOT/'import_report.json').read_text())
def category(r):
 g=r['group'];n=r['id']
 if g in ('shutters','narrowshutters','windowframe','windowframekit'):
  if g.startswith('window') and ('white' in n):return 'stone'
  return 'furniture'
 if g in ('rugs','lacerug','ginghamart'):return 'textiles'
 if g in ('galleryart','longart','littlegallery'):return 'paper'
 if g=='baths' or n=='sink':return 'ceramic'
 if 'cornerbricks' in n or 'siding' in n:return 'stone'
 return 'furniture'
def count(r):return {'decor':8,'window':4,'shutter':16}[r['kind']]
def main():
 groups={};overflow=[]
 for r in report['included']:
  g=groups.setdefault(r['group'],{'blocks':0,'states':0,'workbench_categories':collections.Counter()});g['blocks']+=1;g['states']+=count(r);g['workbench_categories'][category(r)]+=1
  m=json.loads((A/'models/source'/f"{r['id']}.json").read_text());points=[p for e in m['elements'] for p in element_vertices(e)];bb=bounds(points);bad=[]
  for yaw in range(8 if r['kind']=='decor' else 4):
   angle=-yaw*(45 if r['kind']=='decor' else 90); mat=rotation('y',angle)
   ps=[[8+sum(mat[i][j]*(p[j]-8) for j in range(3)) for i in range(3)] for p in points];b=bounds(ps)
   if min(b[:3]) < -16-1e-6 or max(b[3:])>32+1e-6:bad.append({'rotation':-angle,'bounds':b})
  if bad:overflow.append({'id':r['id'],'source_bounds':bb,'states':bad,'solution':'NeoForge whole-model root rotation: JSON cuboids remain in -16..32, rendered dimensions preserved'})
 states=sum(count(r) for r in report['included']);assert states<=30000
 result={'blocks':len(report['included']),'states_by_schema':states,'states_by_registry':None,'schema':{'decor':8,'window':4,'shutter':16},'groups':groups,'bounds_overflow':overflow,'excluded_counts':report['excluded_counts'],'benches':report['benches'],'open_closed_additional_states':sum(count(r) for r in report['included'] if r['kind']=='shutter'),'core_changes':[]}
 (ROOT/'preflight_report.json').write_text(json.dumps(result,ensure_ascii=False,indent=2)+'\n')
 print(json.dumps({k:v for k,v in result.items() if k!='bounds_overflow'},ensure_ascii=False,indent=2));print('overflow IDs',len(overflow))
if __name__=='__main__':main()
