package com.personal.hearthwild;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

public final class HearthwildItems {
 public static final DeferredRegister<Item> ITEMS=DeferredRegister.create(Registries.ITEM,Hearthwild.MOD_ID);
 private static Item.Properties food(int nutrition,float saturation){return new Item.Properties().food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build());}
 public static final DeferredHolder<Item,Item> CHOCOLATE_CAKE=ITEMS.register("chocolate_cake",()->new Item(food(6,.6f)));
 public static final DeferredHolder<Item,Item> STRAWBERRY_CAKE=ITEMS.register("strawberry_cake",()->new Item(food(6,.6f)));
 public static final DeferredHolder<Item,Item> VANILLA_CAKE=ITEMS.register("vanilla_cake",()->new Item(food(6,.6f)));
 public static final DeferredHolder<Item,Item> DONUT=ITEMS.register("donut",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> CHOCOLATE_DONUT=ITEMS.register("chocolate_donut",()->new Item(food(5,.6f)));
 public static final DeferredHolder<Item,Item> STRAWBERRY_DONUT=ITEMS.register("strawberry_donut",()->new Item(food(5,.6f)));
 public static final DeferredHolder<Item,Item> CHOCOLATE_ICE_CREAM=ITEMS.register("chocolate_ice_cream",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> STRAWBERRY_ICE_CREAM=ITEMS.register("strawberry_ice_cream",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> VANILLA_ICE_CREAM=ITEMS.register("vanilla_ice_cream",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> SUSHI=ITEMS.register("sushi",()->new Item(food(6,.7f)));
 public static final DeferredHolder<Item,Item> COTTON_CANDY=ITEMS.register("cotton_candy",()->new Item(food(3,.3f)));
 public static final DeferredHolder<Item,Item> COOKED_RICE=ITEMS.register("cooked_rice",()->new Item(food(5,.6f)));
 public static final DeferredHolder<Item,Item> MILK_TEA=ITEMS.register("milk_tea",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> COFFEE=ITEMS.register("coffee",()->new Item(food(2,.2f)));
 public static final DeferredHolder<Item,Item> BOBA_TEA=ITEMS.register("boba_tea",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> LEMONADE=ITEMS.register("lemonade",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> MATCHA_DRINK=ITEMS.register("matcha_drink",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> STRAWBERRY_MILK=ITEMS.register("strawberry_milk",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> TARO_DRINK=ITEMS.register("taro_drink",()->new Item(food(4,.5f)));
 public static final DeferredHolder<Item,Item> PEACH=ITEMS.register("peach",()->new Item(food(4,.5f)));
 public static void register(IEventBus bus){ITEMS.register(bus);}
}
