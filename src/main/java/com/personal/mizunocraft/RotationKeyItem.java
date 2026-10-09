package com.personal.mizunocraft;

import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/** Cycles saved yaw, or the three face positions on tabletop props. */
public final class RotationKeyItem extends Item {
    private static final String MODE_TAG = "mizunocraft_diagonal_key_mode";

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
        if (!(state.getBlock() instanceof ModelShapeBlock) && !(state.getBlock() instanceof RotatableBlock)) return InteractionResult.PASS;
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;
        if (!(context.getLevel() instanceof ServerLevel level)) return InteractionResult.SUCCESS;

        BlockState rotated;
        if (state.getBlock() instanceof RotatableBlock rotatable) {
            rotated = rotatable.rotateForKey(state, player.getPersistentData().getBoolean(MODE_TAG));
        } else if (state.getBlock() instanceof AttachmentGeometryBlock) {
            if (player.isShiftKeyDown()) {
                var current = state.getValue(AttachmentModelShapeBlock.ATTACHMENT);
                var values = AttachmentModelShapeBlock.Attachment.values();
                rotated = state.setValue(AttachmentModelShapeBlock.ATTACHMENT, values[(current.ordinal() + 1) % 3]);
            } else {
                rotated = state.setValue(ModelShapeBlock.YAW, (state.getValue(ModelShapeBlock.YAW) + 1) & 7);
            }
        } else if (state.getBlock() instanceof VineDrawerBlock && player.isShiftKeyDown()) {
            AttachmentModelShapeBlock.Attachment[] values = AttachmentModelShapeBlock.Attachment.values();
            AttachmentModelShapeBlock.Attachment current = state.getValue(AttachmentModelShapeBlock.ATTACHMENT);
            rotated = state.setValue(AttachmentModelShapeBlock.ATTACHMENT, values[(current.ordinal() + 1) % values.length]);
        } else if (state.getBlock() instanceof VineDrawerBlock) {
            int step = player.getPersistentData().getBoolean(MODE_TAG) ? 1 : 2;
            rotated = state.setValue(ModelShapeBlock.YAW, (state.getValue(ModelShapeBlock.YAW) + step) & 7);
        } else if (state.hasProperty(AttachmentModelShapeBlock.ATTACHMENT)) {
            AttachmentModelShapeBlock.Attachment[] values = AttachmentModelShapeBlock.Attachment.values();
            AttachmentModelShapeBlock.Attachment current = state.getValue(AttachmentModelShapeBlock.ATTACHMENT);
            rotated = state.setValue(AttachmentModelShapeBlock.ATTACHMENT, values[(current.ordinal() + 1) % values.length]);
        } else if (state.hasProperty(SmallModelShapeBlock.FACE)
                && (player.isShiftKeyDown() || context.getClickedFace().getAxis().isVertical())) {
            SmallModelShapeBlock.Face[] values = SmallModelShapeBlock.Face.values();
            SmallModelShapeBlock.Face current = state.getValue(SmallModelShapeBlock.FACE);
            rotated = state.setValue(SmallModelShapeBlock.FACE, values[(current.ordinal() + 1) % values.length]);
        } else {
            int step = player.getPersistentData().getBoolean(MODE_TAG) ? 1 : 2;
            rotated = state.setValue(ModelShapeBlock.YAW, (state.getValue(ModelShapeBlock.YAW) + step) & 7);
        }
        level.setBlock(context.getClickedPos(), rotated, 3);
        return InteractionResult.SUCCESS;
    }
}
