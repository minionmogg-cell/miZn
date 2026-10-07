package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Server-authoritative decoration workbench endpoint. The compact menu sends
 * only a selected block id; all material, distance and price checks remain on
 * the server. */
public final class DecorWorkbenchBlock extends Block {
    public DecorWorkbenchBlock(BlockBehaviour.Properties properties) { super(properties); }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
            Player player, BlockHitResult hit) {
        if (!level.isClientSide()) {
            DecorWorkbenchCatalog.report((net.minecraft.server.level.ServerPlayer) player);
            player.sendSystemMessage(Component.translatable("block.mizunocraft.decor_workbench.help"));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
