import json, math, shutil, re, zipfile
from pathlib import Path
root=Path(__file__).resolve().parents[1]
res=root/'src/main/resources/assets/kaydicraft'; src_models=res/'models/source'; src_tex=res/'textures/block'
report=json.loads((root/'import_report.json').read_text())
selected=[x for x in report['included'] if x['kind']=='shutter']
selected_ids={x['id'] for x in selected}
# preserve source models and only referenced textures before clearing generated resource tree
backup=Path('/tmp/kaydi_selected'); shutil.rmtree(backup,ignore_errors=True); (backup/'models').mkdir(parents=True); (backup/'textures').mkdir(parents=True)
for x in selected:
    p=src_models/(x['id']+'.json'); shutil.copy2(p,backup/'models'/p.name)
    d=json.loads(p.read_text())
    # Narrow shutters: rebuild from the pristine CIT model every run. The
    # source folder is regenerated output; re-reading it compounds previous
    # transforms and has already eaten the right-side trim elements of the
    # long narrow panels (original CIT has 26 elements, we were left with 9).
    # The CIT original is a mirrored pair (x -7..0 and 16..23): keep the left
    # panel, anchor it to the block's left edge (x+7), shift z+1 into the
    # cell; the key rotation flips to the mirrored copy (x -> 16-x).
    if x['id'].startswith('narrowshutters_'):
        _cit=zipfile.ZipFile(Path(__file__).resolve().parent.parent/'source-packs'/'Kaydicraft.zip')
        wood=x['id'].split('_')[1]
        cit_name=x['id'][len('narrowshutters_'+wood+'_'):]
        cit='assets/minecraft/optifine/cit/narrowshutters/%s/%s.json'%(wood,cit_name)
        d=json.loads(_cit.read(cit))
        d['render_type']='minecraft:cutout'
        # CIT textures are pack-relative (assets/minecraft/textures/...);
        # retarget them into the addon namespace like the import did.
        d['textures']={k:('kaydicraft:'+v if ':' not in v else v) for k,v in d.get('textures',{}).items()}
        keep=[e for e in d['elements'] if e['from'][0]<8]
        for e in keep:
            e['from'][0]+=7; e['to'][0]+=7
            e['from'][2]+=1; e['to'][2]+=1
            rot=e.get('rotation')
            if rot and 'origin' in rot:
                rot['origin'][0]+=7; rot['origin'][2]+=1
        d['elements']=keep
        (backup/'models'/p.name).write_text(json.dumps(d))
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
# Remove stale data files for excluded frames and recreate only addon-owned data roots.
data_root=root/'src/main/resources/data'
shutil.rmtree(data_root/'kaydicraft',ignore_errors=True)
shutil.rmtree(data_root/'mizunocraft/tags/block/decor_outputs',ignore_errors=True)
(data_root/'kaydicraft/loot_table/blocks').mkdir(parents=True,exist_ok=True)
(data_root/'mizunocraft/tags/block/decor_outputs').mkdir(parents=True,exist_ok=True)

# geometry helper with validation (axis aligned source elements; rotated elements are conservatively enveloped)
def validate_coords(coords, model_name, elem_idx):
    """Validate and clamp coordinates to Minecraft's valid range"""
    for i, c in enumerate(coords):
        if c < -16 or c > 32:
            print(f"WARNING: {model_name} element {elem_idx} axis {i}: coordinate {c} outside [-16,32], clamping")
            coords[i] = max(-16, min(32, c))
    return coords

