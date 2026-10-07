package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.phys.AABB;
import net.minecraft.server.level.ServerLevel;

/** Adds a collision-free visual frame to an existing vanilla bed. */
public final class BedFrameItem extends BlockItem {
    private static final String FRAME_TAG = "mizunocraft_bed_frame";
    private final Block frameBlock;

    public BedFrameItem(Block frameBlock, Properties properties) {
        super(frameBlock, properties);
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
        var player = context.getPlayer();
        if (!player.mayBuild() || !level.mayInteract(player, clicked)
                || player.distanceToSqr(clicked.getX()+.5, clicked.getY()+.5, clicked.getZ()+.5)>36) return InteractionResult.FAIL;
        BlockState state = level.getBlockState(clicked);
        if (!(state.getBlock() instanceof BedBlock)) {
            // A frame left behind after a bed is broken can still be removed.
            for (Display.BlockDisplay display : level.getEntitiesOfClass(Display.BlockDisplay.class,
                    new AABB(clicked).inflate(1.5), e -> e.getTags().contains(FRAME_TAG))) {
                BedFrameEvents.remove(level, display);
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
            BedFrameEvents.remove(level, display);
            return InteractionResult.SUCCESS;
        }
        Display.BlockDisplay display = EntityType.BLOCK_DISPLAY.create(level);
        if (display == null) return InteractionResult.FAIL;
        CompoundTag tag = new CompoundTag();
        display.saveWithoutId(tag);
        tag.put("block_state", NbtUtils.writeBlockState(frameBlock.defaultBlockState()));
        tag.put("transformation", transformation(facing));
        display.load(tag);
        display.setPos(foot.getX(), foot.getY(), foot.getZ());
        display.addTag(FRAME_TAG);
        display.addTag(bedTag);
        display.getPersistentData().putLong("mizunocraft_frame_foot", foot.asLong());
        display.getPersistentData().putString("mizunocraft_frame_item", BuiltInRegistries.ITEM.getKey(this).toString());
        display.getPersistentData().putBoolean("mizunocraft_frame_paid", !player.getAbilities().instabuild);
        if (!level.addFreshEntity(display)) return InteractionResult.FAIL;
        if (!player.getAbilities().instabuild) context.getItemInHand().shrink(1);
        return InteractionResult.SUCCESS;
    }

    private static CompoundTag transformation(Direction facing) {
        float yaw;
        float x, z;
        switch (facing) {
            case EAST -> { yaw = -90; x = 1.5f; z = 0; }
            case SOUTH -> { yaw = 180; x = 1; z = 1.5f; }
            case WEST -> { yaw = 90; x = -0.5f; z = 1; }
            default -> { yaw = 0; x = 0; z = -0.5f; }
        }
        float halfAngle = (float) Math.toRadians(yaw / 2);
        CompoundTag tag = new CompoundTag();
        tag.put("translation", floats(x, 0, z));
        tag.put("left_rotation", floats(0, (float) Math.sin(halfAngle), 0, (float) Math.cos(halfAngle)));
        tag.put("scale", floats(1, 1, 1));
        tag.put("right_rotation", floats(0, 0, 0, 1));
        return tag;
    }

    private static ListTag floats(float... values) {
        ListTag list = new ListTag();
        for (float value : values) list.add(FloatTag.valueOf(value));
        return list;
    }
}
