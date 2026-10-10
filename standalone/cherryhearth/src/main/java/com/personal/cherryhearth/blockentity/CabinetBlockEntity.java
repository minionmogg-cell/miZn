package com.personal.cherryhearth.blockentity;

import com.personal.cherryhearth.registry.CherryBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import software.bernie.geckolib.animatable.GeoBlockEntity;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.util.GeckoLibUtil;

public final class CabinetBlockEntity extends BlockEntity implements GeoBlockEntity {
    private boolean open;
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    public CabinetBlockEntity(BlockPos pos, BlockState state) { super(CherryBlockEntities.CABINET.get(), pos, state); }
    public boolean isOpen() { return open; }
    public void toggleOpen() { open = !open; setChanged(); if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3); }
    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) { super.saveAdditional(tag, lookup); tag.putBoolean("Open", open); }
    @Override public void load(CompoundTag tag, HolderLookup.Provider lookup) { super.load(tag, lookup); open = tag.getBoolean("Open"); }
    @Override public CompoundTag getUpdateTag(HolderLookup.Provider lookup) { return saveWithoutMetadata(lookup); }
    @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    @Override public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "cabinet", 0, state -> {
            state.getController().setAnimation(RawAnimation.begin().thenLoop(open ? "animation.cherryhearth.cabinet.open" : "animation.cherryhearth.cabinet.close"));
            return software.bernie.geckolib.animation.PlayState.CONTINUE;
        }));
    }
    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
