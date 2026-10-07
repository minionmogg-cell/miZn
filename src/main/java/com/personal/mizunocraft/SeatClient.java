package com.personal.mizunocraft;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = MizunoCraft.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class SeatClient {
    @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(SeatRegistration.SEAT.get(), InvisibleSeatRenderer::new);
    }
    private static final class InvisibleSeatRenderer extends EntityRenderer<SeatEntity> {
        InvisibleSeatRenderer(EntityRendererProvider.Context context) { super(context); }
        @Override public void render(SeatEntity entity, float yaw, float partialTick, PoseStack poses,
                MultiBufferSource buffers, int light) { }
        @Override public ResourceLocation getTextureLocation(SeatEntity entity) {
            return ResourceLocation.withDefaultNamespace("textures/misc/white.png");
        }
    }
}
