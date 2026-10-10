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
 public static final DeferredHolder<CreativeModeTab,CreativeModeTab> TAB=TABS.register("main",()->CreativeModeTab.builder().title(Component.translatable("itemGroup.hearthwild.main")).icon(()->new ItemStack(HearthwildItems.PEACH.get())).displayItems((p,o)->{o.accept(HearthwildItems.PEACH.get());o.accept(HearthwildItems.DONUT.get());o.accept(HearthwildItems.SUSHI.get());}).build());
 public static void register(IEventBus bus){TABS.register(bus);}
}
