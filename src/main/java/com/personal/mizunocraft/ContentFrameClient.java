package com.personal.mizunocraft;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import com.mojang.math.Axis;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = MizunoCraft.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ContentFrameClient {
    @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ContentFrameRegistration.TYPE.get(), Renderer::new);
    }

    private static final class Renderer implements BlockEntityRenderer<ContentFrameBlockEntity> {
        Renderer(BlockEntityRendererProvider.Context context) { }

        @Override public void render(ContentFrameBlockEntity frame, float partialTick, PoseStack pose,
                MultiBufferSource buffers, int light, int overlay) {
            ItemStack stack = frame.content();
            if (stack.isEmpty()) return;
            String id = frame.getBlockState().getBlock().builtInRegistryHolder().key().location().getPath();
            float scale = id.contains("glass_2_display") ? .28F
                    : id.contains("glass_3_display") ? .48F : .38F;
            float y = id.contains("glass_2_display") ? .27F
                    : id.contains("glass_3_display") ? .57F : .48F;
            pose.pushPose();
            pose.translate(.5, y, .5);
            pose.mulPose(Axis.YP.rotationDegrees(-frame.getBlockState().getValue(ModelShapeBlock.YAW) * 45));
            pose.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED,
                    light, overlay, pose, buffers, frame.getLevel(), 0);
            pose.popPose();
        }
    }
}
