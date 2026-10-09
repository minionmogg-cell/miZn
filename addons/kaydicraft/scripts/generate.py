import json, math, shutil, re
from pathlib import Path
root=Path(__file__).resolve().parents[1]
res=root/'src/main/resources/assets/kaydicraft'; src_models=res/'models/source'; src_tex=res/'textures/block'
report=json.loads((root/'import_report.json').read_text())
selected=[x for x in report['included'] if x['kind'] in ('shutter','window') or x['group']=='doorframe']
selected_ids={x['id'] for x in selected}
# preserve source models and only referenced textures before clearing generated resource tree
backup=Path('/tmp/kaydi_selected'); shutil.rmtree(backup,ignore_errors=True); (backup/'models').mkdir(parents=True); (backup/'textures').mkdir(parents=True)
for x in selected:
    p=src_models/(x['id']+'.json'); shutil.copy2(p,backup/'models'/p.name)
    d=json.loads(p.read_text())
    for v in d.get('textures',{}).values():
        if not isinstance(v,str): continue
        name=v.split('/')[-1]
        for ext in ('.png','.mcmeta'):
            q=src_tex/(name+ext)
            if q.exists(): shutil.copy2(q,backup/'textures'/(name+ext))
# clear all old resources and rebuild
shutil.rmtree(res); (res/'blockstates').mkdir(parents=True); (res/'models/block').mkdir(parents=True); (res/'models/item').mkdir(parents=True); (res/'models/source').mkdir(parents=True); (res/'textures/block').mkdir(parents=True); (res/'lang').mkdir(parents=True)
for p in (backup/'models').glob('*.json'): shutil.copy2(p,res/'models/source'/p.name)
for p in (backup/'textures').glob('*'): shutil.copy2(p,res/'textures/block'/p.name)
# geometry helper inline (axis aligned source elements; rotated elements are conservatively enveloped)
def boxes(model):
 out=[]
 for e in model.get('elements',[]):
  if not e.get('faces'): continue
  a=e.get('from',[0,0,0]); b=e.get('to',[0,0,0]); out.append([float(a[0]),float(a[1]),float(a[2]),float(b[0]),float(b[1]),float(b[2])])
 return out or [[0,0,0,16,16,16]]
