package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevelAccessor;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;
public final class HearthCowEntity extends Cow implements GeoEntity {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this);
 public enum Kind { BOBA, LEMONADE, MATCHA, STRAWBERRY, TARO }
 private static final net.minecraft.network.syncher.EntityDataAccessor<Integer> KIND=net.minecraft.network.syncher.SynchedEntityData.defineId(HearthCowEntity.class,net.minecraft.network.syncher.EntityDataSerializers.INT);
 @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder b){super.defineSynchedData(b);b.define(KIND,0);}
 public HearthCowEntity(EntityType<HearthCowEntity> t,Level l){super(t,l);}
 @Override public InteractionResult mobInteract(Player p,InteractionHand hand){if(p.getItemInHand(hand).is(Items.BUCKET)){if(!level().isClientSide){p.setItemInHand(hand,new net.minecraft.world.item.ItemStack(drink()));}return InteractionResult.sidedSuccess(level().isClientSide);}return super.mobInteract(p,hand);}
 public String texture(){return switch(kind()){case BOBA->"boba_cow";case LEMONADE->"lemonade_cow";case MATCHA->"matcha_cow";case STRAWBERRY->"strawberry_cow";case TARO->"taro_cow";};}
 private net.minecraft.world.item.Item drink(){return switch(kind()){case BOBA->HearthwildItems.BOBA_TEA.get();case LEMONADE->HearthwildItems.LEMONADE.get();case MATCHA->HearthwildItems.MATCHA_DRINK.get();case STRAWBERRY->HearthwildItems.STRAWBERRY_MILK.get();case TARO->HearthwildItems.TARO_DRINK.get();};}
 public Kind kind(){return Kind.values()[Math.floorMod(entityData.get(KIND),Kind.values().length)];}
 public void setKind(Kind value){entityData.set(KIND,value.ordinal());}
  @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Kind",kind().name());}
  @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{setKind(Kind.valueOf(tag.getString("Kind")));}catch(IllegalArgumentException ignored){setKind(Kind.BOBA);}}
  @Override public HearthCowEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){HearthCowEntity c=HearthwildEntities.COW.get().create(l);if(c!=null)c.setKind(kind());return c;}
  @Override public net.minecraft.world.entity.SpawnGroupData finalizeSpawn(net.minecraft.server.level.ServerLevelAccessor level,net.minecraft.world.DifficultyInstance difficulty,net.minecraft.world.entity.MobSpawnType reason,net.minecraft.world.entity.SpawnGroupData data,net.minecraft.nbt.CompoundTag tag){if(!isBaby())setKind(Kind.values()[random.nextInt(Kind.values().length)]);return super.finalizeSpawn(level,difficulty,reason,data,tag);}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){c.add(new AnimationController<>(this,"cow",5,s->s.setAndContinue(RawAnimation.begin().thenLoop(getDeltaMovement().horizontalDistanceSqr()>0.0001?"animation.sf_cba."+texture()+".walk":"animation.sf_cba."+texture()+".idle"))));}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
}
