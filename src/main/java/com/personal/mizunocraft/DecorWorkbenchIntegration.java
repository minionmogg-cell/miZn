package com.personal.mizunocraft;

import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** Shared grouped recipe data; viewer APIs are confined to their annotated client plugins. */
public final class DecorWorkbenchIntegration {
    public record Group(ResourceLocation id, DecorWorkbenchRecipe recipe, List<ItemStack> outputs) {
        public List<ItemStack> inputs() {
            return java.util.Arrays.stream(recipe.ingredient().getItems()).map(s -> s.copyWithCount(recipe.cost())).toList();
        }
    }
    public static List<Group> groups(Level level) {
        if (level == null) return List.of();
        return level.getRecipeManager().getAllRecipesFor(DecorWorkbenchRegistration.RECIPE_TYPE.get()).stream()
                .map(h -> new Group(h.id(), h.value(), DecorWorkbenchCatalog.entries().stream()
                        .filter(h.value()::allows).map(DecorWorkbenchCatalog.Entry::stack).toList()))
                .filter(g -> !g.outputs().isEmpty()).toList();
    }
}
