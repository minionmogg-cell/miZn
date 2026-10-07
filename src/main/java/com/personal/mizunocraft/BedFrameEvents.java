package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Display;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

/** Old 1.0.9 visual attachment semantics, with survival accounting and orphan cleanup. */
@EventBusSubscriber(modid=MizunoCraft.MODID)
public final class BedFrameEvents {
    static void remove(ServerLevel level, Display.BlockDisplay display) {
        if (display.isRemoved()) return;
        var data=display.getPersistentData();
        boolean paid=data.getBoolean("mizunocraft_frame_paid");
        data.putBoolean("mizunocraft_frame_paid",false);
        display.discard(); // invalidate before any item entity is spawned
        var id=ResourceLocation.tryParse(data.getString("mizunocraft_frame_item"));
        if(paid && id!=null) Block.popResource(level,display.blockPosition(),new ItemStack(BuiltInRegistries.ITEM.get(id)));
    }
    @SubscribeEvent public static void tick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Display.BlockDisplay display) || display.tickCount%20!=0
                || !(display.level() instanceof ServerLevel level)
                || !display.getPersistentData().contains("mizunocraft_frame_foot")) return;
        var foot=BlockPos.of(display.getPersistentData().getLong("mizunocraft_frame_foot"));
        if (!level.hasChunkAt(foot)) return;
        var state=level.getBlockState(foot);
        if (!(state.getBlock() instanceof BedBlock) || state.getValue(BedBlock.PART)!=BedPart.FOOT) { remove(level,display); return; }
        var head=foot.relative(state.getValue(BedBlock.FACING));
        if (!level.hasChunkAt(head)) return;
        var other=level.getBlockState(head);
        if (other.getBlock()!=state.getBlock() || other.getValue(BedBlock.PART)!=BedPart.HEAD
                || other.getValue(BedBlock.FACING)!=state.getValue(BedBlock.FACING)) remove(level,display);
    }
}