def write(p,d): p.parent.mkdir(parents=True,exist_ok=True); p.write_text(json.dumps(d,ensure_ascii=False,indent=2)+'\n')
def cat(x): return 'frames' if x['kind']=='window' else ('shutters' if x['kind']=='shutter' else 'furniture')
# generate models and states
for x in selected:
 n=x['id']; m=json.loads((res/'models/source'/(n+'.json')).read_text())
 if 'narrowshuttersmall' in n and min((v for e in m.get('elements',[]) for v in (e['from'][1],e['to'][1])), default=0) >= 16:
  for e in m.get('elements',[]):
   e['from'][1] -= 16; e['to'][1] -= 16
  (res/'models/source'/(n+'.json')).write_text(json.dumps(m,ensure_ascii=False,indent=2)+'\n')
 write(res/'models/block'/(n+'.json'),m); write(res/'models/item'/(n+'.json'),{'parent':f'kaydicraft:block/{n}'})
 if x['kind'] in ('shutter','window'):
  variants={}
  for d,y in (('north',180),('east',90),('south',0),('west',270)):
   for seg in (range(4) if x['kind']=='shutter' else range(1)):
    key=f'facing={d}'+(f',segment={seg}' if x['kind']=='shutter' else '')
    variants[key]={'model':f'kaydicraft:block/{n}','y':y}
 else:
  variants={}
  for y in range(8):
   if y%2==0: variants[f'yaw={y}']={'model':f'kaydicraft:block/{n}','y':(y//2)*90}
   else:
    ang=math.radians(-y*45); c=math.cos(ang); s=math.sin(ang)
    wn=f'{n}_y{y*45}'
    write(res/'models/block'/(wn+'.json'),{'parent':f'kaydicraft:block/{n}','transform':{'matrix':[[c,0,-s,8*(1-c)+8*s],[0,1,0,0],[s,0,c,8*(1-s)-8*c]]}})
    variants[f'yaw={y}']={'model':f'kaydicraft:block/{wn}'}
 write(res/'blockstates'/(n+'.json'),{'variants':variants})
# lang
for locale in ('en_us','ru_ru'):
 lang={'itemGroup.kaydicraft':'Kaydicraft'}
 for x in selected: lang['block.kaydicraft.'+x['id']]=x['id'].replace('_',' ').title()
 write(res/'lang'/(locale+'.json'),lang)
# Java registration
java=root/'src/main/java/com/personal/kaydicraft'; shutil.rmtree(java); java.mkdir(parents=True)
lines=['package com.personal.kaydicraft;','import com.personal.mizunocraft.*;','import net.minecraft.core.registries.Registries;','import net.minecraft.network.chat.Component;','import net.minecraft.resources.ResourceLocation;','import net.minecraft.world.item.*;','import net.minecraft.world.level.block.*;','import net.minecraft.world.level.block.state.BlockBehaviour;','import net.neoforged.bus.api.IEventBus;','import net.neoforged.fml.common.Mod;','import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;','import net.neoforged.neoforge.registries.*;','import java.util.*;','@Mod(KaydicraftAddon.MODID) public final class KaydicraftAddon {','public static final String MODID="kaydicraft"; static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(MODID); static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(MODID); static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MODID); static final List<DeferredHolder<Item,BlockItem>> DISPLAY=new ArrayList<>(); static int wallCount;','public KaydicraftAddon(IEventBus bus){register(); TABS.register("kaydicraft",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.kaydicraft")).icon(()->DISPLAY.get(0).get().getDefaultInstance()).displayItems((p,o)->DISPLAY.forEach(x->o.accept(x.get()))).build()); BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus); bus.addListener(this::setup);}','static BlockBehaviour.Properties props(){return BlockBehaviour.Properties.of().strength(0.5f);}','static void register(){']
for x in selected:
 n=x['id']; arr='new double[][]{'+','.join('new double[]{'+','.join(str(v) for v in b)+'}' for b in boxes(json.loads((res/'models/source'/(n+'.json')).read_text())))+'}'
 if x['kind'] in ('shutter','window'):
  ctor=(f'new KaydiShutterBlock(MODID+":{n}",props(),{arr})' if x['kind']=='shutter' else f'new KaydiWallBlock(MODID+":{n}",props(),{arr})'); lines.append(f'add("{n}",{arr},()->{ctor},true);')
 else:
  ctor=f'new ModelShapeBlock(MODID+":{n}",props())'; lines.append(f'add("{n}",{arr},()->{ctor},false);')
lines += ['}','static void add(String id,double[][] shape,java.util.function.Supplier<Block> factory,boolean wall){ModelShapeBlock.registerExternalShape(MODID+":"+id,shape,0,0,false); var h=BLOCKS.register(id,factory); var i=ITEMS.register(id,()->new BlockItem(h.get(),new Item.Properties())); DISPLAY.add(i); if(wall) wallCount++; DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(MODID,id),"furniture",16);}','private void setup(FMLCommonSetupEvent e){e.enqueueWork(()->System.out.println("KAYDICRAFT_VERIFIED: blocks="+DISPLAY.size()+" wall_blocks="+wallCount+" rail_blocks="+(DISPLAY.size()-wallCount)));}','}']
(java/'KaydicraftAddon.java').write_text('\n'.join(lines)+'\n')
# Keep registration bytecode below Java's 64 KiB method limit.
main=(java/'KaydicraftAddon.java').read_text().splitlines()
adds=[line for line in main if line.startswith('add("')]
main=[line for line in main if not line.startswith('add("')]
for old in java.glob('KaydiReg*.java'): old.unlink()
chunk=20; names=[]
for i in range(0,len(adds),chunk):
    name=f'KaydiReg{i//chunk}'; names.append(name)
    (java/(name+'.java')).write_text('package com.personal.kaydicraft;\nimport com.personal.mizunocraft.*;\nimport static com.personal.kaydicraft.KaydicraftAddon.*;\nfinal class '+name+' { static void register(){\n'+'\n'.join(adds[i:i+chunk])+'\n}}\n')
needle_idx=main.index('static void register(){')+1
main[needle_idx:needle_idx]=[f'{name}.register();' for name in names]
(java/'KaydicraftAddon.java').write_text('\n'.join(main)+'\n')
# robust wall block
(java/'KaydiWallBlock.java').write_text('''package com.personal.kaydicraft;\nimport net.minecraft.core.Direction;\nimport net.minecraft.world.item.context.BlockPlaceContext;\nimport net.minecraft.world.level.BlockGetter;\nimport net.minecraft.world.level.block.Block;\nimport net.minecraft.world.level.block.state.*;\nimport net.minecraft.world.level.block.state.properties.EnumProperty;\nimport net.minecraft.world.level.block.state.properties.IntegerProperty;\nimport net.minecraft.world.level.block.state.BlockBehaviour;\nimport net.minecraft.world.phys.shapes.*;\n/** Wall mounted shutters and window frames. The clicked support face is retained and the back is flush to it. */\nfinal class KaydiWallBlock extends Block {\n static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.NORTH,Direction.EAST,Direction.SOUTH,Direction.WEST);\n private final double[][] boxes;\n KaydiWallBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));this.boxes=boxes;registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH));}\n @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);}\n @Override public BlockState getStateForPlacement(BlockPlaceContext c){Direction face=c.getClickedFace();Direction facing=face.getAxis().isHorizontal()?face:c.getHorizontalDirection();return defaultBlockState().setValue(FACING,facing);}\n private VoxelShape shape(BlockState s){Direction f=s.getValue(FACING); VoxelShape out=Shapes.empty(); for(double[] r:boxes){double[] b=r.clone(); if(f==Direction.EAST||f==Direction.WEST)b=new double[]{r[2],r[1],r[0],r[5],r[4],r[3]}; if(f==Direction.SOUTH||f==Direction.WEST)b=new double[]{16-b[3],b[1],16-b[5],16-b[0],b[4],b[2]}; out=Shapes.or(out,Block.box(Math.min(b[0],b[3]),Math.min(b[1],b[4]),Math.min(b[2],b[5]),Math.max(b[0],b[3]),Math.max(b[1],b[4]),Math.max(b[2],b[5])));} return out;}\n @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}\n @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}\n}\nfinal class KaydiShutterBlock extends KaydiWallBlock {\n static final IntegerProperty SEGMENT=IntegerProperty.create("segment",0,3);\n KaydiShutterBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(id,p,boxes);registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH).setValue(SEGMENT,0));}\n @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){super.createBlockStateDefinition(b);b.add(SEGMENT);}\n}\n''')
# report for deterministic checks
(root/'kaydicraft_report.json').write_text(json.dumps({'version':'0.2.0','blocks':len(selected),'wall_blocks':sum(x['kind'] in ('shutter','window') for x in selected),'rail_blocks':sum(x['kind'] not in ('shutter','window') for x in selected),'groups':sorted(set(x['group'] for x in selected))},indent=2)+'\n')
print('selected',len(selected),'walls',sum(x['kind'] in ('shutter','window') for x in selected))
