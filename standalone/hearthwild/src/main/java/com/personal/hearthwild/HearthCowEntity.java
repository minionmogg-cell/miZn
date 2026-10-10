package com.personal.hearthwild;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.level.Level;
public final class HearthCowEntity extends Cow {
 public enum Kind { BOBA, LEMONADE, MATCHA, STRAWBERRY, TARO }
 private Kind kind=Kind.BOBA;
 public HearthCowEntity(EntityType<HearthCowEntity> t,Level l){super(t,l);}
 public Kind kind(){return kind;}
 public void setKind(Kind value){kind=value;}
 @Override public void addAdditionalSaveData(CompoundTag tag){super.addAdditionalSaveData(tag);tag.putString("Kind",kind.name());}
 @Override public void readAdditionalSaveData(CompoundTag tag){super.readAdditionalSaveData(tag);try{kind=Kind.valueOf(tag.getString("Kind"));}catch(IllegalArgumentException ignored){kind=Kind.BOBA;}}
 @Override public HearthCowEntity getBreedOffspring(net.minecraft.server.level.ServerLevel l,net.minecraft.world.entity.AgeableMob o){HearthCowEntity c=HearthwildEntities.COW.get().create(l);if(c!=null)c.setKind(kind);return c;}
}
