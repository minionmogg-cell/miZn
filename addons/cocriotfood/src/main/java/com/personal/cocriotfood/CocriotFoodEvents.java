package com.personal.cocriotfood;

import com.personal.mizunocraft.RotationKeyItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/** Right-click handling: place any item on the clicked shelf, empty hand removes. */
@EventBusSubscriber(modid = CocriotFoodAddon.MODID)
public final class CocriotFoodEvents {
    private CocriotFoodEvents() {
    }

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        var level = event.getLevel();
        var state = level.getBlockState(event.getPos());
        if (!(state.getBlock() instanceof PanRackBlock)) return;
        if (RackLayout.capacity(state) == 0) return;
        if (event.getEntity().getMainHandItem().getItem() instanceof RotationKeyItem) return;
        if (!(level.getBlockEntity(event.getPos()) instanceof PanRackBlockEntity rack)) return;
        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        if (held.isEmpty() && rack.size() > 0 && allEmpty(rack)) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        if (!(level instanceof ServerLevel server)) return;
        Player player = event.getEntity();
        if (player.distanceToSqr(Vec3.atCenterOf(event.getPos())) > 36.0
            || !player.mayBuild() || !server.mayInteract(player, event.getPos())) return;
        Vec3 localHit = RackLayout.local(event.getHitVec().getLocation(), event.getPos(), state);
        int slot = RackLayout.slot(state, localHit);
        if (slot < 0) return;
        if (!held.isEmpty()) {
            if (!rack.insert(slot, held, player.getAbilities().instabuild)) {
                event.setCancellationResult(InteractionResult.FAIL);
            }
        } else {
            ItemStack taken = rack.extract(slot);
            if (taken.isEmpty()) {
                event.setCancellationResult(InteractionResult.FAIL);
            } else if (!player.getInventory().add(taken)) {
                player.drop(taken, false);
            }
        }
    }

    private static boolean allEmpty(PanRackBlockEntity rack) {
        for (int i = 0; i < rack.size(); i++) {
            if (!rack.item(i).isEmpty()) return false;
        }
        return true;
    }
}
