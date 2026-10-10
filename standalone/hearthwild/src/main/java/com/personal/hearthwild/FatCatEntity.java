package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;
public final class FatCatEntity extends Cat implements GeoEntity {
 private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this);
 public FatCatEntity(EntityType<FatCatEntity> t,Level l){super(t,l);}
 public enum Breed{ALL_BLACK,BLACK,BRITISH_SHORTHAIR,CALICO,JELLIE,PERSIAN,RAGDOLL,RED,SIAMESE,TABBY,WHITE}
 private Breed breed=Breed.BLACK;
 public Breed breed(){return breed;}
 public void setBreed(Breed b){breed=b;}
 @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Breed",breed.name());}
 @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{breed=Breed.valueOf(tag.getString("Breed"));}catch(IllegalArgumentException ignored){breed=Breed.BLACK;}}
 @Override public InteractionResult mobInteract(Player p,InteractionHand h){if(p.getItemInHand(h).is(Items.COD)||p.getItemInHand(h).is(Items.SALMON)){if(!level().isClientSide&&isTame()&&p.getUUID().equals(getOwnerUUID()))p.sendSystemMessage(net.minecraft.network.chat.Component.literal("Your cat enjoyed the treat!"));return InteractionResult.sidedSuccess(level().isClientSide);}return super.mobInteract(p,h);}
 @Override public FatCatEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){return HearthwildEntities.CAT.get().create(l);}
 @Override public void registerControllers(AnimatableManager.ControllerRegistrar c){}
 @Override public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;}
}
