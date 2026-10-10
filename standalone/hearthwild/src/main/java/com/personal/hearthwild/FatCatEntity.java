package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;
public final class FatCatEntity extends Cat implements GeoEntity {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this); private long nextGiftTick;
 public FatCatEntity(EntityType<FatCatEntity> t,Level l){super(t,l);}
 public enum Breed{ALL_BLACK,BLACK,BRITISH_SHORTHAIR,CALICO,JELLIE,PERSIAN,RAGDOLL,RED,SIAMESE,TABBY,WHITE}
 private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> BREED=net.minecraft.network.syncher.SynchedEntityData.defineId(FatCatEntity.class,net.minecraft.network.syncher.EntityDataSerializers.INT);
 @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder b){super.defineSynchedData(b);b.define(BREED,1);}
 public Breed breed(){return Breed.values()[Math.floorMod(entityData.get(BREED),Breed.values().length)];} public void setBreed(Breed b){entityData.set(BREED,b.ordinal());}
 @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Breed",breed().name());}
 @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{setBreed(Breed.valueOf(tag.getString("Breed")));}catch(IllegalArgumentException ignored){setBreed(Breed.BLACK);}}
 @Override public InteractionResult mobInteract(Player p,InteractionHand h){if(p.getItemInHand(h).is(Items.COD)||p.getItemInHand(h).is(Items.SALMON)){if(!level().isClientSide&&isTame()&&p.getUUID().equals(getOwnerUUID())&&level().getGameTime()>=nextGiftTick){nextGiftTick=level().getGameTime()+24000;ItemStack gift=new ItemStack(switch(random.nextInt(3)){case 0->Items.STRING;case 1->Items.FEATHER;default->Items.RABBIT_FOOT;});if(!p.getInventory().add(gift))p.drop(gift,false);}return InteractionResult.sidedSuccess(level().isClientSide);}return super.mobInteract(p,h);}
 @Override public FatCatEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){return HearthwildEntities.CAT.get().create(l);}
 @Override public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.server.level.ServerLevelAccessor level,net.minecraft.world.DifficultyInstance difficulty,net.minecraft.world.entity.MobSpawnType reason,net.minecraft.world.entity.SpawnGroupData data,net.minecraft.nbt.CompoundTag tag){if(!isBaby())setBreed(Breed.values()[random.nextInt(Breed.values().length)]);return super.finalizeSpawn(level,difficulty,reason,data,tag);}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){c.add(new AnimationController<>(this,"cat",5,s->s.setAndContinue(RawAnimation.begin().thenLoop(getDeltaMovement().horizontalDistanceSqr()>0.0001?"animation.sf_cba.fat_cat.walk":"animation.sf_cba.fat_cat.idle"))));}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
}
