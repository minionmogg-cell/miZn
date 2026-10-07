package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.BlockHitResult;

public final class DecorWorkbenchBlock extends ModelShapeBlock {
    public DecorWorkbenchBlock(BlockBehaviour.Properties properties) { super("decor_workbench", properties); }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        return context.getClickedFace().getAxis().isVertical() && context.getClickedFace().getStepY() > 0
                ? super.getStateForPlacement(context) : null;
    }
    @Override public VoxelShape getCollisionShape(BlockState state, net.minecraft.world.level.BlockGetter level,
                                                   BlockPos pos, CollisionContext context) {
        // The visual cabinet/tool wall extends above the block; keep physical occupancy in its 0..16 core.
        return Shapes.block();
    }
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && !player.isSpectator() && level.mayInteract(player, pos))
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new DecorWorkbenchMenu(id, inventory, pos),
                    Component.translatable("block.mizunocraft.decor_workbench")), pos);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
