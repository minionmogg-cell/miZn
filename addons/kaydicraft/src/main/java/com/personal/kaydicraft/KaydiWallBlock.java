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

/** Wall mounted shutters and window frames with 6-directional placement and optimized shape caching. */
class KaydiWallBlock extends Block {
 static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.values());
 private final double[][] boxes;
 private final EnumMap<Direction, VoxelShape> shapeCache = new EnumMap<>(Direction.class);
 
 KaydiWallBlock(String id,BlockBehaviour.Properties p,double[][] boxes){
  super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));
  this.boxes=boxes;
  registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH));
  // Pre-compute and cache shapes for all 6 directions
  for(Direction dir : Direction.values()) {
   shapeCache.put(dir, computeShape(dir));
  }
 }
 
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);}
 
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){
  // Use the clicked face as the attachment direction
  return defaultBlockState().setValue(FACING,c.getClickedFace());
 }
 
 private VoxelShape computeShape(Direction f){
  VoxelShape out=Shapes.empty();
  for(double[] r:boxes){
   // Clamp coordinates to valid Minecraft range [0, 16]
   double x1 = Math.max(0, Math.min(16, r[0]));
   double y1 = Math.max(0, Math.min(16, r[1]));
   double z1 = Math.max(0, Math.min(16, r[2]));
   double x2 = Math.max(0, Math.min(16, r[3]));
   double y2 = Math.max(0, Math.min(16, r[4]));
   double z2 = Math.max(0, Math.min(16, r[5]));
   
   double[] b = new double[]{x1, y1, z1, x2, y2, z2};
   
   // Transform coordinates based on facing direction (6 directions)
   // Original model faces NORTH (negative Z)
   switch(f) {
    case NORTH:  // No transformation
     break;
    case SOUTH:  // Rotate 180° around Y
     b = new double[]{16-x2, y1, 16-z2, 16-x1, y2, 16-z1};
     break;
    case EAST:   // Rotate 90° CW around Y
     b = new double[]{16-z2, y1, x1, 16-z1, y2, x2};
     break;
    case WEST:   // Rotate 90° CCW around Y
     b = new double[]{z1, y1, 16-x2, z2, y2, 16-x1};
     break;
    case UP:     // Rotate 90° around X (ceiling mount)
     b = new double[]{x1, 16-z2, y1, x2, 16-z1, y2};
     break;
    case DOWN:   // Rotate -90° around X (floor mount)
     b = new double[]{x1, z1, y1, x2, z2, y2};
     break;
   }
   
   // Ensure min < max and clamp again after transformation
   double bx1 = Math.max(0, Math.min(16, Math.min(b[0], b[3])));
   double by1 = Math.max(0, Math.min(16, Math.min(b[1], b[4])));
   double bz1 = Math.max(0, Math.min(16, Math.min(b[2], b[5])));
   double bx2 = Math.max(0, Math.min(16, Math.max(b[0], b[3])));
   double by2 = Math.max(0, Math.min(16, Math.max(b[1], b[4])));
   double bz2 = Math.max(0, Math.min(16, Math.max(b[2], b[5])));
   
   // Skip degenerate boxes
   if(bx2 - bx1 < 0.001 || by2 - by1 < 0.001 || bz2 - bz1 < 0.001) continue;
   
   out = Shapes.or(out, Block.box(bx1, by1, bz1, bx2, by2, bz2));
  }
  // Optimize shape for better performance
  return out.optimize();
 }
 
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){
  return shapeCache.get(s.getValue(FACING));
 }
 
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){
  return shapeCache.get(s.getValue(FACING));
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
