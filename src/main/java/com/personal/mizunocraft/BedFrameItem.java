package com.personal.mizunocraft;

import com.mojang.math.Transformation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.AABB;
import net.minecraft.server.level.ServerLevel;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Adds a collision-free visual frame to an existing vanilla bed. */
public final class BedFrameItem extends Item {
    private static final String FRAME_TAG = "mizunocraft_bed_frame";
    private final Block frameBlock;

    public BedFrameItem(Block frameBlock, Properties properties) {
        super(properties);
        this.frameBlock = frameBlock;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getPlayer() == null || !context.getPlayer().isShiftKeyDown()) {
            return InteractionResult.PASS;
        }
        if (!(context.getLevel() instanceof ServerLevel level)) {
            return InteractionResult.SUCCESS;
        }
        BlockPos clicked = context.getClickedPos();
        BlockState state = level.getBlockState(clicked);
        if (!(state.getBlock() instanceof BedBlock)) {
            // A frame left behind after a bed is broken can still be removed.
            for (Display.BlockDisplay display : level.getEntitiesOfClass(Display.BlockDisplay.class,
                    new AABB(clicked).inflate(1.5), e -> e.getTags().contains(FRAME_TAG))) {
                display.discard();
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        }
        Direction facing = state.getValue(BedBlock.FACING);
        BlockPos foot = state.getValue(BedBlock.PART) == BedPart.FOOT
                ? clicked : clicked.relative(facing.getOpposite());
        String bedTag = "mizunocraft_bed_" + foot.asLong();
        for (Display.BlockDisplay display : level.getEntitiesOfClass(Display.BlockDisplay.class,
                new AABB(foot).inflate(2.5), e -> e.getTags().contains(bedTag))) {
            display.discard();
            return InteractionResult.SUCCESS;
        }
        Display.BlockDisplay display = EntityType.BLOCK_DISPLAY.create(level);
        if (display == null) return InteractionResult.FAIL;
        display.setBlockState(frameBlock.defaultBlockState());
        display.setPos(foot.getX(), foot.getY(), foot.getZ());
        display.setTransformation(transformation(facing));
        display.addTag(FRAME_TAG);
        display.addTag(bedTag);
        level.addFreshEntity(display);
        return InteractionResult.SUCCESS;
    }

    private static Transformation transformation(Direction facing) {
        float yaw;
        Vector3f translation;
        switch (facing) {
            case EAST -> { yaw = -90; translation = new Vector3f(1.5f, 0, 0); }
            case SOUTH -> { yaw = 180; translation = new Vector3f(1, 0, 1.5f); }
            case WEST -> { yaw = 90; translation = new Vector3f(-0.5f, 0, 1); }
            default -> { yaw = 0; translation = new Vector3f(0, 0, -0.5f); }
        }
        return new Transformation(translation, new Quaternionf().rotationY((float) Math.toRadians(yaw)),
                new Vector3f(1, 1, 1), new Quaternionf());
    }
}
