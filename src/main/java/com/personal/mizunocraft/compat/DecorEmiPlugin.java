package com.personal.mizunocraft.compat;

import com.personal.mizunocraft.*;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import java.util.List;

@EmiEntrypoint
public final class DecorEmiPlugin implements EmiPlugin {
    private static final EmiRecipeCategory CATEGORY=new EmiRecipeCategory(ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID,"decor_workbench"),EmiStack.of(MizunoCraft.DECOR_WORKBENCH_ITEM.get()));
    @Override public void register(EmiRegistry registry) {
        registry.addCategory(CATEGORY);registry.addWorkstation(CATEGORY,EmiStack.of(MizunoCraft.DECOR_WORKBENCH_ITEM.get()));
        for(var g:DecorWorkbenchIntegration.groups(Minecraft.getInstance().level)) registry.addRecipe(new GroupRecipe(g));
    }
    private record GroupRecipe(DecorWorkbenchIntegration.Group group) implements EmiRecipe {
        @Override public EmiRecipeCategory getCategory() { return CATEGORY; }
        @Override public ResourceLocation getId() { return group.id(); }
        @Override public List<EmiIngredient> getInputs() { return List.of(EmiIngredient.of(group.recipe().ingredient(),group.recipe().cost())); }
        @Override public List<EmiStack> getOutputs() { return group.outputs().stream().map(EmiStack::of).toList(); }
        @Override public int getDisplayWidth() { return 160; }
        @Override public int getDisplayHeight() { return 60; }
        @Override public boolean supportsRecipeTree() { return false; } // outputs are alternatives, never simultaneous
        @Override public void addWidgets(WidgetHolder w) {
            w.addText(Component.translatable("category.mizunocraft."+group.recipe().category()),2,2,0xff444444,false);
            w.addSlot(getInputs().getFirst(),5,23);
            w.addText(Component.literal("→"),65,28,0xff444444,false);
            w.addSlot(EmiIngredient.of(getOutputs()),120,23).recipeContext(this);
            w.addText(Component.translatable("gui.mizunocraft.choices",group.outputs().size()),2,48,0xff444444,false);
        }
    }
}
