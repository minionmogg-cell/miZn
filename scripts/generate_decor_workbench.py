#!/usr/bin/env python3
"""Generate compact recipes, model dimensions and self-drops from committed pack data."""
import json, re, math
from collections import Counter
from pathlib import Path
from attachment_geometry import element_vertices, bounds, apply
ROOT=Path(__file__).resolve().parents[1]
ASSETS=ROOT/'src/main/resources/assets/mizunocraft'
DATA=ROOT/'src/main/resources/data/mizunocraft'
SOURCES=json.loads((ROOT/'scripts/decor_pack_sources.json').read_text())
KINDS=json.loads((ASSETS/'attachment_ids.json').read_text())
MATERIALS={
 'plants':['#minecraft:leaves'],
 'textiles':['#minecraft:wool'],
 'furniture':['#minecraft:planks'],
 'glass':['#c:glass_blocks'],
 'stone':['#c:stones','#minecraft:stone_bricks','#minecraft:stone_crafting_materials'],
 'metal':['#c:ingots'],
 'food':['#c:foods'],
 'paper':['minecraft:paper'],
 'ceramic':['minecraft:clay_ball'],
 'misc':['#minecraft:planks'],
}
# Semantics from original CIT filenames/folders take precedence over matchItems:
# packs frequently use arbitrary vanilla carrier items for unrelated furniture.
RULES=[
 ('textiles',r'tablecloth|carpet|rug|pillow|cushion|curtain|awning|doormat|hammock|banner|strawhat|laundry|clothes|shirt|dress|skirt|towel|blanket|futon|boots|shoes|hat_'),
 ('glass',r'display|greenhouse|terrarium|fishbowl|aquarium'),
 ('plants',r'vine|wisteria|leaves|leaf|sapling|fern|grass|flower|tulip|orchid|daisy|lilac|rose|pansy|lavender|hydrangea|mushroom|planter|windowbox|winbasket|cactus|bamboo|allium|azalea|peony|dandelion|oxeye|cornflower|lily|poppy|bouquet|daffodil|cattail|ficus|palmtree|pinksucc|succulent|sprouts|nether_wart|dead_bush|chili|cornfield|grapes|jalapeno|lettuce|onion|pepper|tomato|plant'),
 ('furniture',r'bird_house|birdcage|crib|bunkmatch|apiary|coop|lattice|basket_empty|wooden_border|seed_box|bed|canopy|bench|chair|stool|sofa|seat|shelf|shelves|cabinet|drawer|dresser|counter|table|desk|piano|fence|barrel|crate|chest|shutter|woodenpath|ladder|sign|easel|stair'),
 ('stone',r'fp_brown|fireplace|stone|brick|rock|gravel'),
 ('food',r'mutton|steak|fish|stew|soup|cake|bread|cookie|apple|carrot|potato|beetroot|melon|pumpkin|wheat|berry|berries|chicken|rabbit|beef|pork|salmon|cod_|sugar|egg|cocoa|coffee|tea_|food|drink|honey|cheese|pie|sandwich|fruit'),
 ('glass',r'glass|bottle'),
 ('metal',r'shovel|toolrack|trowel|wateringcan|wheelbarrow|garden_bell|iron|gold|copper|anvil|chain|lantern|torch|bucket|cauldron|candel|candle|tap'),
 ('paper',r'book|paper|painting|map|poster|frame|clock|calendar'),
 ('ceramic',r'terracotta|pot|vase|bowl|plate|cup|mug|ceramic'),
 ('textiles',r'wool|string|leather'),
 ('furniture',r'planks|log_|oak|spruce|birch|acacia|jungle'),
]
def write(path,data):
 path.parent.mkdir(parents=True,exist_ok=True); path.write_text(json.dumps(data,ensure_ascii=False,indent=2)+'\n')
