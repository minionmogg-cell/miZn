package com.personal.freshcit;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

@EventBusSubscriber(modid = FreshCitAddon.MODID)
public final class CropFrameEvents {
    @SubscribeEvent(priority = EventPriority.LOWEST) public static void interact(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != InteractionHand.MAIN_HAND) return;
        var level = event.getLevel();
        BlockPos pos = event.getPos();
        if (!(level.getBlockState(pos).getBlock() instanceof CropFrameBlock)) pos = pos.above();
        if (!(level.getBlockState(pos).getBlock() instanceof CropFrameBlock)
                || !(level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame)) return;
        Vec3 hit = event.getHitVec().getLocation();
        double x = hit.x - pos.getX(), z = hit.z - pos.getZ();
        if (x < .25 || x > .75 || z < .25 || z > .75 || event.getFace() == Direction.DOWN) return;
        var player = event.getEntity(); var held = event.getItemStack();
        boolean hoe = held.getItem() instanceof HoeItem;
        boolean seed = held.getItem() instanceof BlockItem item && item.getBlock() instanceof CropBlock;
        boolean meal = held.is(Items.BONE_MEAL);
        if (!hoe && !seed && !meal && !(held.isEmpty() && !frame.isEmpty())) return;
        event.setCanceled(true); event.setCancellationResult(InteractionResult.sidedSuccess(level.isClientSide()));
        if (!(level instanceof ServerLevel server) || player.isSpectator() || !player.mayBuild()
                || player.distanceToSqr(Vec3.atCenterOf(pos)) > 36 || !server.mayInteract(player, pos)
                || !server.mayInteract(player, pos.below())) return;
        if (hoe) {
            var soil = server.getBlockState(pos.below());
            if (soil.is(Blocks.DIRT) || soil.is(Blocks.GRASS_BLOCK) || soil.is(Blocks.DIRT_PATH)) {
                server.setBlock(pos.below(), Blocks.FARMLAND.defaultBlockState(), 3);
            } else if (soil.is(Blocks.COARSE_DIRT)) {
                server.setBlock(pos.below(), Blocks.DIRT.defaultBlockState(), 3);
            } else return;
            server.playSound(null, pos, SoundEvents.HOE_TILL, SoundSource.BLOCKS, 1, 1);
            if (!player.getAbilities().instabuild) held.hurtAndBreak(1, player, LivingEntity.getSlotForHand(event.getHand()));
        } else if (seed) {
            frame.plant(held, player.getAbilities().instabuild);
        } else if (meal && frame.canGrow()) {
            frame.fertilize(server.random);
            if (!player.getAbilities().instabuild) held.shrink(1);
            server.levelEvent(1505, pos, 0);
        } else if (held.isEmpty() && (frame.mature() || player.isShiftKeyDown())) {
            frame.dropCrop(server);
        }
    }
}
