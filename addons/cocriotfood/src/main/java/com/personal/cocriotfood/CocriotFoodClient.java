package com.personal.cocriotfood;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Renders the stored item sitting on the rack's lower shelf. */
@EventBusSubscriber(modid = CocriotFoodAddon.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class CocriotFoodClient {
    private CocriotFoodClient() {
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(CocriotFoodAddon.RACK_TYPE.get(), Renderer::new);
    }

    static final class Renderer implements BlockEntityRenderer<PanRackBlockEntity> {
        Renderer(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public void render(PanRackBlockEntity rack, float partialTick, PoseStack pose,
                           MultiBufferSource buffers, int light, int overlay) {
            var stack = rack.content();
            if (stack.isEmpty()) return;
            int yaw = 0;
            for (var entry : rack.getBlockState().getValues().entrySet()) {
                if (entry.getKey().getName().equals("yaw") && entry.getValue() instanceof Integer i) {
                    yaw = i;
                }
            }
            pose.pushPose();
            pose.translate(0.5, 0.42, 0.5);
            pose.mulPose(Axis.YP.rotationDegrees(-yaw * 45));
            pose.scale(0.34f, 0.34f, 0.34f);
            Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED,
                light, overlay, pose, buffers, rack.getLevel(), 0);
            pose.popPose();
        }
    }
}
