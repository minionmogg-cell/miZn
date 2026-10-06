package com.personal.mizunocraft;

import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/** Tabletop props can stand normally, lie on a side, or be upside down. */
public final class SmallModelShapeBlock extends ModelShapeBlock {
    public enum Face implements StringRepresentable {
        NORMAL("normal"), SIDE("side"), UPSIDE_DOWN("upside_down");
        private final String name;
        Face(String name) { this.name = name; }
        @Override public String getSerializedName() { return name; }
    }

    public static final EnumProperty<Face> FACE = EnumProperty.create("face", Face.class);

    public SmallModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties);
        registerDefaultState(defaultBlockState().setValue(FACE, Face.NORMAL));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACE);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return super.getStateForPlacement(context).setValue(FACE, Face.NORMAL);
    }
}
