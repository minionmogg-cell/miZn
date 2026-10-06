package com.personal.mizunocraft;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.*;

public final class ImportedPackTabs {
    private ImportedPackTabs() {}
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GHOULCRAFT_FURNITURE_TAB = MizunoCraft.CREATIVE_TABS.register("ghoulcraft_furniture", () -> CreativeModeTab.builder().title(Component.literal("Ghoulcraft Furniture")).icon(() -> Items.STICK.getDefaultInstance()).displayItems((p,o) -> {
        MizunoCraft.ITEMS.getEntries().stream().filter(e -> e.getId().getPath().startsWith("ghoulcraft_furniture_")).forEach(e -> o.accept(e.get()));
    }).build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GHOULCRAFT_GARDEN_TAB = MizunoCraft.CREATIVE_TABS.register("ghoulcraft_garden", () -> CreativeModeTab.builder().title(Component.literal("Ghoulcraft Garden")).icon(() -> Items.STICK.getDefaultInstance()).displayItems((p,o) -> {
        MizunoCraft.ITEMS.getEntries().stream().filter(e -> e.getId().getPath().startsWith("ghoulcraft_garden_")).forEach(e -> o.accept(e.get()));
    }).build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> GARDEN_BREEZE_TAB = MizunoCraft.CREATIVE_TABS.register("garden_breeze", () -> CreativeModeTab.builder().title(Component.literal("Garden Breeze")).icon(() -> Items.STICK.getDefaultInstance()).displayItems((p,o) -> {
        MizunoCraft.ITEMS.getEntries().stream().filter(e -> e.getId().getPath().startsWith("garden_breeze_")).forEach(e -> o.accept(e.get()));
    }).build());
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> HANANACRAFT_TAB = MizunoCraft.CREATIVE_TABS.register("hananacraft", () -> CreativeModeTab.builder().title(Component.literal("Hananacraft")).icon(() -> Items.STICK.getDefaultInstance()).displayItems((p,o) -> {
        MizunoCraft.ITEMS.getEntries().stream().filter(e -> e.getId().getPath().startsWith("hananacraft_")).forEach(e -> o.accept(e.get()));
    }).build());
    public static void register() {
        GHOULCRAFT_FURNITURE_REG_0.register();
        GHOULCRAFT_FURNITURE_REG_1.register();
        GHOULCRAFT_FURNITURE_REG_2.register();
        GHOULCRAFT_FURNITURE_REG_3.register();
        GHOULCRAFT_FURNITURE_REG_4.register();
        GHOULCRAFT_GARDEN_REG_0.register();
        GARDEN_BREEZE_REG_0.register();
        GARDEN_BREEZE_REG_1.register();
        HANANACRAFT_REG_0.register();
        HANANACRAFT_REG_1.register();
        HANANACRAFT_REG_2.register();
        HANANACRAFT_REG_3.register();
        HANANACRAFT_REG_4.register();
    }
}