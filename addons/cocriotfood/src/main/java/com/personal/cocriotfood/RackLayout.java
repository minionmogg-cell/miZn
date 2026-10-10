package com.personal.cocriotfood;

import com.personal.mizunocraft.ModelShapeBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** Shared helpers for the item rack: shelf points and hit -> slot mapping. */
public final class RackLayout {
    private RackLayout() {
    }

    public static double[] shelves(BlockState state) {
        ResourceLocation id = BuiltInRegistries.BLOCK.getKey(state.getBlock());
        return CocriotFoodAddon.rackShelves(id.toString());
    }

    public static int capacity(BlockState state) {
        double[] points = shelves(state);
        return points == null ? 0 : points.length / 3;
    }

    /** Model-space (pixels, unrotated) point of a slot. */
    public static Vec3 point(BlockState state, int slot) {
        double[] points = shelves(state);
        return new Vec3(points[slot * 3], points[slot * 3 + 1], points[slot * 3 + 2]);
    }

    /** World hit -> unrotated model pixels, like the core yaw property convention. */
    public static Vec3 local(Vec3 world, BlockPos pos, BlockState state) {
        var p = world.subtract(Vec3.atLowerCornerOf(pos)).scale(16).subtract(8, 8, 8);
        double c = Math.cos(Math.toRadians(state.getValue(ModelShapeBlock.YAW) * 45));
        double s = Math.sin(Math.toRadians(state.getValue(ModelShapeBlock.YAW) * 45));
        return new Vec3(p.x * c + p.z * s, p.y, -p.x * s + p.z * c).add(8, 8, 8);
    }

    public static int slot(BlockState state, Vec3 localHit) {
        double[] points = shelves(state);
        int best = -1;
        double closest = Double.POSITIVE_INFINITY;
        for (int i = 0; i < points.length / 3; i++) {
            var point = new Vec3(points[i * 3], points[i * 3 + 1], points[i * 3 + 2]);
            double distance = point.distanceToSqr(localHit);
            if (distance < closest) {
                closest = distance;
                best = i;
            }
        }
        return best;
    }
}