def boxes(model, model_name='unknown'):
    out=[]
    for idx, e in enumerate(model.get('elements',[])):
        if not e.get('faces'): continue
        a=e.get('from',[0,0,0]); b=e.get('to',[16,16,16])
        # Validate coordinates
        a = validate_coords([float(a[0]), float(a[1]), float(a[2])], model_name, idx)
        b = validate_coords([float(b[0]), float(b[1]), float(b[2])], model_name, idx)
        # Ensure min < max for each axis
        box = [min(a[0],b[0]), min(a[1],b[1]), min(a[2],b[2]), max(a[0],b[0]), max(a[1],b[1]), max(a[2],b[2])]
        # Ensure minimum thickness of 0.125 pixels
        for i in range(3):
            if box[i+3] - box[i] < 0.125:
                mid = (box[i] + box[i+3]) / 2
                box[i] = mid - 0.0625
                box[i+3] = mid + 0.0625
        out.append(box)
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
 if min(e['from'][2] for e in m['elements']) < 0:
  for e in m['elements']:
   e['from'][2] += 1; e['to'][2] += 1
   if 'rotation' in e: e['rotation']['origin'][2] += 1
  write(res/'models/source'/(n+'.json'),m)
 write(res/'models/block'/(n+'.json'),m); write(res/'models/item'/(n+'.json'),{'parent':f'kaydicraft:block/{n}'})
 if x['kind'] in ('shutter','window'):
  narrow=n.startswith('narrowshutters_')
  if narrow:
   # Mirrored copy with real flipped geometry: the rotation key flips the
   # panel left<->right. A negative-scale transform matrix would invert
   # face winding and the model would be backface-culled to nothing.
   src_m=json.loads((res/'models/source'/(n+'.json')).read_text())
   mel=[]
   for e in src_m.get('elements',[]):
    e=json.loads(json.dumps(e))
    e['from'][0]=16-e['from'][0]; e['to'][0]=16-e['to'][0]
    if e['from'][0]>e['to'][0]: e['from'][0],e['to'][0]=e['to'][0],e['from'][0]
    rot=e.get('rotation')
    if rot and 'origin' in rot: rot['origin'][0]=16-rot['origin'][0]
    mel.append(e)
   write(res/'models/block'/(n+'_m.json'),{'parent':f'kaydicraft:block/{n}','elements':mel})
  variants={}
  for d,y in (('north',180),('east',90),('south',0),('west',270)):
   for seg in (range(4) if x['kind']=='shutter' else range(1)):
    key=f'facing={d}'+(f',segment={seg}' if x['kind']=='shutter' else '')
    if narrow: key+=',mirror=false'
    variants[key]={'model':f'kaydicraft:block/{n}','y':y}
  for d,x_rot in (('up',90),('down',270)):
   for seg in (range(4) if x['kind']=='shutter' else range(1)):
    key=f'facing={d}'+(f',segment={seg}' if x['kind']=='shutter' else '')
    if narrow: key+=',mirror=false'
    variants[key]={'model':f'kaydicraft:block/{n}','x':x_rot}
  if narrow:
   for d,y in (('north',180),('east',90),('south',0),('west',270)):
    for seg in range(4):
     variants[f'facing={d},segment={seg},mirror=true']={'model':f'kaydicraft:block/{n}_m','y':y}
   for d,x_rot in (('up',90),('down',270)):
    for seg in range(4):
     variants[f'facing={d},segment={seg},mirror=true']={'model':f'kaydicraft:block/{n}_m','x':x_rot}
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
 write(root/'src/main/resources/data/kaydicraft/loot_table/blocks'/(n+'.json'),{'type':'minecraft:block','pools':[{'rolls':1,'entries':[{'type':'minecraft:item','name':'kaydicraft:'+n}],'conditions':[{'condition':'minecraft:survives_explosion'}]}]})
 write(root/'src/main/resources/data/mizunocraft/tags/block/decor_outputs/furniture.json',{'replace':False,'values':['kaydicraft:'+x['id'] for x in selected]})

# lang
for locale in ('en_us','ru_ru'):
 lang={'itemGroup.kaydicraft':'Kaydicraft'}
 for x in selected: lang['block.kaydicraft.'+x['id']]=x['id'].replace('_',' ').title()
 write(res/'lang'/(locale+'.json'),lang)

