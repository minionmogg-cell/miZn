package com.personal.hearthwild;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

public final class HearthwildEntities {
 public static final DeferredRegister<EntityType<?>> TYPES=DeferredRegister.create(Registries.ENTITY_TYPE,Hearthwild.MOD_ID);
 public static final DeferredHolder<EntityType<?>,EntityType<ShibaEntity>> SHIBA=TYPES.register("shiba_inu",()->EntityType.Builder.of(ShibaEntity::new,MobCategory.CREATURE).sized(0.7f,0.8f).build("shiba_inu"));
 public static final DeferredHolder<EntityType<?>,EntityType<HearthCowEntity>> COW=TYPES.register("hearth_cow",()->EntityType.Builder.of(HearthCowEntity::new,MobCategory.CREATURE).sized(0.9f,1.4f).build("hearth_cow"));
 public static final DeferredHolder<EntityType<?>,EntityType<FatCatEntity>> CAT=TYPES.register("fat_cat",()->EntityType.Builder.of(FatCatEntity::new,MobCategory.CREATURE).sized(0.7f,0.8f).build("fat_cat"));
 public static void register(IEventBus bus){TYPES.register(bus);}
 public static boolean validSpawn(EntityType<?> type,LevelAccessor level,SpawnPlacementTypes placement,BlockPos pos){if(level.getRawBrightness(pos,0)<7)return false;BlockState below=level.getBlockState(pos.below());return below.is(Blocks.GRASS_BLOCK)||below.is(Blocks.PINK_PETALS);}
}
