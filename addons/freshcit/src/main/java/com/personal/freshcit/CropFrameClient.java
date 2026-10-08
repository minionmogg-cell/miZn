package com.personal.freshcit;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FreshCitAddon.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CropFrameClient {
    @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(CropFrameRegistration.TYPE.get(), Renderer::new);
    }
    private static final class Renderer implements BlockEntityRenderer<CropFrameBlockEntity> {
        Renderer(BlockEntityRendererProvider.Context context) { }
        @Override public void render(CropFrameBlockEntity frame, float partial, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
            if (frame.isEmpty()) return;
            pose.pushPose(); pose.translate(0, -1.0 / 16, 0);
            Minecraft.getInstance().getBlockRenderer().renderSingleBlock(frame.cropState(), pose, buffers, light, overlay);
            pose.popPose();
        }
    }
}
