package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.FloatTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Rotates a decorative block while its saved blockstate remains in place. */
public final class RotationKeyItem extends Item {
    private static final String MODE_TAG = "mizunocraft_diagonal_key_mode";
    private static final String DISPLAY_TAG = "mizunocraft_rotation_";

    public RotationKeyItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (!level.isClientSide()) {
            boolean diagonal = !player.getPersistentData().getBoolean(MODE_TAG);
            player.getPersistentData().putBoolean(MODE_TAG, diagonal);
            player.displayClientMessage(Component.translatable(diagonal
                    ? "message.mizunocraft.key_diagonal" : "message.mizunocraft.key_normal"), true);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        BlockState state = context.getLevel().getBlockState(context.getClickedPos());
        if (!(state.getBlock() instanceof ModelShapeBlock)) return InteractionResult.PASS;
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        if (!(context.getLevel() instanceof ServerLevel level)) return InteractionResult.SUCCESS;

        int orientation = state.getValue(ModelShapeBlock.ORIENTATION);
        boolean diagonal = state.getValue(ModelShapeBlock.DIAGONAL);
        if (player.isShiftKeyDown()) {
            orientation = DecorRotation.turn(orientation, 'x');
        } else if (context.getClickedFace().getAxis().isVertical()) {
            orientation = DecorRotation.turn(orientation, 'z');
        } else if (player.getPersistentData().getBoolean(MODE_TAG)) {
            if (diagonal) {
                orientation = DecorRotation.turn(orientation, 'y');
                diagonal = false;
            } else {
                diagonal = true;
            }
        } else {
            orientation = DecorRotation.turn(orientation, 'y');
        }
        BlockPos pos = context.getClickedPos();
        BlockState rotated = state.setValue(ModelShapeBlock.ORIENTATION, orientation)
                .setValue(ModelShapeBlock.DIAGONAL, diagonal);
        level.setBlock(pos, rotated, 3);
        updateDisplay(level, pos, rotated);
        return InteractionResult.SUCCESS;
    }

    private static String displayTag(BlockPos pos) {
        return DISPLAY_TAG + pos.asLong();
    }

    public static void removeDisplay(ServerLevel level, BlockPos pos) {
        for (Display.BlockDisplay display : level.getEntitiesOfClass(Display.BlockDisplay.class,
                new AABB(pos).inflate(0.5), entity -> entity.getTags().contains(displayTag(pos)))) {
            display.discard();
        }
    }

    private static void updateDisplay(ServerLevel level, BlockPos pos, BlockState state) {
        removeDisplay(level, pos);
        int orientation = state.getValue(ModelShapeBlock.ORIENTATION);
        boolean diagonal = state.getValue(ModelShapeBlock.DIAGONAL);
        if (orientation == 0 && !diagonal) return;

        Display.BlockDisplay display = EntityType.BLOCK_DISPLAY.create(level);
        if (display == null) throw new IllegalStateException("Cannot create rotated block display");
        CompoundTag tag = new CompoundTag();
        display.saveWithoutId(tag);
        tag.put("block_state", NbtUtils.writeBlockState(state.getBlock().defaultBlockState()
                .setValue(ModelShapeBlock.FACING, state.getValue(ModelShapeBlock.FACING))));
        tag.put("transformation", transformation(DecorRotation.quaternion(orientation, diagonal)));
        display.load(tag);
        display.setPos(pos.getX(), pos.getY(), pos.getZ());
        display.addTag(displayTag(pos));
        level.addFreshEntity(display);
    }

    private static CompoundTag transformation(Quaternionf rotation) {
        Vector3f center = new Vector3f(0.5f, 0.5f, 0.5f);
        Vector3f translation = new Vector3f(center).sub(rotation.transform(new Vector3f(center)));
        CompoundTag tag = new CompoundTag();
        tag.put("translation", floats(translation.x, translation.y, translation.z));
        tag.put("left_rotation", floats(rotation.x, rotation.y, rotation.z, rotation.w));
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
