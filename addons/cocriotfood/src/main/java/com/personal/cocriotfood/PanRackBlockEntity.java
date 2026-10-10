package com.personal.cocriotfood;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

/** Stores one arbitrary item placed on the rack shelf. */
public final class PanRackBlockEntity extends BlockEntity {
    private ItemStack content = ItemStack.EMPTY;

    public PanRackBlockEntity(BlockPos pos, BlockState state) {
        super(CocriotFoodAddon.RACK_TYPE.get(), pos, state);
    }

    public ItemStack content() {
        return this.content;
    }

    public void setContent(ItemStack stack) {
        this.content = stack.isEmpty() ? ItemStack.EMPTY : stack.copyWithCount(1);
        this.setChanged();
        if (this.level != null && !this.level.isClientSide()) {
            this.level.sendBlockUpdated(this.worldPosition, this.getBlockState(), this.getBlockState(), 3);
        }
    }

    @Override
    protected void saveAdditional(net.minecraft.nbt.CompoundTag tag,
                                  net.minecraft.core.HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        if (!this.content.isEmpty()) {
            tag.put("Content", this.content.save(provider));
        }
    }

    @Override
    protected void loadAdditional(net.minecraft.nbt.CompoundTag tag,
                                  net.minecraft.core.HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        this.content = tag.contains("Content")
            ? ItemStack.parseOptional(provider, tag.getCompound("Content"))
            : ItemStack.EMPTY;
    }

    @Override
    public net.minecraft.nbt.CompoundTag getUpdateTag(net.minecraft.core.HolderLookup.Provider provider) {
        return this.saveWithoutMetadata(provider);
    }

    @Override
    public net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket getUpdatePacket() {
        return net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket.create(this);
    }
}
