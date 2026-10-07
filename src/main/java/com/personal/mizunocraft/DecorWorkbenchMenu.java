package com.personal.mizunocraft;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Output contains real, already-paid items. Vanilla slot transactions handle pickup and shift-click. */
public final class DecorWorkbenchMenu extends AbstractContainerMenu {
    private final SimpleContainer input = new SimpleContainer(1);
    private final SimpleContainer output = new SimpleContainer(1);
    private final BlockPos pos;
    private final Level level;
    private long lastCraftTick = Long.MIN_VALUE;
    public DecorWorkbenchMenu(int id, Inventory inventory, BlockPos pos) {
        super(DecorWorkbenchRegistration.MENU.get(), id);
        this.pos = pos.immutable(); this.level = inventory.player.level();
        addSlot(new Slot(input, 0, 18, 94) { @Override public boolean mayPlace(ItemStack stack) { return DecorWorkbenchCatalog.accepts(stack); } });
        addSlot(new Slot(output, 0, 18, 122) { @Override public boolean mayPlace(ItemStack stack) { return false; } });
        for (int row=0; row<3; row++) for (int col=0; col<9; col++) addSlot(new Slot(inventory, col+row*9+9, 54+col*18, 148+row*18));
        for (int col=0; col<9; col++) addSlot(new Slot(inventory, col, 54+col*18, 206));
    }
    public ItemStack input() { return input.getItem(0); }
    @Override public boolean stillValid(Player player) {
        return player.isAlive() && !player.isSpectator() && level.hasChunkAt(pos)
                && level.getBlockState(pos).is(MizunoCraft.DECOR_WORKBENCH.get())
                && player.distanceToSqr(pos.getX()+.5, pos.getY()+.5, pos.getZ()+.5) <= 36;
    }
    public void craft(ServerPlayer player, ResourceLocation selected) {
        if (level.isClientSide || player.containerMenu != this || !stillValid(player) || !player.mayBuild()
                || !level.mayInteract(player, pos) || lastCraftTick == level.getGameTime()) return;
        lastCraftTick = level.getGameTime(); // bound invalid requests as well as successful requests
        var recipe = DecorWorkbenchCatalog.recipe(level, selected);
        if (recipe == null || !recipe.accepts(input())) return;
        var entry = DecorWorkbenchCatalog.get(selected);
        ItemStack result = entry.stack();
        transact(input, output, result, recipe.cost());
        broadcastChanges();
    }
    /** Preflight both slots before any mutation. No inventory scan and no partial insertion. */
    static boolean transact(SimpleContainer input, SimpleContainer output, ItemStack result, int cost) {
        ItemStack raw = input.getItem(0), existing = output.getItem(0);
        if (cost <= 0 || raw.getCount() < cost || result.isEmpty() || result.getCount() != 1) return false;
        if (!existing.isEmpty() && (!ItemStack.isSameItemSameComponents(existing, result)
                || existing.getCount() >= existing.getMaxStackSize())) return false;
        input.removeItem(0, cost);
        if (existing.isEmpty()) output.setItem(0, result.copy());
        else { existing.grow(1); output.setChanged(); }
        return true;
    }
    @Override public ItemStack quickMoveStack(Player player, int index) {
        if (!stillValid(player) || index < 0 || index >= slots.size()) return ItemStack.EMPTY;
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem(), original = stack.copy();
        if (index < 2) { if (!moveItemStackTo(stack, 2, slots.size(), true)) return ItemStack.EMPTY; }
        else if (DecorWorkbenchCatalog.accepts(stack)) { if (!moveItemStackTo(stack, 0, 1, false)) return ItemStack.EMPTY; }
        else if (index < 29) { if (!moveItemStackTo(stack, 29, 38, false)) return ItemStack.EMPTY; }
        else if (!moveItemStackTo(stack, 2, 29, false)) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY); else slot.setChanged();
        slot.onTake(player, stack); return original;
    }
    @Override public void removed(Player player) {
        super.removed(player);
        if (!level.isClientSide) { clearContainer(player, input); clearContainer(player, output); }
    }
}
