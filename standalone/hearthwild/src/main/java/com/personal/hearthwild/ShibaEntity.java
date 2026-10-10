package com.personal.hearthwild;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
public final class ShibaEntity extends Wolf implements GeoEntity { private final AnimatableInstanceCache cache=GeckoLibUtil.createInstanceCache(this); public ShibaEntity(EntityType<ShibaEntity> t,Level l){super(t,l);} public void registerControllers(AnimatableManager.ControllerRegistrar c){c.add(new AnimationController<>(this,"shiba",5,s->s.setAndContinue(RawAnimation.begin().thenLoop(isMoving()?"animation.sf_cba.shiba.walk":"animation.sf_cba.shiba.idle")));} public AnimatableInstanceCache getAnimatableInstanceCache(){return cache;} }
