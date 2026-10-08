package com.personal.marcraft;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/** One occupied seat, tracked using vanilla spawn/position/passenger packets. */
public final class DaybedSeatEntity extends Entity {
    private BlockPos anchor = BlockPos.ZERO;
    private BlockState anchorState;
    private Vec3 dismount;
    private UUID owner;
    private int slot;
    BlockPos anchor(){return anchor;}
    int slot(){return slot;}

    public DaybedSeatEntity(EntityType<? extends DaybedSeatEntity> type, Level level) {
        super(type, level);
        noPhysics = true;
        setNoGravity(true);
        setInvisible(true);
    }
    void bind(BlockPos pos, BlockState state, Vec3 exit, UUID player, int index) {
        anchor = pos.immutable(); anchorState = state; dismount = exit; owner = player; slot = index;
    }
    boolean belongsTo(BlockPos pos) { return anchor.equals(pos); }
    boolean belongsTo(UUID player) { return player.equals(owner); }
    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) { }
    @Override protected void readAdditionalSaveData(CompoundTag tag) { }
    @Override protected void addAdditionalSaveData(CompoundTag tag) { }
    @Override public boolean shouldBeSaved() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean isPickable() { return false; }
    @Override protected boolean canAddPassenger(Entity passenger) { return getPassengers().isEmpty(); }
    @Override protected Vec3 getPassengerAttachmentPoint(Entity passenger, EntityDimensions dimensions, float scale) {
        return Vec3.ZERO;
    }
    @Override public void tick() {
        // No world scan. Only occupied seats exist; validation is once per second.
        super.tick();
        if (!level().isClientSide() && (!isVehicle() || (tickCount % 20 == 0
                && (anchorState == null || !level().hasChunkAt(anchor) || level().getBlockState(anchor) != anchorState)))) {
            ejectPassengers(); discard();
        }
    }
    @Override public Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        // Prefer the position from which the player sat, then nearby collision-safe ground.
        if (dismount != null && level().noCollision(passenger, passenger.getBoundingBox()
                .move(dismount.subtract(passenger.position())))) return dismount;
        for (int dy = 0; dy <= 1; dy++) for (int dx = -2; dx <= 2; dx++) for (int dz = -2; dz <= 2; dz++) {
            Vec3 safe = DismountHelper.findSafeDismountLocation(passenger.getType(), level(), anchor.offset(dx,dy,dz), true);
            if (safe != null) return safe;
        }
        return super.getDismountLocationForPassenger(passenger);
    }
}
