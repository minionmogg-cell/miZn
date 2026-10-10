package com.personal.hearthwild;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
public final class HearthwildSpawnEggs {
 public static final DeferredHolder<net.minecraft.world.item.Item,net.minecraft.world.item.Item> SHIBA=HearthwildItems.ITEMS.register("shiba_inu_spawn_egg",()->new SpawnEggItem(HearthwildEntities.SHIBA.get(),0xc86f45,0xf1d2ae,new net.minecraft.world.item.Item.Properties()));
 public static final DeferredHolder<net.minecraft.world.item.Item,net.minecraft.world.item.Item> COW=HearthwildItems.ITEMS.register("hearth_cow_spawn_egg",()->new SpawnEggItem(HearthwildEntities.COW.get(),0x9b6b53,0xf3c6a5,new net.minecraft.world.item.Item.Properties()));
 public static final DeferredHolder<net.minecraft.world.item.Item,net.minecraft.world.item.Item> CAT=HearthwildItems.ITEMS.register("fat_cat_spawn_egg",()->new SpawnEggItem(HearthwildEntities.CAT.get(),0x777777,0xeeeeee,new net.minecraft.world.item.Item.Properties()));
 private HearthwildSpawnEggs(){}
 public static void register(IEventBus bus){}
}
