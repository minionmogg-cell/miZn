package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class ContentFrameBlockEntity extends BlockEntity {
    private ItemStack content = ItemStack.EMPTY;
    private ItemStack underlay = ItemStack.EMPTY;

    public ContentFrameBlockEntity(BlockPos pos, BlockState state) {
        super(ContentFrameRegistration.TYPE.get(), pos, state);
    }

    @Override public void onLoad() {
        super.onLoad();
        if (level != null && !level.isClientSide && (!content.isEmpty() || !underlay.isEmpty()) && ContentFrameIds.bed(
                getBlockState().getBlock().builtInRegistryHolder().key().location().getPath())) {
            // Upgrade old holder blocks without deleting the player's stored bed/items.
            ItemStack oldContent=content.copy(), oldUnderlay=underlay.copy();
            setContent(ItemStack.EMPTY); setUnderlay(ItemStack.EMPTY);
            net.minecraft.world.level.block.Block.popResource(level, worldPosition, oldContent);
            net.minecraft.world.level.block.Block.popResource(level, worldPosition, oldUnderlay);
        }
    }

    public ItemStack content() { return content; }
    public ItemStack underlay() { return underlay; }

    public void setUnderlay(ItemStack stack) {
        underlay = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        setChanged();
        if (level != null && !level.isClientSide())
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    public void setContent(ItemStack stack) {
        content = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        setChanged();
        if (level != null && !level.isClientSide())
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        if (!content.isEmpty()) tag.put("Content", content.save(provider));
        if (!underlay.isEmpty()) tag.put("Underlay", underlay.save(provider));
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        content = tag.contains("Content") ? ItemStack.parseOptional(provider, tag.getCompound("Content")) : ItemStack.EMPTY;
        underlay = tag.contains("Underlay") ? ItemStack.parseOptional(provider, tag.getCompound("Underlay")) : ItemStack.EMPTY;
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider provider) {
        return saveWithoutMetadata(provider);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
