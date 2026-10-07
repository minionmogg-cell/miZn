package com.personal.mizunocraft.compat;

import com.personal.mizunocraft.*;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.IRecipeCategory;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.registration.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public final class DecorJeiPlugin implements IModPlugin {
    private static final RecipeType<DecorWorkbenchIntegration.Group> TYPE = RecipeType.create(MizunoCraft.MODID,"decor_workbench",DecorWorkbenchIntegration.Group.class);
    @Override public ResourceLocation getPluginUid() { return ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID,"decor_workbench"); }
    @Override public void registerCategories(IRecipeCategoryRegistration registration) { registration.addRecipeCategories(new Category()); }
    @Override public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(TYPE,DecorWorkbenchIntegration.groups(Minecraft.getInstance().level));
    }
    @Override public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) { registration.addRecipeCatalyst(MizunoCraft.DECOR_WORKBENCH_ITEM.get(),TYPE); }
    private static final class Category implements IRecipeCategory<DecorWorkbenchIntegration.Group> {
        @Override public RecipeType<DecorWorkbenchIntegration.Group> getRecipeType() { return TYPE; }
        @Override public Component getTitle() { return Component.translatable("block.mizunocraft.decor_workbench"); }
        @Override public IDrawable getIcon() { return null; }
        @Override public int getWidth() { return 160; }
        @Override public int getHeight() { return 60; }
        @Override public void setRecipe(IRecipeLayoutBuilder b,DecorWorkbenchIntegration.Group g,IFocusGroup focus) {
            b.addSlot(RecipeIngredientRole.INPUT,5,23).addItemStacks(g.inputs());
            // Alternative outputs share one slot, so JEI indexes every item without thousands of recipe objects.
            b.addSlot(RecipeIngredientRole.OUTPUT,120,23).addItemStacks(g.outputs());
        }
        @Override public void draw(DecorWorkbenchIntegration.Group g,IRecipeSlotsView slots,GuiGraphics graphics,double mx,double my) {
            var font=Minecraft.getInstance().font;
            graphics.drawString(font,Component.translatable("category.mizunocraft."+g.recipe().category()),2,2,0xff444444,false);
            graphics.drawString(font,"→",65,28,0xff444444,false);
            graphics.drawString(font,Component.translatable("gui.mizunocraft.choices",g.outputs().size()),2,48,0xff444444,false);
        }
    }
}
