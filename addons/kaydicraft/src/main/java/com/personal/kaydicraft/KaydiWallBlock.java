package com.personal.kaydicraft;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.*;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.*;
final class KaydiWallBlock extends Block {
 static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.NORTH,Direction.EAST,Direction.SOUTH,Direction.WEST); static final IntegerProperty SEGMENT=IntegerProperty.create("segment",0,3); private final double[][] boxes; private final boolean shutter;
 KaydiWallBlock(String id,BlockBehaviour.Properties p,boolean shutter,double[][] boxes){super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));this.boxes=boxes;this.shutter=shutter;BlockState state=stateDefinition.any().setValue(FACING,Direction.NORTH);if(shutter)state=state.setValue(SEGMENT,0);registerDefaultState(state);}
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);if(shutter)b.add(SEGMENT);}
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){Direction f=c.getClickedFace();return f.getAxis().isHorizontal()?defaultBlockState().setValue(FACING,f):null;}
 private VoxelShape shape(BlockState s){Direction f=s.getValue(FACING);VoxelShape out=Shapes.empty();for(double[] raw:boxes){double[] b=raw.clone();if(f==Direction.EAST||f==Direction.WEST)b=new double[]{raw[2],raw[1],raw[0],raw[5],raw[4],raw[3]};if(f==Direction.SOUTH||f==Direction.WEST)b=new double[]{16-b[3],b[1],16-b[5],16-b[0],b[4],16-b[2]};out=Shapes.or(out,Block.box(b[0],b[1],b[2],b[3],b[4],b[5]));}return out;}
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
}
