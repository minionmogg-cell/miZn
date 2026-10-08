package com.personal.mizunoblocks;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

/** Supplies the cutout/translucent render layers that vanilla assigns by block type. */
@EventBusSubscriber(modid = MizunoBlocksAddon.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class MizunoBlocksClient {
    private MizunoBlocksClient() {}

    @SubscribeEvent
    static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (String id : MizunoBlocksAddon.B.keySet()) {
                if (id.equals("glass") || id.endsWith("_stained_glass") || id.equals("glass_pane") || id.endsWith("_stained_glass_pane")) {
                    ItemBlockRenderTypes.setRenderLayer(MizunoBlocksAddon.B.get(id).get(), RenderType.translucent());
                } else if (id.endsWith("_door") || id.endsWith("_trapdoor")) {
                    ItemBlockRenderTypes.setRenderLayer(MizunoBlocksAddon.B.get(id).get(), RenderType.cutout());
                }
            }
        });
    }
}