# Java registration
java=root/'src/main/java/com/personal/kaydicraft'; shutil.rmtree(java); java.mkdir(parents=True)
lines=['package com.personal.kaydicraft;','import com.personal.mizunocraft.*;','import net.minecraft.core.registries.Registries;','import net.minecraft.network.chat.Component;','import net.minecraft.resources.ResourceLocation;','import net.minecraft.world.item.*;','import net.minecraft.world.level.block.*;','import net.minecraft.world.level.block.state.BlockBehaviour;','import net.neoforged.bus.api.IEventBus;','import net.neoforged.fml.common.Mod;','import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;','import net.neoforged.neoforge.registries.*;','import java.util.*;','@Mod(KaydicraftAddon.MODID) public final class KaydicraftAddon {','public static final String MODID="kaydicraft"; static final DeferredRegister.Blocks BLOCKS=DeferredRegister.createBlocks(MODID); static final DeferredRegister.Items ITEMS=DeferredRegister.createItems(MODID); static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,MODID); static final List<DeferredHolder<Item,BlockItem>> DISPLAY=new ArrayList<>(); static int wallCount;','public KaydicraftAddon(IEventBus bus){register(); TABS.register("kaydicraft",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.kaydicraft")).icon(()->DISPLAY.get(0).get().getDefaultInstance()).displayItems((p,o)->DISPLAY.forEach(x->o.accept(x.get()))).build()); BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus); bus.addListener(this::setup);}','static BlockBehaviour.Properties props(){return BlockBehaviour.Properties.of().strength(0.5f);}','static void register(){']
for x in selected:
 n=x['id']; model_data = json.loads((res/'models/source'/(n+'.json')).read_text())
 box_data = boxes(model_data, n)
 arr='new double[][]{'+','.join('new double[]{'+','.join(str(v) for v in b)+'}' for b in box_data)+'}'
 if x['kind'] in ('shutter','window'):
  cls='KaydiNarrowBlock' if n.startswith('narrowshutters_') else ('KaydiShutterBlock' if x['kind']=='shutter' else 'KaydiWallBlock')
  ctor=f'new {cls}(MODID+":{n}",props(),{arr})'; lines.append(f'add("{n}",{arr},()->{ctor},true);')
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

