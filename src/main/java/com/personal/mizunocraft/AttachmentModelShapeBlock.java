package com.personal.mizunocraft;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/** Plant and hanging greenery attachment position: floor, wall, or ceiling. */
public class AttachmentModelShapeBlock extends ModelShapeBlock {
    public enum Attachment implements StringRepresentable {
        FLOOR("floor"), WALL("wall"), CEILING("ceiling");
        private final String name;
        Attachment(String name) { this.name = name; }
        @Override public String getSerializedName() { return name; }
    }
    public static final EnumProperty<Attachment> ATTACHMENT = EnumProperty.create("attachment", Attachment.class);

    public AttachmentModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties);
        registerDefaultState(defaultBlockState().setValue(ATTACHMENT, Attachment.FLOOR));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder); builder.add(ATTACHMENT);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        Attachment a = context.getClickedFace().getAxis().isVertical()
                ? (context.getClickedFace().getStepY() > 0 ? Attachment.FLOOR : Attachment.CEILING)
                : Attachment.WALL;
        int yaw = a == Attachment.WALL ? switch (context.getClickedFace()) {
            case EAST -> 2; case SOUTH -> 4; case WEST -> 6; default -> 0;
        } : viewYaw(context);
        return defaultBlockState().setValue(ATTACHMENT, a).setValue(YAW, yaw);
    }
}
