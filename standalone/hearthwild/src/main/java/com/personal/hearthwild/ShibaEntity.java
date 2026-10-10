package com.personal.hearthwild;

import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.TamableAnimal;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.level.Level;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.damagesource.DamageSource;

public final class ShibaEntity extends TamableAnimal {
 public ShibaEntity(EntityType<? extends ShibaEntity> type,Level level){super(type,level);}
 @Override protected void registerGoals(){goalSelector.addGoal(1,new SitWhenOrderedToGoal(this));goalSelector.addGoal(2,new MeleeAttackGoal(this,1.25,true));goalSelector.addGoal(3,new FollowOwnerGoal(this,1.2,5,2));goalSelector.addGoal(6,new WaterAvoidingRandomStrollGoal(this,1.0));}
 @Override protected void dropCustomDeathLoot(DamageSource source,int looting,boolean recentlyHit){super.dropCustomDeathLoot(source,looting,recentlyHit);}
 @Override public InteractionResult mobInteract(Player p,InteractionHand h){ItemStack s=p.getItemInHand(h);if(!isTame()&&s.is(Items.BONE)){if(!level().isClientSide){if(random.nextFloat()<.33f){tame(p);setOrderedToSit(false);}}return InteractionResult.sidedSuccess(level().isClientSide);}return super.mobInteract(p,h);}
 @Override public boolean isFood(ItemStack s){return s.is(Items.COOKED_CHICKEN)||s.is(Items.BEEF)||s.is(Items.COOKED_BEEF)||s.is(Items.MUTTON)||s.is(Items.COOKED_MUTTON)||s.is(Items.PORKCHOP)||s.is(Items.COOKED_PORKCHOP)||s.is(Items.RABBIT)||s.is(Items.COOKED_RABBIT)||s.is(Items.ROTTEN_FLESH);}
 @Override public ShibaEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){return HearthwildEntities.SHIBA.get().create(l);}
 @Override protected void defineSynchedData(net.minecraft.network.syncher.SynchedEntityData.Builder b){super.defineSynchedData(b);}
 @Override protected void playStepSound(net.minecraft.core.BlockPos p,net.minecraft.world.level.block.state.BlockState s){playSound(net.minecraft.sounds.SoundEvents.WOLF_STEP,0.15f,1f);}
}
