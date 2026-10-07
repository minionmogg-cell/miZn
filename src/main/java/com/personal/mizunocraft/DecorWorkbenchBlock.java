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
import net.minecraft.world.phys.BlockHitResult;

public final class DecorWorkbenchBlock extends Block {
    public DecorWorkbenchBlock(BlockBehaviour.Properties properties) { super(properties); }
    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide && !player.isSpectator() && level.mayInteract(player, pos))
            player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new DecorWorkbenchMenu(id, inventory, pos),
                    Component.translatable("block.mizunocraft.decor_workbench")), pos);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
}
