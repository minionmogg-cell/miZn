package com.personal.mizunocraft;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

final class ContentFrameEvents {
    static void register() { NeoForge.EVENT_BUS.addListener(ContentFrameEvents::interact); }

    private static void interact(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND
                || !(event.getLevel().getBlockState(event.getPos()).getBlock() instanceof ContentFrameBlock)
                || event.getEntity().getMainHandItem().getItem() instanceof RotationKeyItem) return;
        if (!(event.getLevel().getBlockEntity(event.getPos()) instanceof ContentFrameBlockEntity frame)) return;
        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        String id = event.getLevel().getBlockState(event.getPos()).getBlock()
                .builtInRegistryHolder().key().location().getPath();
        // Bed block entities exist only to recover saved 1.1.x contents.
        if (ContentFrameIds.bed(id)) return;
        if (ContentFrameIds.tablecloth(id)) {
            if (!event.getEntity().isShiftKeyDown()) return;
            if (held.isEmpty() && frame.underlay().isEmpty()) return;
            if (!held.isEmpty() && (!(held.getItem() instanceof BlockItem) || !frame.underlay().isEmpty())) return;
            event.setCanceled(true);
            event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
            if (!(event.getLevel() instanceof ServerLevel server)) return;
            var player = event.getEntity();
            if (player.distanceToSqr(Vec3.atCenterOf(event.getPos())) > 36 || !player.mayBuild()
                    || !server.mayInteract(player, event.getPos())) return;
            if (held.isEmpty()) {
                ItemStack removed = frame.underlay().copy();
                frame.setUnderlay(ItemStack.EMPTY);
                if (!player.getInventory().add(removed)) player.drop(removed, false);
            } else {
                frame.setUnderlay(held);
                if (!player.getAbilities().instabuild) held.shrink(1);
            }
            return;
        }
        if (ContentFrameIds.display(id) && !held.isEmpty() && !held.is(MizunoTags.DISPLAY_CONTENT)) return;
        if (held.isEmpty() && frame.content().isEmpty()) return;
        if (!held.isEmpty() && !frame.content().isEmpty()) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        var player = event.getEntity();
        if (player.distanceToSqr(Vec3.atCenterOf(event.getPos())) > 36 || !player.mayBuild()
                || !level.mayInteract(player, event.getPos())) return;
        if (held.isEmpty()) {
            ItemStack removed = frame.content().copy();
            frame.setContent(ItemStack.EMPTY);
            if (!player.getInventory().add(removed)) player.drop(removed, false);
        } else {
            frame.setContent(held);
            if (!player.getAbilities().instabuild) held.shrink(1);
        }
    }
}
