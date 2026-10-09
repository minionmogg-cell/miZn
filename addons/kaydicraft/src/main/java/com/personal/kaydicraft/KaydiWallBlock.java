package com.personal.kaydicraft;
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

final class KaydiShutterBlock extends KaydiWallBlock {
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
