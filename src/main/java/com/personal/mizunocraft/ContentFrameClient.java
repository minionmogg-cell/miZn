package com.personal.mizunocraft;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.AABB;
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
            String id = frame.getBlockState().getBlock().builtInRegistryHolder().key().location().getPath();
            if (ContentFrameIds.tablecloth(id)) {
                renderCloth(frame, id, pose, buffers, light, overlay);
                return;
            }
            if (stack.isEmpty()) return;
            boolean bed = ContentFrameIds.bed(id);
            boolean vanillaBed = bed && stack.getItem() instanceof BlockItem block
                    && block.getBlock() instanceof BedBlock;
            float scale = vanillaBed ? 1.35F : bed ? .48F
                    : id.contains("glass_2_display") ? .28F
                    : id.contains("glass_3_display") ? .48F : .38F;
            float y = vanillaBed ? .20F : bed ? .43F
                    : id.contains("glass_2_display") ? .27F
                    : id.contains("glass_3_display") ? .57F : .48F;
            pose.pushPose();
            pose.translate(.5, y, .5);
            pose.mulPose(Axis.YP.rotationDegrees(-frame.getBlockState().getValue(ModelShapeBlock.YAW) * 45));
            pose.scale(scale, scale, scale);
            Minecraft.getInstance().getItemRenderer().renderStatic(stack, ItemDisplayContext.FIXED,
                    light, overlay, pose, buffers, frame.getLevel(), 0);
            pose.popPose();
        }

        private void renderCloth(ContentFrameBlockEntity frame, String id, PoseStack pose,
                MultiBufferSource buffers, int light, int overlay) {
            if (!(frame.underlay().getItem() instanceof BlockItem item) || frame.getLevel() == null) return;
            Block textile = wool(id);
            pose.pushPose();
            pose.translate(.5, 0, .5);
            pose.mulPose(Axis.YP.rotationDegrees(-frame.getBlockState().getValue(ModelShapeBlock.YAW) * 45));
            pose.translate(-.5, 0, -.5);
            int count = 0;
            for (AABB box : item.getBlock().defaultBlockState().getShape(frame.getLevel(), frame.getBlockPos()).toAabbs()) {
                if (++count > 16) break;
                pose.pushPose();
                pose.translate(box.minX, box.minY, box.minZ);
                pose.scale((float) box.getXsize(), (float) box.getYsize(), (float) box.getZsize());
                Minecraft.getInstance().getBlockRenderer().renderSingleBlock(textile.defaultBlockState(),
                        pose, buffers, light, overlay);
                pose.popPose();
            }
            pose.popPose();
        }

        private Block wool(String id) {
            String color = id.startsWith("hananacraft_")
                    ? id.substring("hananacraft_".length(), id.indexOf("_wool_"))
                    : id.substring(id.lastIndexOf('_') + 1);
            if (color.equals("lightblue")) color = "light_blue";
            if (color.equals("lgray")) color = "light_gray";
            ResourceLocation key = ResourceLocation.withDefaultNamespace(color + "_wool");
            return BuiltInRegistries.BLOCK.containsKey(key) ? BuiltInRegistries.BLOCK.get(key) : Blocks.WHITE_WOOL;
        }
    }
}
