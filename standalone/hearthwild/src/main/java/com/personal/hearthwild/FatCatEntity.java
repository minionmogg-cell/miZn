package com.personal.hearthwild;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.level.Level;
public final class FatCatEntity extends Cat {
 public FatCatEntity(EntityType<? extends FatCatEntity> t,Level l){super(t,l);}
 @Override public FatCatEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){return HearthwildEntities.CAT.get().create(l);}
}
