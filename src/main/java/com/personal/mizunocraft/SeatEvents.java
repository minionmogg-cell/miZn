package com.personal.mizunocraft;

import java.util.Comparator;
import java.util.Arrays;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

final class SeatEvents {
    static void register(IEventBus bus) {
        SeatRegistration.register(bus);
        NeoForge.EVENT_BUS.addListener(SeatEvents::sit);
        NeoForge.EVENT_BUS.addListener(SeatEvents::breakBlock);
        NeoForge.EVENT_BUS.addListener(SeatEvents::logout);
    }
    private static void sit(PlayerInteractEvent.RightClickBlock event) {
        Player player = event.getEntity();
        // Empty main hand only; crouch and wrench keep their ordinary behavior.
        if (event.getHand() != InteractionHand.MAIN_HAND || !event.getItemStack().isEmpty()
                || player.isShiftKeyDown() || player.isSpectator() || player.isPassenger()) return;
        var level = event.getLevel(); var pos = event.getPos(); var state = level.getBlockState(pos);
        Vec3[] locations = SeatCatalog.points(state);
        if (locations.length == 0) return;
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        if (!(level instanceof ServerLevel server)) return;
        if (player.distanceToSqr(Vec3.atCenterOf(pos)) > 36 || !player.mayBuild() || !server.mayInteract(player, pos)) {
            event.setCancellationResult(InteractionResult.FAIL); return;
        }
        Vec3 origin = Vec3.atLowerCornerOf(pos);
        var ordered = Arrays.stream(locations).map(origin::add)
                .sorted(Comparator.comparingDouble(point -> point.distanceToSqr(event.getHitVec().getLocation()))).toList();
        for (Vec3 point : ordered) {
            var occupied = server.getEntitiesOfClass(SeatEntity.class, new AABB(pos).inflate(4), seat ->
                    seat.belongsTo(pos) && seat.position().distanceToSqr(point) < .01 && !seat.isRemoved());
            if (!occupied.isEmpty()) continue;
            SeatEntity seat = SeatRegistration.SEAT.get().create(server);
            if (seat == null) break;
            seat.bind(pos, state, player.position(), player.getUUID());
            seat.setPos(point.x, point.y + .025, point.z);
            seat.setYRot(state.getValue(ModelShapeBlock.YAW) * 45 + 180);
            if (!server.addFreshEntity(seat)) continue;
            if (player.startRiding(seat, true)) {
                player.setYRot(seat.getYRot());player.setYHeadRot(seat.getYRot());
                return;
            }
            seat.discard();
        }
        event.setCancellationResult(InteractionResult.FAIL);
    }
    private static void breakBlock(BlockEvent.BreakEvent event) {
        if (event.getLevel() instanceof ServerLevel level) {
            for (var seat : level.getEntitiesOfClass(SeatEntity.class, new AABB(event.getPos()).inflate(4),
                    entity -> entity.belongsTo(event.getPos()))) { seat.ejectPassengers(); seat.discard(); }
        }
    }
    private static void logout(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity().getVehicle() instanceof SeatEntity seat) { event.getEntity().stopRiding(); seat.discard(); }
    }
}
