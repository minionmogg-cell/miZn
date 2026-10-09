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
/** Wall mounted shutters and window frames. The clicked support face is retained and the back is flush to it. */
class KaydiWallBlock extends Block {
 static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.NORTH,Direction.EAST,Direction.SOUTH,Direction.WEST);
 private final double[][] boxes;
 KaydiWallBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));this.boxes=boxes;registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH));}
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);}
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){Direction face=c.getClickedFace(); return face.getAxis().isHorizontal()?defaultBlockState().setValue(FACING,face):null;}
 @Override public boolean canSurvive(BlockState s,BlockGetter level,net.minecraft.core.BlockPos pos){return level.getBlockState(pos.relative(s.getValue(FACING).getOpposite())).isFaceSturdy(level,pos.relative(s.getValue(FACING).getOpposite()),s.getValue(FACING));}
 private VoxelShape shape(BlockState s){Direction f=s.getValue(FACING); VoxelShape out=Shapes.empty(); for(double[] r:boxes){double[] b=r.clone(); if(f==Direction.EAST||f==Direction.WEST)b=new double[]{r[2],r[1],r[0],r[5],r[4],r[3]}; if(f==Direction.SOUTH||f==Direction.WEST)b=new double[]{16-b[3],b[1],16-b[5],16-b[0],b[4],b[2]}; out=Shapes.or(out,Block.box(Math.min(b[0],b[3]),Math.min(b[1],b[4]),Math.min(b[2],b[5]),Math.max(b[0],b[3]),Math.max(b[1],b[4]),Math.max(b[2],b[5])));} return out;}
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
}
final class KaydiShutterBlock extends KaydiWallBlock {
 static final IntegerProperty SEGMENT=IntegerProperty.create("segment",0,3);
 KaydiShutterBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(id,p,boxes);registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH).setValue(SEGMENT,0));}
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);b.add(SEGMENT);}
}
