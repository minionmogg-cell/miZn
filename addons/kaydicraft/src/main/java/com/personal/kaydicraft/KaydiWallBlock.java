package com.personal.kaydicraft;
import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.Direction;
/** Thin wall decoration: placement is restricted to the clicked side; yaw is cardinal. */
final class KaydiWallBlock extends ModelShapeBlock {
 KaydiWallBlock(String id, BlockBehaviour.Properties properties){ super(id,properties); }
 @Override public BlockState getStateForPlacement(BlockPlaceContext c){
  Direction f=c.getClickedFace();
  if(!f.getAxis().isHorizontal()) return null;
  int yaw=switch(f){case EAST->2;case SOUTH->4;case WEST->6;default->0;};
  return defaultBlockState().setValue(YAW,yaw);
 }
}
