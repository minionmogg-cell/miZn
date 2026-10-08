package com.personal.marcraft;
import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
final class TrayBlock extends ModelShapeBlock implements EntityBlock {
    TrayBlock(String id,BlockBehaviour.Properties properties){super(id,properties);}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new TrayBlockEntity(pos,state);}
    @Override protected void onRemove(BlockState state,Level level,BlockPos pos,BlockState next,boolean moved){
        if(state.getBlock()!=next.getBlock() && !level.isClientSide() && level.getBlockEntity(pos) instanceof TrayBlockEntity tray) tray.dropAll();
        super.onRemove(state,level,pos,next,moved);
    }
}
