package com.personal.mizunocraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class DecorWorkbenchRegistration {
    private static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, MizunoCraft.MODID);
    private static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, MizunoCraft.MODID);
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, MizunoCraft.MODID);
    public static final DeferredHolder<MenuType<?>, MenuType<DecorWorkbenchMenu>> MENU = MENUS.register("decor_workbench",
            () -> IMenuTypeExtension.create((id, inventory, buf) -> new DecorWorkbenchMenu(id, inventory, buf.readBlockPos())));
    public static final DeferredHolder<RecipeType<?>, RecipeType<DecorWorkbenchRecipe>> RECIPE_TYPE = TYPES.register("decor_workbench",
            () -> new RecipeType<DecorWorkbenchRecipe>() { @Override public String toString() { return "mizunocraft:decor_workbench"; } });
    public static final DeferredHolder<RecipeSerializer<?>, DecorWorkbenchRecipe.Serializer> SERIALIZER = SERIALIZERS.register("decor_workbench", DecorWorkbenchRecipe.Serializer::new);
    static void register(IEventBus bus) { MENUS.register(bus); TYPES.register(bus); SERIALIZERS.register(bus); bus.addListener(DecorWorkbenchNetwork::register); }
}