def points(model_id,seen=()):
 assert model_id not in seen,model_id
 if model_id.startswith('minecraft:') or model_id.startswith('block/'):return [[0,0,0],[16,16,16]]
 if model_id=='builtin/generated':return [[0,0,7.5],[16,16,8.5]]
 p=ASSETS/'models'/(model_id.split(':')[-1]+'.json')
 d=json.loads(p.read_text()); es=d.get('elements')
 ps=[p for e in es for p in element_vertices(e)] if es else points(d.get('parent','minecraft:block/cube_all'),(*seen,model_id))
 matrix=d.get('transform',{}).get('matrix')
 if matrix:ps=[apply(matrix,p) for p in ps]
 return ps

def main():
 java=(ROOT/'src/main/java/com/personal/mizunocraft/MizunoCraft.java').read_text()
 ids=sorted(set(re.findall(r'registerBlock\("([^"]+)"',java))|set((ASSETS/'imported_ids.txt').read_text().splitlines()))
 entries={}; ambiguous=[]; groups={k:[] for k in MATERIALS}
 for n in ids:
  # Every placed block gets a self-drop, including the workbench.
  write(DATA/'loot_table/blocks'/f'{n}.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':'mizunocraft:'+n}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
  if n=='decor_workbench':continue
  source=SOURCES.get(n,{'pack':'mizuno','source':n})
  semantic=source['source'].lower()+' '+n
  category='plants' if KINDS.get(n)=='plant' else next((k for k,pat in RULES if re.search(pat,semantic)), 'misc')
  # Bare empty containers are ceramic; flowers carried by containers remain plants.
  disputed=category=='misc' or ('mushroom_stew' in n) or ('red_mushroom_mushstool' in n)
  if 'mushroom_stew' in n:category='food'
  if 'red_mushroom_mushstool' in n:category='furniture'
  # A plant stand is wooden furniture built from planks, not foliage.
  if n=='plantstand':category='furniture'
  if disputed:ambiguous.append({'id':n,'category':category,'source':source['source']})
  b=bounds(points('mizunocraft:block/'+n)); dims=[round(b[i+3]-b[i],6) for i in range(3)]
  entries[n]={'category':category,'extent':max(dims),'dimensions':dims,'pack':source['pack']}
  groups[category].append('mizunocraft:'+n)
 # Rounded tertiles of longest rendered axis in model pixels (orientation independent yaw=0).
 sizes=sorted(e['extent'] for e in entries.values())
 small=math.ceil(sizes[len(sizes)//3]); medium=max(small+1,math.ceil(sizes[len(sizes)*2//3]))
 write(ASSETS/'decor_catalog.json',{'small_threshold':small,'medium_threshold':medium,'entries':entries})
 write(ROOT/'decor_category_review.json',ambiguous)
 write(ROOT/'decor_workbench_report.json',{'metric':'longest rendered bounding-box axis in pixels','small_max':small,'medium_max':medium,'counts':dict(Counter(e['category'] for e in entries.values())),'ambiguous_count':len(ambiguous)})
 for cat,values in MATERIALS.items():
  write(DATA/'tags/item/decor_inputs'/f'{cat}.json',{'replace':False,'values':values})
  write(DATA/'tags/block/decor_outputs'/f'{cat}.json',{'replace':False,'values':groups[cat]})
  for tier in range(1,4):
   # Category tag shared by tiers: configurable thresholds can reclassify size at runtime.
   write(DATA/'recipe/decor_workbench'/f'{cat}_{tier}.json',{'type':'mizunocraft:decor_workbench','category':cat,'tier':tier,'material':'mizunocraft:decor_inputs/'+cat,'results':'mizunocraft:decor_outputs/'+cat})
 write(DATA/'recipe/decor_workbench.json',{'type':'minecraft:crafting_shaped','pattern':['PPP','AAA','PPP'],'key':{'P':{'tag':'minecraft:planks'},'A':{'item':'minecraft:amethyst_shard'}},'result':{'id':'mizunocraft:decor_workbench','count':1}})
 print(f'Decor cost thresholds: longest axis <= {small}px: 1, <= {medium}px: 2, otherwise 3. Foliage multiplier default 1.')
 print('Category review BEFORE registration:',', '.join(x['id']+' -> '+x['category'] for x in ambiguous))
 print(f'{len(entries)} outputs, {len(MATERIALS)*3} grouped recipes; self-drops for {len(ids)} blocks')
if __name__=='__main__':main()
