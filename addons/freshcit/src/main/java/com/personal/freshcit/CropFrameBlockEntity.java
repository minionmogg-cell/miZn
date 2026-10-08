package com.personal.freshcit;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.BeetrootBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class CropFrameBlockEntity extends BlockEntity {
    private CropBlock crop;
    private int age;
    CropFrameBlockEntity(BlockPos pos, BlockState state) {
        super(CropFrameRegistration.TYPE.get(), pos, state);
    }
    public BlockState cropState() { return crop == null ? Blocks.AIR.defaultBlockState() : crop.getStateForAge(age); }
    public boolean isEmpty() { return crop == null; }
    public boolean mature() { return crop != null && age >= crop.getMaxAge(); }
    public boolean canGrow() { return crop != null && !mature() && hasSoil(); }
    public boolean hasSoil() { return level != null && level.getBlockState(worldPosition.below()).is(Blocks.FARMLAND); }
    public boolean plant(ItemStack seed, boolean creative) {
        if (!isEmpty() || !hasSoil() || seed.isEmpty() || !(seed.getItem() instanceof BlockItem item)
                || !(item.getBlock() instanceof CropBlock candidate)) return false;
        if (!candidate.defaultBlockState().canSurvive(level, worldPosition)) return false;
        crop = candidate; age = 0;
        if (!creative) seed.shrink(1);
        changed(); return true;
    }
    public void fertilize(RandomSource random) {
        if (!canGrow()) return;
        int gain = 2 + random.nextInt(4);
        if (crop instanceof BeetrootBlock) gain /= 3;
        age = Math.min(crop.getMaxAge(), age + gain); changed();
    }
    public void randomGrow(ServerLevel server, RandomSource random) {
        if (crop == null) return;
        if (!hasSoil()) { dropCrop(server); return; }
        if (!canGrow() || server.getRawBrightness(worldPosition, 0) < 9) return;
        float speed = 1;
        for (int x = -1; x <= 1; x++) for (int z = -1; z <= 1; z++) {
            var soil = server.getBlockState(worldPosition.below().offset(x, 0, z));
            float fertility = soil.is(Blocks.FARMLAND) ? soil.getValue(FarmBlock.MOISTURE) > 0 ? 3 : 1 : 0;
            speed += (x == 0 && z == 0) ? fertility : fertility / 4;
        }
        boolean eastWest = sameCrop(server, worldPosition.east()) || sameCrop(server, worldPosition.west());
        boolean northSouth = sameCrop(server, worldPosition.north()) || sameCrop(server, worldPosition.south());
        boolean diagonal = sameCrop(server, worldPosition.north().east()) || sameCrop(server, worldPosition.north().west())
                || sameCrop(server, worldPosition.south().east()) || sameCrop(server, worldPosition.south().west());
        if (eastWest && northSouth || diagonal) speed /= 2;
        if (random.nextInt((int) (25 / speed) + 1) == 0 && (!(crop instanceof BeetrootBlock) || random.nextInt(3) == 0)) {
            age++; changed();
        }
    }
    private boolean sameCrop(ServerLevel level, BlockPos pos) {
        if (level.getBlockState(pos).getBlock() == crop) return true;
        return level.getBlockEntity(pos) instanceof CropFrameBlockEntity frame && frame.crop == crop;
    }
    public void dropCrop(ServerLevel server) {
        if (crop == null) return;
        BlockState planted = cropState(); crop = null; age = 0; changed();
        Block.dropResources(planted, server, worldPosition);
    }
    private void changed() {
        setChanged();
        if (level != null && !level.isClientSide()) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
    }
    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.saveAdditional(tag, provider);
        if (crop != null) { tag.putString("Crop", BuiltInRegistries.BLOCK.getKey(crop).toString()); tag.putInt("Age", age); }
    }
    @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider provider) {
        super.loadAdditional(tag, provider);
        crop = null; age = 0;
        ResourceLocation id = ResourceLocation.tryParse(tag.getString("Crop"));
        if (id != null && BuiltInRegistries.BLOCK.get(id) instanceof CropBlock saved) {
            crop = saved; age = Math.max(0, Math.min(saved.getMaxAge(), tag.getInt("Age")));
        }
    }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider provider) { return saveWithoutMetadata(provider); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
}
