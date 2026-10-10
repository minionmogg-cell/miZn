package com.personal.hearthwild;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
public final class HearthwildCreative {
 public static final DeferredRegister<CreativeModeTab> TABS=DeferredRegister.create(Registries.CREATIVE_MODE_TAB,Hearthwild.MOD_ID);
 public static final DeferredHolder<CreativeModeTab,CreativeModeTab> TAB=TABS.register("main",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.hearthwild.main")).icon(()->new ItemStack(HearthwildItems.PEACH.get())).displayItems((p,o)->{
  o.accept(HearthwildItems.CHOCOLATE_CAKE.get());o.accept(HearthwildItems.STRAWBERRY_CAKE.get());o.accept(HearthwildItems.VANILLA_CAKE.get());o.accept(HearthwildItems.DONUT.get());o.accept(HearthwildItems.CHOCOLATE_DONUT.get());o.accept(HearthwildItems.STRAWBERRY_DONUT.get());o.accept(HearthwildItems.CHOCOLATE_ICE_CREAM.get());o.accept(HearthwildItems.STRAWBERRY_ICE_CREAM.get());o.accept(HearthwildItems.VANILLA_ICE_CREAM.get());o.accept(HearthwildItems.SUSHI.get());o.accept(HearthwildItems.COTTON_CANDY.get());o.accept(HearthwildItems.COOKED_RICE.get());o.accept(HearthwildItems.MILK_TEA.get());o.accept(HearthwildItems.COFFEE.get());o.accept(HearthwildItems.BOBA_TEA.get());o.accept(HearthwildItems.LEMONADE.get());o.accept(HearthwildItems.MATCHA_DRINK.get());o.accept(HearthwildItems.STRAWBERRY_MILK.get());o.accept(HearthwildItems.TARO_DRINK.get());o.accept(HearthwildItems.PEACH.get());o.accept(HearthwildSpawnEggs.SHIBA.get());o.accept(HearthwildSpawnEggs.COW.get());o.accept(HearthwildSpawnEggs.CAT.get());
 }).build());
 public static void register(IEventBus bus){TABS.register(bus);}
}
