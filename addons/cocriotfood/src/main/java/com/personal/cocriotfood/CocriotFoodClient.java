package com.personal.cocriotfood;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import java.util.Map;
import java.util.WeakHashMap;

/** Renders one item per shelf, lying flat, fitted to the board like a showcase. */
@EventBusSubscriber(modid = CocriotFoodAddon.MODID, value = Dist.CLIENT)
public final class CocriotFoodClient {
    private CocriotFoodClient() {
    }

    @SubscribeEvent
    public static void register(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(CocriotFoodAddon.RACK_TYPE.get(), Renderer::new);
    }

    static final class Renderer implements BlockEntityRenderer<PanRackBlockEntity> {
        private static final Map<BakedModel, Bounds> BOUNDS = new WeakHashMap<>();

        Renderer(BlockEntityRendererProvider.Context context) {
        }

        @Override
        public boolean shouldRenderOffScreen(PanRackBlockEntity rack) {
            return true;
        }

        @Override
        public void render(PanRackBlockEntity rack, float partial, PoseStack pose,
                           MultiBufferSource buffers, int light, int overlay) {
            var state = rack.getBlockState();
            boolean upper = state.getValue(PanRackBlock.HALF)
                == net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER;
            double[] shelves = upper ? new double[]{8, 1.5, 8, 8, 8, 8} : new double[]{8, 6, 8, 8, 11.5, 8};
            var mc = Minecraft.getInstance();
            pose.pushPose();
            pose.translate(.5, .5, .5);
            pose.mulPose(Axis.YP.rotationDegrees(-state.getValue(com.personal.mizunocraft.ModelShapeBlock.YAW) * 45));
            pose.translate(-.5, -.5, -.5);
            for (int slot = 0; slot < rack.size(); slot++) {
                var stack = rack.item(slot);
                if (stack.isEmpty()) continue;
                double px = shelves[slot * 3] / 16.0, py = shelves[slot * 3 + 1] / 16.0, pz = shelves[slot * 3 + 2] / 16.0;
                var model = mc.getItemRenderer().getModel(stack, rack.getLevel(), null, 0);
                boolean flat = !model.isGui3d();
                var bounds = BOUNDS.computeIfAbsent(model, Renderer::measure);
                // board footprint 13x13px -> usable width/depth with a margin
                double width = 13 / 16.0 * .75, depth = 13 / 16.0 * .75;
                double sx = bounds.max().x - bounds.min().x;
                double sy = bounds.max().y - bounds.min().y;
                double sz = bounds.max().z - bounds.min().z;
                float scale = (float) Math.min(width / Math.max(sx, .01),
                    Math.min(depth / Math.max(flat ? sy : sz, .01), .45 / Math.max(flat ? sz : sy, .01)));
                double bottom = flat ? bounds.min().z : bounds.min().y;
                var centre = bounds.min().add(bounds.max()).scale(.5);
                pose.pushPose();
                pose.translate(px, py, pz);
                pose.translate(0, .012 - bottom * scale, 0);
                if (flat) pose.mulPose(Axis.XP.rotationDegrees(-90));
                pose.scale(scale, scale, scale);
                pose.translate(-centre.x, -(flat ? centre.y : 0), -(flat ? 0 : centre.z));
                mc.getItemRenderer().renderStatic(stack, ItemDisplayContext.NONE, light, overlay,
                    pose, buffers, rack.getLevel(), slot);
                pose.popPose();
            }
            pose.popPose();
        }

        private record Bounds(Vec3 min, Vec3 max) {
        }

        private static Bounds measure(BakedModel model) {
            double[] min = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY};
            double[] max = {Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
            for (int face = 0; face < 7; face++) {
                for (var quad : model.getQuads(null, face == 6 ? null : Direction.values()[face], RandomSource.create(0))) {
                    int[] data = quad.getVertices();
                    int stride = data.length / 4;
                    for (int vertex = 0; vertex < 4; vertex++) {
                        for (int axis = 0; axis < 3; axis++) {
                            float coordinate = Float.intBitsToFloat(data[vertex * stride + axis]) - .5f;
                            min[axis] = Math.min(min[axis], coordinate);
                            max[axis] = Math.max(max[axis], coordinate);
                        }
                    }
                }
            }
            if (!Double.isFinite(min[0])) return new Bounds(new Vec3(-.5, -.5, -.5), new Vec3(.5, .5, .5));
            return new Bounds(new Vec3(min[0], min[1], min[2]), new Vec3(max[0], max[1], max[2]));
        }
    }
}
