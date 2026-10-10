package com.personal.cherryhearth.client;

import com.personal.cherryhearth.CherryHearth;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = CherryHearth.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CherryClientEvents {
    private CherryClientEvents() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(com.personal.cherryhearth.registry.CherryBlockEntities.CABINET.get(), context -> new CabinetRenderer());
    }
}
