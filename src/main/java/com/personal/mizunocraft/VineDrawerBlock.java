package com.personal.mizunocraft;

import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/** Placement and key behaviour scoped to vines and drawers only. */
public final class VineDrawerBlock extends AttachmentModelShapeBlock {
    public VineDrawerBlock(String id, BlockBehaviour.Properties properties) { super(id, properties); }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Attachment attachment = face == Direction.UP ? Attachment.FLOOR
                : face == Direction.DOWN ? Attachment.CEILING : Attachment.WALL;
        Direction front = attachment == Attachment.WALL ? face : context.getHorizontalDirection().getOpposite();
        int yaw = switch (front) {
            case EAST -> 2; case SOUTH -> 4; case WEST -> 6; default -> 0;
        };
        return defaultBlockState().setValue(ATTACHMENT, attachment).setValue(YAW, yaw);
    }
}
