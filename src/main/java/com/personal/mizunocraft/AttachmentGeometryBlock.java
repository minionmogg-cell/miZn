package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Repaired plants and Hananacraft furniture: yaw (8) x attachment (3), no extra properties. */
public final class AttachmentGeometryBlock extends AttachmentModelShapeBlock {
    private final String modelId;
    public AttachmentGeometryBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties.dynamicShape());
        modelId = id;
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Direction face = context.getClickedFace();
        Attachment position = face == Direction.UP ? Attachment.FLOOR
                : face == Direction.DOWN ? Attachment.CEILING : Attachment.WALL;
        int yaw = position == Attachment.WALL ? cardinalYaw(face)
                : modelId.contains("vine_") ? cardinalYaw(context.getHorizontalDirection().getOpposite())
                : viewYaw(context);
        return defaultBlockState().setValue(ATTACHMENT, position).setValue(YAW, yaw);
    }

    private static int cardinalYaw(Direction face) {
        return switch (face) { case EAST -> 2; case SOUTH -> 4; case WEST -> 6; default -> 0; };
    }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return AttachmentShapes.find(modelId).forState(state.getValue(YAW), state.getValue(ATTACHMENT).ordinal());
    }
    @Override public VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return AttachmentShapes.find(modelId).passable() ? Shapes.empty() : getShape(state, level, pos, context);
    }
}
