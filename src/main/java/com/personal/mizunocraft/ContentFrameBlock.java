package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;

/** Existing decorative geometry with a single server-owned content slot. */
public final class ContentFrameBlock extends ModelShapeBlock implements EntityBlock {
    public ContentFrameBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ContentFrameBlockEntity(pos, state);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moved) {
        if (state.getBlock() != replacement.getBlock() && !level.isClientSide()
                && level.getBlockEntity(pos) instanceof ContentFrameBlockEntity frame) {
            if (!frame.content().isEmpty()) popResource(level, pos, frame.content().copy());
            frame.setContent(net.minecraft.world.item.ItemStack.EMPTY);
        }
        super.onRemove(state, level, pos, replacement, moved);
    }
}
