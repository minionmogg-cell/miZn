package com.personal.hearthwild;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.animal.Cat;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class HearthwildEntities {
 public static final DeferredRegister<EntityType<?>> TYPES=DeferredRegister.create(Registries.ENTITY_TYPE,Hearthwild.MOD_ID);
 public static final DeferredHolder<EntityType<?>,EntityType<ShibaEntity>> SHIBA=TYPES.register("shiba_inu",()->EntityType.Builder.of(ShibaEntity::new,MobCategory.CREATURE).sized(0.7f,0.8f).build("shiba_inu"));
 public static final DeferredHolder<EntityType<?>,EntityType<HearthCowEntity>> COW=TYPES.register("hearth_cow",()->EntityType.Builder.of(HearthCowEntity::new,MobCategory.CREATURE).sized(0.9f,1.4f).build("hearth_cow"));
 public static final DeferredHolder<EntityType<?>,EntityType<FatCatEntity>> CAT=TYPES.register("fat_cat",()->EntityType.Builder.of(FatCatEntity::new,MobCategory.CREATURE).sized(0.7f,0.8f).build("fat_cat"));

 public static void register(IEventBus bus){
  TYPES.register(bus);
  bus.addListener(HearthwildEntities::attributes);
  bus.addListener(HearthwildEntities::commonSetup);
 }

 private static void attributes(EntityAttributeCreationEvent event){
  event.put(SHIBA.get(),Wolf.createAttributes().build());
  event.put(COW.get(),Cow.createAttributes().build());
  event.put(CAT.get(),Cat.createAttributes().build());
 }

 private static void commonSetup(FMLCommonSetupEvent event){
  event.enqueueWork(()->{
   SpawnPlacements.register(SHIBA.get(),SpawnPlacementTypes.ON_GROUND,Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,(type,level,placement,pos,random)->validSpawn(level,pos));
   SpawnPlacements.register(COW.get(),SpawnPlacementTypes.ON_GROUND,Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,(type,level,placement,pos,random)->validSpawn(level,pos));
   SpawnPlacements.register(CAT.get(),SpawnPlacementTypes.ON_GROUND,Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,(type,level,placement,pos,random)->validSpawn(level,pos));
  });
 }

 public static boolean validSpawn(LevelAccessor level,BlockPos pos){
  if(level.getRawBrightness(pos,0)<7)return false;
  BlockState below=level.getBlockState(pos.below());
  return below.is(Blocks.GRASS_BLOCK)||below.is(Blocks.PINK_PETALS);
 }
}