# Optimized wall block with shape caching and 6-directional placement
(java/'KaydiWallBlock.java').write_text('''package com.personal.kaydicraft;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.*;
import java.util.EnumMap;

/** Wall mounted shutters and window inserts with cached visual bounds. */
 class KaydiWallBlock extends Block {
 static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.values());
 final double[][] boxes;
 final EnumMap<Direction, VoxelShape> shapeCache = new EnumMap<>(Direction.class);
 
 KaydiWallBlock(String id,BlockBehaviour.Properties p,double[][] boxes){
  super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));
  this.boxes=boxes;
  registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH));
  // Pre-compute and cache shapes for all 6 directions
  for(Direction dir : Direction.values()) {
   shapeCache.put(dir, computeShape(dir,boxes));
  }
 }
 
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);}
 
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){
  // Use the clicked face as the attachment direction
  return defaultBlockState().setValue(FACING,c.getClickedFace());
 }
 
 VoxelShape computeShape(Direction f,double[][] src){
  VoxelShape out=Shapes.empty();
  for(double[] r:src){
   double x1=r[0], y1=r[1], z1=r[2], x2=r[3], y2=r[4], z2=r[5];
  double[] b;
  switch(f){
   case NORTH: b=new double[]{16-x2,y1,16-z2,16-x1,y2,16-z1}; break;
   case EAST: b=new double[]{16-z2,y1,x1,16-z1,y2,x2}; break;
   case WEST: b=new double[]{z1,y1,16-x2,z2,y2,16-x1}; break;
   case UP: b=new double[]{x1,z1,y1,x2,z2,y2}; break; // x=90 visual: panel lies on the cell floor
   case DOWN: b=new double[]{x1,16-z2,y1,x2,16-z1,y2}; break; // x=270 visual: panel lies flat against the ceiling
   default: b=r;
  }
  double bx1=Math.max(0,Math.min(16,b[0])),by1=Math.max(0,Math.min(16,b[1])),bz1=Math.max(0,Math.min(16,b[2]));
  double bx2=Math.max(0,Math.min(16,b[3])),by2=Math.max(0,Math.min(16,b[4])),bz2=Math.max(0,Math.min(16,b[5]));
  if(bx1<bx2&&by1<by2&&bz1<bz2) out=Shapes.or(out,Block.box(bx1,by1,bz1,bx2,by2,bz2));
 }
  return out.optimize();
 }
 
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){
  return shapeCache.get(s.getValue(FACING));
 }
 
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){
  // Shutters are solid: reuse the cached facing shape instead of empty.
  return shapeCache.get(s.getValue(FACING)); }
 @Override public net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack stack,BlockState state,net.minecraft.world.level.Level level,net.minecraft.core.BlockPos pos,net.minecraft.world.entity.player.Player player,net.minecraft.world.InteractionHand hand,net.minecraft.world.phys.BlockHitResult hit){
  // Rotate with the core rotation key; the key PASSes blocks it does not
  // know, so vanilla reaches this block hook. Other items behave as usual.
  if(!(stack.getItem() instanceof com.personal.mizunocraft.RotationKeyItem)) return super.useItemOn(stack,state,level,pos,player,hand,hit);
  if(level.isClientSide()) return net.minecraft.world.ItemInteractionResult.SUCCESS;
  Direction current=state.getValue(FACING);
  Direction[] order={Direction.NORTH,Direction.EAST,Direction.SOUTH,Direction.WEST,Direction.UP,Direction.DOWN};
  for(int i=0;i<order.length;i++) if(order[i]==current){
   level.setBlock(pos,state.setValue(FACING,order[(i+1)%order.length]),3);
   return net.minecraft.world.ItemInteractionResult.CONSUME;
  }
  return super.useItemOn(stack,state,level,pos,player,hand,hit);
 }
}

class KaydiShutterBlock extends KaydiWallBlock {
 static final IntegerProperty SEGMENT=IntegerProperty.create("segment",0,3);
 KaydiShutterBlock(String id,BlockBehaviour.Properties p,double[][] boxes){
  super(id,p,boxes);
  registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH).setValue(SEGMENT,0));
 }
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){
  super.createBlockStateDefinition(b);
  b.add(SEGMENT);
 }
}


/** Narrow panels sit on the block's left edge; the key flips them left<->right. */
final class KaydiNarrowBlock extends KaydiShutterBlock {
 static final net.minecraft.world.level.block.state.properties.BooleanProperty MIRROR=net.minecraft.world.level.block.state.properties.BooleanProperty.create("mirror");
 private final EnumMap<Direction, VoxelShape> mirrorCache = new EnumMap<>(Direction.class);
 KaydiNarrowBlock(String id,BlockBehaviour.Properties p,double[][] boxes){
  super(id,p,boxes);
  registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH).setValue(SEGMENT,0).setValue(MIRROR,false));
  for(Direction dir : Direction.values()) mirrorCache.put(dir,computeShape(dir,flipped()));
 }
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){
  super.createBlockStateDefinition(b);
  b.add(MIRROR);
 }
 private double[][] flipped(){
  double[][] out=new double[boxes.length][];
  for(int i=0;i<boxes.length;i++){double[] r=boxes[i];out[i]=new double[]{16-r[3],r[1],r[2],16-r[0],r[4],r[5]};}
  return out;
 }
 private VoxelShape shapeFor(BlockState s){
  return s.getValue(MIRROR)?mirrorCache.get(s.getValue(FACING)):shapeCache.get(s.getValue(FACING));
 }
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){ return shapeFor(s); }
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){ return shapeFor(s); }
 @Override public net.minecraft.world.ItemInteractionResult useItemOn(net.minecraft.world.item.ItemStack stack,BlockState state,net.minecraft.world.level.Level level,net.minecraft.core.BlockPos pos,net.minecraft.world.entity.player.Player player,net.minecraft.world.InteractionHand hand,net.minecraft.world.phys.BlockHitResult hit){
  if(!(stack.getItem() instanceof com.personal.mizunocraft.RotationKeyItem)) return super.useItemOn(stack,state,level,pos,player,hand,hit);
  if(level.isClientSide()) return net.minecraft.world.ItemInteractionResult.SUCCESS;
  level.setBlock(pos,state.cycle(MIRROR),3);
  return net.minecraft.world.ItemInteractionResult.CONSUME;
 }
}
''')
# report for deterministic checks
(root/'kaydicraft_report.json').write_text(json.dumps({'version':'0.2.0','blocks':len(selected),'wall_blocks':sum(x['kind'] in ('shutter','window') for x in selected),'rail_blocks':sum(x['kind'] not in ('shutter','window') for x in selected),'groups':sorted(set(x['group'] for x in selected))},indent=2)+'\n')
print('selected',len(selected),'walls',sum(x['kind'] in ('shutter','window') for x in selected))
