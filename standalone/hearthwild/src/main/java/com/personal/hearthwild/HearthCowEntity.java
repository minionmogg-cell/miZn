package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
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
import software.bernie.geckolib.util.GeckoLibUtil;
public final class HearthCowEntity extends Cow implements GeoEntity {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this);
 public enum Kind { BOBA, LEMONADE, MATCHA, STRAWBERRY, TARO }
 private Kind kind=Kind.BOBA;
 public HearthCowEntity(EntityType<HearthCowEntity> t,Level l){super(t,l);}
 @Override public InteractionResult mobInteract(Player p,InteractionHand hand){if(p.getItemInHand(hand).is(Items.BUCKET)){if(!level().isClientSide){p.setItemInHand(hand,new net.minecraft.world.item.ItemStack(drink()));}return InteractionResult.sidedSuccess(level().isClientSide);}return super.mobInteract(p,hand);}
 private net.minecraft.world.item.Item drink(){return switch(kind){case BOBA->HearthwildItems.BOBA_TEA.get();case LEMONADE->HearthwildItems.LEMONADE.get();case MATCHA->HearthwildItems.MATCHA_DRINK.get();case STRAWBERRY->HearthwildItems.STRAWBERRY_MILK.get();case TARO->HearthwildItems.TARO_DRINK.get();};}
 public Kind kind(){return kind;}
 public void setKind(Kind value){kind=value;}
 @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Kind",kind.name());}
 @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{kind=Kind.valueOf(tag.getString("Kind"));}catch(IllegalArgumentException ignored){kind=Kind.BOBA;}}
 @Override public HearthCowEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){HearthCowEntity c=HearthwildEntities.COW.get().create(l);if(c!=null)c.setKind(kind);return c;}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
}
