package com.personal.cocriotfood;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

/** Two-block rack whose block entities hold items on the shelves. */
public final class PanRackBlock extends ModelShapeBlock implements EntityBlock {
    public static final EnumProperty<DoubleBlockHalf> HALF = EnumProperty.create("half", DoubleBlockHalf.class);

    public PanRackBlock(String id, Properties properties) {
        super(id, properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(HALF, DoubleBlockHalf.LOWER));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HALF);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var pos = context.getClickedPos();
        var level = context.getLevel();
        if (pos.getY() >= level.getMaxBuildHeight() - 1) return null;
        if (!level.getBlockState(pos.above()).canBeReplaced()) return null;
        return this.defaultBlockState()
            .setValue(HALF, DoubleBlockHalf.LOWER)
            .setValue(ModelShapeBlock.YAW, viewYaw(context));
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state,
                            net.minecraft.world.entity.LivingEntity placer, ItemStack stack) {
        level.setBlock(pos.above(), state.setValue(HALF, DoubleBlockHalf.UPPER), 3);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moved) {
        if (state.getBlock() != replacement.getBlock()) {
            var other = state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos.above();
            var partner = level.getBlockState(other);
            if (partner.getBlock() == state.getBlock() && partner.getValue(HALF) != state.getValue(HALF)) {
                level.removeBlock(other, false);
                level.levelEvent(2001, other, Block.getId(partner));
            }
            if (!level.isClientSide() && level.getBlockEntity(pos) instanceof PanRackBlockEntity rack) {
                rack.dropAll();
            }
        }
        super.onRemove(state, level, pos, replacement, moved);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new PanRackBlockEntity(pos, state);
    }
}
