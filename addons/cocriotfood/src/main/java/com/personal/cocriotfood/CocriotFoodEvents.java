package com.personal.cocriotfood;

import com.personal.mizunocraft.RotationKeyItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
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
        double[] shelves = shelvesFor(state);
        if (shelves == null) return;
        if (event.getEntity().getMainHandItem().getItem() instanceof RotationKeyItem) return;
        if (!(level.getBlockEntity(event.getPos()) instanceof PanRackBlockEntity rack)) return;
        ItemStack held = event.getEntity().getItemInHand(event.getHand());
        if (held.isEmpty() && rackEmpty(rack)) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        if (!(level instanceof ServerLevel server)) return;
        Player player = event.getEntity();
        if (player.distanceToSqr(Vec3.atCenterOf(event.getPos())) > 36.0
            || !player.mayBuild() || !server.mayInteract(player, event.getPos())) return;
        Vec3 localHit = RackLayout.local(event.getHitVec().getLocation(), event.getPos(), state);
        int slot = slotFor(shelves, localHit);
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

    /** Shelf anchors of this half in unrotated model pixels. */
    private static double[] shelvesFor(net.minecraft.world.level.block.state.BlockState state) {
        String id = BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath();
        boolean upper = state.getValue(PanRackBlock.HALF) == DoubleBlockHalf.UPPER;
        if (upper) {
            // top halves: boards at 17.5 and 24 in the merged model -> 1.5 / 8 here
            return "panrack_empty".equals(id.replace("_top", "")) || id.startsWith("panrack_empty")
                ? new double[]{8, 1.5, 8, 8, 8, 8}
                : new double[]{8, 1.5, 8, 8, 8, 8};
        }
        return id.startsWith("panrack_empty") ? new double[]{8, 6, 8, 8, 11.5, 8} : new double[]{8, 6, 8, 8, 11.5, 8};
    }

    private static int slotFor(double[] shelves, Vec3 hit) {
        int best = -1;
        double closest = Double.POSITIVE_INFINITY;
        for (int i = 0; i < shelves.length / 3; i++) {
            var point = new Vec3(shelves[i * 3], shelves[i * 3 + 1], shelves[i * 3 + 2]);
            double distance = point.distanceToSqr(hit);
            if (distance < closest) {
                closest = distance;
                best = i;
            }
        }
        return best;
    }

    private static boolean rackEmpty(PanRackBlockEntity rack) {
        for (int i = 0; i < rack.size(); i++) {
            if (!rack.item(i).isEmpty()) return false;
        }
        return true;
    }
}
