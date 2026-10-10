package com.personal.cocriotfood;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import java.util.Arrays;

/** Stores one arbitrary item per rack shelf. */
public final class PanRackBlockEntity extends BlockEntity {
    private final ItemStack[] items;

    public PanRackBlockEntity(BlockPos pos, BlockState state) {
        super(CocriotFoodAddon.RACK_TYPE.get(), pos, state);
        double[] shelves = CocriotFoodAddon.rackShelves(CocriotFoodAddon.MODID + ":panrack_empty");
        items = new ItemStack[shelves == null ? 0 : shelves.length / 3];
        Arrays.fill(items, ItemStack.EMPTY);
    }

    public int size() {
        return items.length;
    }

    public ItemStack item(int slot) {
        return valid(slot) ? items[slot].copy() : ItemStack.EMPTY;
    }

    private boolean valid(int slot) {
        return slot >= 0 && slot < items.length;
    }

    public boolean insert(int slot, ItemStack held, boolean creative) {
        if (!valid(slot) || held.isEmpty() || !items[slot].isEmpty()) return false;
        items[slot] = held.copyWithCount(1);
        if (!creative) held.shrink(1);
        changed();
        return true;
    }

    public ItemStack extract(int slot) {
        if (!valid(slot) || items[slot].isEmpty()) return ItemStack.EMPTY;
        var item = items[slot];
        items[slot] = ItemStack.EMPTY;
        changed();
        return item;
    }

    void dropAll() {
        if (level == null || level.isClientSide()) return;
        var drops = items.clone();
        Arrays.fill(items, ItemStack.EMPTY);
        changed();
        for (var item : drops) if (!item.isEmpty()) Block.popResource(level, worldPosition, item);
    }

    private void changed() {
        setChanged();
        if (level != null && !level.isClientSide()) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        ListTag list = new ListTag();
        for (var stack : items) list.add(stack.save(provider));
        tag.put("Items", list);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        ListTag list = tag.getList("Items").orElse(new ListTag());
        for (int i = 0; i < items.length && i < list.size(); i++) {
            items[i] = ItemStack.parseOptional(provider, list.getCompound(i));
        }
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
