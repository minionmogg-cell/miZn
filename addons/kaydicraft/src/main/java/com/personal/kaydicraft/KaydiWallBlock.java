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
/** Thin wall-mounted frame with clicked-face placement and four cardinal rotations. */
class KaydiWallBlock extends Block {
 static final EnumProperty<Direction> FACING=EnumProperty.create("facing",Direction.class,Direction.NORTH,Direction.EAST,Direction.SOUTH,Direction.WEST);
 static final IntegerProperty SEGMENT=IntegerProperty.create("segment",0,3);
 protected final double[][] boxes;
 KaydiWallBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(p.noOcclusion().isSuffocating((s,l,pos)->false).isViewBlocking((s,l,pos)->false));this.boxes=boxes;registerDefaultState(defaultBlockState().setValue(FACING,Direction.NORTH));}
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){b.add(FACING);}
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){Direction f=c.getClickedFace();return f.getAxis().isHorizontal()?defaultBlockState().setValue(FACING,f):null;}
 protected VoxelShape shape(BlockState s){Direction f=s.getValue(FACING);VoxelShape out=Shapes.empty();for(double[] raw:boxes){double[] b=raw.clone();if(f==Direction.EAST||f==Direction.WEST)b=new double[]{raw[2],raw[1],raw[0],raw[5],raw[4],raw[3]};if(f==Direction.SOUTH||f==Direction.WEST)b=new double[]{16-b[3],b[1],16-b[5],16-b[0],b[4],b[2]};double x1=Math.min(b[0],b[3]), x2=Math.max(b[0],b[3]), y1=Math.min(b[1],b[4]), y2=Math.max(b[1],b[4]), z1=Math.min(b[2],b[5]), z2=Math.max(b[2],b[5]); out=Shapes.or(out,Block.box(x1,y1,z1,x2,y2,z2));}return out;}
 @Override public VoxelShape getShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
 @Override public VoxelShape getCollisionShape(BlockState s,BlockGetter l,net.minecraft.core.BlockPos p,CollisionContext c){return shape(s);}
}
final class KaydiShutterBlock extends KaydiWallBlock {
 KaydiShutterBlock(String id,BlockBehaviour.Properties p,double[][] boxes){super(id,p,boxes);registerDefaultState(defaultBlockState().setValue(SEGMENT,0));}
 @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState>b){super.createBlockStateDefinition(b);b.add(SEGMENT);}
}
