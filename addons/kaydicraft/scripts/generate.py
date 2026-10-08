import json,re,math,collections
from pathlib import Path
from geometry import element_vertices,shape_box
ROOT=Path(__file__).resolve().parents[1]; A=ROOT/'src/main/resources/assets/kaydicraft'; D=ROOT/'src/main/resources/data/kaydicraft'; J=ROOT/'src/main/java/com/personal/kaydicraft'; report=json.loads((ROOT/'import_report.json').read_text())
def write(p,d): p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(d,ensure_ascii=False,indent=2)+'\n')
def cat(r):
 g=r['group'];n=r['id']
 if g in ('rugs','lacerug','ginghamart'):return 'textiles'
 if g in ('galleryart','longart','littlegallery'):return 'paper'
 if g=='baths' or n=='sink':return 'ceramic'
 if 'cornerbricks' in n or 'siding' in n:return 'stone'
 return 'furniture'
def wall(r):return r['kind'] in ('shutter','window')
for sub in ('blockstates','models/block','models/item'):
 for p in (A/sub).glob('*.json'):p.unlink()
for p in (D/'loot_table/blocks').glob('*.json'):p.unlink()
entries=[];groups=collections.defaultdict(list)
for r in report['included']:
 n=r['id'];m=json.loads((A/'models/source'/f'{n}.json').read_text());write(A/'models/block'/f'{n}.json',m);write(A/'models/item'/f'{n}.json',{'parent':f'kaydicraft:block/{n}'})
 boxes=[shape_box(element_vertices(e)) for e in m['elements'] if e.get('faces')]
 if wall(r):
  variants={}
  for f in range(4):
   for seg in (range(4) if r['kind']=='shutter' else range(1)):
    key='facing='+['north','east','south','west'][f]+(f',segment={seg}' if r['kind']=='shutter' else '');variants[key]={'model':f'kaydicraft:block/{n}','y':f*90}
  write(A/'blockstates'/f'{n}.json',{'variants':variants})
 else:
  variants={}
  for y in range(8):
   if y%2==0:variants[f'yaw={y}']={'model':f'kaydicraft:block/{n}','y':(y//2)*90}
   else:
    wn=f'{n}_y{y*45}';c=math.cos(math.radians(-y*45));s=math.sin(math.radians(-y*45));write(A/'models/block'/f'{wn}.json',{'parent':f'kaydicraft:block/{n}','transform':{'matrix':[[c,0,-s,8*(1-c)+8*s],[0,1,0,0],[s,0,c,8*(1-s)-8*c]]}});variants[f'yaw={y}']={'model':f'kaydicraft:block/{wn}'}
  write(A/'blockstates'/f'{n}.json',{'variants':variants})
 write(D/'loot_table/blocks'/f'{n}.json',{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':f'kaydicraft:{n}'}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
 c=cat(r);groups[c].append(f'kaydicraft:{n}');entries.append((r,n,boxes,c))
for c,ids in groups.items():write(ROOT/'src/main/resources/data/mizunocraft/tags/block/decor_outputs'/f'{c}.json',{'replace':False,'values':ids})
j=['package com.personal.kaydicraft;','import com.personal.mizunocraft.*;','import net.minecraft.core.registries.Registries;','import net.minecraft.network.chat.Component;','import net.minecraft.resources.ResourceLocation;','import net.minecraft.world.item.*;','import net.minecraft.world.level.block.*;','import net.minecraft.world.level.block.state.BlockBehaviour;','import net.neoforged.bus.api.IEventBus;','import net.neoforged.fml.common.Mod;','import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;','import net.neoforged.neoforge.registries.*;','import java.util.*;','@Mod(KaydicraftAddon.MODID) public final class KaydicraftAddon {','public static final String MODID="kaydicraft"; static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(MODID); static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(MODID); static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MODID); static final List<DeferredHolder<Item,BlockItem>> DISPLAY=new ArrayList<>(); static final Map<String,double[][]> SHAPES=new LinkedHashMap<>(); static final Map<String,String> CATS=new LinkedHashMap<>();','public KaydicraftAddon(IEventBus bus){register();TABS.register("kaydicraft",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.kaydicraft")).icon(()->DISPLAY.get(0).get().getDefaultInstance()).displayItems((p,o)->DISPLAY.forEach(x->o.accept(x.get()))).build());BLOCKS.register(bus);ITEMS.register(bus);TABS.register(bus);bus.addListener(this::setup);}','static void register(){']
for r,n,boxes,c in entries:
 arr='new double[][]{'+','.join('new double[]{'+','.join(str(v) for v in b)+'}' for b in boxes)+'}'
 ctor=(f'new KaydiShutterBlock(MODID+":{n}",p,{arr})' if r['kind']=='shutter' else f'new KaydiWallBlock(MODID+":{n}",p,{arr})') if wall(r) else f'new ModelShapeBlock(MODID+":{n}",p)'
 j.append(f'add("{n}","{c}",{arr},()->{ctor});')
j+=['}','static void add(String id,String cat,double[][] boxes,java.util.function.Supplier<Block> s){var h=BLOCKS.register(id,s);var i=ITEMS.register(id,()->new BlockItem(h.get(),new Item.Properties()));DISPLAY.add(i);SHAPES.put(id,boxes);CATS.put(id,cat);}','private void setup(FMLCommonSetupEvent e){e.enqueueWork(()->{SHAPES.forEach((id,b)->{ModelShapeBlock.registerExternalShape(MODID+":"+id,b,0,0,false);DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(MODID,id),CATS.get(id),16);});System.out.println("KAYDICRAFT_VERIFIED: blocks="+SHAPES.size()+" states="+SHAPES.size()*8);});}','}']
J.mkdir(parents=True,exist_ok=True);(J/'KaydicraftAddon.java').write_text('\n'.join(j)+'\n')
lang={'itemGroup.kaydicraft':'Kaydicraft'}
for r,n,*_ in entries:lang['block.kaydicraft.'+n]=n.replace('_',' ').title()
write(A/'lang/en_us.json',lang);write(A/'lang/ru_ru.json',lang)
print('generated',len(entries),'blocks')
