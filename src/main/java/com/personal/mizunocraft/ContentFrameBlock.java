package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Existing decorative geometry with a single server-owned content slot. */
public final class ContentFrameBlock extends ModelShapeBlock implements EntityBlock {
    private final String frameId;
    public ContentFrameBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties);
        frameId = id;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ContentFrameBlockEntity(pos, state);
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        if (ContentFrameIds.tablecloth(frameId)) {
            if (level.getBlockEntity(pos) instanceof ContentFrameBlockEntity frame
                    && frame.underlay().getItem() instanceof BlockItem item) {
                VoxelShape below = item.getBlock().defaultBlockState().getShape(level, pos);
                return Shapes.or(below, box(0, 15.99, 0, 16, 16.01, 16));
            }
            return box(0, 15.99, 0, 16, 16.01, 16);
        }
        return super.getCollisionShape(state, level, pos, context);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moved) {
        if (state.getBlock() != replacement.getBlock() && !level.isClientSide()
                && level.getBlockEntity(pos) instanceof ContentFrameBlockEntity frame) {
            if (!frame.content().isEmpty()) popResource(level, pos, frame.content().copy());
            if (!frame.underlay().isEmpty()) popResource(level, pos, frame.underlay().copy());
            frame.setContent(net.minecraft.world.item.ItemStack.EMPTY);
            frame.setUnderlay(net.minecraft.world.item.ItemStack.EMPTY);
        }
        super.onRemove(state, level, pos, replacement, moved);
    }
}
