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

/** Right-click handling: swap any held item onto the rack, empty hand removes. */
@EventBusSubscriber(modid = CocriotFoodAddon.MODID)
public final class CocriotFoodEvents {
    private CocriotFoodEvents() {
    }

    @SubscribeEvent
    public static void interact(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        if (!(event.getLevel().getBlockState(event.getPos()).getBlock() instanceof PanRackBlock)) return;
        if (event.getEntity().getMainHandItem().getItem() instanceof RotationKeyItem) return;
        if (!(event.getLevel().getBlockEntity(event.getPos()) instanceof PanRackBlockEntity rack)) return;
        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        if (held.isEmpty() && rack.content().isEmpty()) return;
        if (!held.isEmpty() && !rack.content().isEmpty()) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(event.getLevel().isClientSide()));
        if (event.getLevel() instanceof ServerLevel level) {
            Player player = event.getEntity();
            if (player.distanceToSqr(Vec3.atCenterOf(event.getPos())) > 36.0
                || !player.mayBuild() || !level.mayInteract(player, event.getPos())) return;
            if (held.isEmpty()) {
                ItemStack removed = rack.content().copy();
                rack.setContent(ItemStack.EMPTY);
                if (!player.getInventory().add(removed)) {
                    player.drop(removed, false);
                }
            } else {
                rack.setContent(held);
                if (!player.getAbilities().instabuild) {
                    held.shrink(1);
                }
            }
        }
    }
}
