package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
public final class HearthCowEntity extends Animal {
 public enum Kind { BOBA, LEMONADE, MATCHA, STRAWBERRY, TARO }
 private Kind kind=Kind.BOBA;
 public HearthCowEntity(EntityType<? extends HearthCowEntity> t,Level l){super(t,l);}
 public Kind kind(){return kind;}
 public void setKind(Kind value){kind=value;}
 @Override protected void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Kind",kind.name());}
 @Override protected void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{kind=Kind.valueOf(tag.getString("Kind"));}catch(IllegalArgumentException ignored){kind=Kind.BOBA;}}
 @Override public HearthCowEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){HearthCowEntity c=HearthwildEntities.COW.get().create(l);if(c!=null)c.setKind(kind);return c;}
}
