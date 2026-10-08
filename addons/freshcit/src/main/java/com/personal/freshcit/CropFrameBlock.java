package com.personal.freshcit;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

/** Existing eight-yaw frame with a saved crop in its open centre. */
public final class CropFrameBlock extends ModelShapeBlock implements EntityBlock, BonemealableBlock {
    CropFrameBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties.forceSolidOff().randomTicks());
    }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CropFrameBlockEntity(pos, state);
    }
    @Override protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame) frame.randomGrow(level, random);
    }
    @Override protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighbor, BlockPos neighborPos, boolean moved) {
        if (level instanceof ServerLevel server && level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame
                && !frame.hasSoil()) frame.dropCrop(server);
        super.neighborChanged(state, level, pos, neighbor, neighborPos, moved);
    }
    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moved) {
        if (state.getBlock() != replacement.getBlock() && level instanceof ServerLevel server
                && level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame) frame.dropCrop(server);
        super.onRemove(state, level, pos, replacement, moved);
    }
    @Override public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame && frame.canGrow();
    }
    @Override public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return isValidBonemealTarget(level, pos, state);
    }
    @Override public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        if (level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame) frame.fertilize(random);
    }
}
