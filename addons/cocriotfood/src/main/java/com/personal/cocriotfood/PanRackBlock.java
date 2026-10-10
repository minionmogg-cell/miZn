package com.personal.cocriotfood;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Model-shaped rack whose block entity holds any placed item. */
public final class PanRackBlock extends ModelShapeBlock implements EntityBlock {
    public PanRackBlock(String id, Properties properties) {
        super(id, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PanRackBlockEntity(pos, state);
    }

    @Override
    protected void onRemove(BlockState state, net.minecraft.world.level.Level level,
                            BlockPos pos, BlockState replacement, boolean moved) {
        if (state.getBlock() != replacement.getBlock() && !level.isClientSide()
            && level.getBlockEntity(pos) instanceof PanRackBlockEntity rack
            && !rack.content().isEmpty()) {
            popResource(level, pos, rack.content().copy());
            rack.setContent(ItemStack.EMPTY);
        }
        super.onRemove(state, level, pos, replacement, moved);
    }
}
