package com.personal.mizunocraft;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

/** One recipe represents a material tag and price tier yielding any member of a block tag. */
public record DecorWorkbenchRecipe(String category, int tier, ResourceLocation material, ResourceLocation results)
        implements Recipe<SingleRecipeInput> {
    public static final MapCodec<DecorWorkbenchRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Codec.STRING.fieldOf("category").forGetter(DecorWorkbenchRecipe::category),
            Codec.intRange(1, 3).fieldOf("tier").forGetter(DecorWorkbenchRecipe::tier),
            ResourceLocation.CODEC.fieldOf("material").forGetter(DecorWorkbenchRecipe::material),
            ResourceLocation.CODEC.fieldOf("results").forGetter(DecorWorkbenchRecipe::results)
    ).apply(i, DecorWorkbenchRecipe::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, DecorWorkbenchRecipe> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8, DecorWorkbenchRecipe::category, ByteBufCodecs.VAR_INT, DecorWorkbenchRecipe::tier,
            ResourceLocation.STREAM_CODEC, DecorWorkbenchRecipe::material, ResourceLocation.STREAM_CODEC, DecorWorkbenchRecipe::results,
            DecorWorkbenchRecipe::new);
    public int cost() { return DecorWorkbenchConfig.cost(category, tier); }
    public Ingredient ingredient() { return Ingredient.of(TagKey.create(Registries.ITEM, material)); }
    public boolean allows(DecorWorkbenchCatalog.Entry entry) {
        return category.equals(entry.category()) && tier == entry.tier() && DecorWorkbenchConfig.enabled(category)
                && !entry.stack().isEmpty() && BuiltInRegistries.BLOCK.get(entry.id()).builtInRegistryHolder()
                        .is(TagKey.create(Registries.BLOCK, results));
    }
    public boolean accepts(ItemStack input) {
        return DecorWorkbenchConfig.enabled(category) && input.is(TagKey.create(Registries.ITEM, material));
    }
    @Override public boolean matches(SingleRecipeInput input, Level level) { return accepts(input.item()) && input.item().getCount() >= cost(); }
    // There is no arbitrary "first" output. Only the server menu can select a member of the group.
    @Override public ItemStack assemble(SingleRecipeInput input, HolderLookup.Provider registries) { return ItemStack.EMPTY; }
    @Override public ItemStack getResultItem(HolderLookup.Provider registries) { return ItemStack.EMPTY; }
    @Override public boolean canCraftInDimensions(int width, int height) { return true; }
    @Override public boolean isSpecial() { return true; }
    @Override public NonNullList<Ingredient> getIngredients() { return NonNullList.of(Ingredient.EMPTY, ingredient()); }
    @Override public RecipeSerializer<?> getSerializer() { return DecorWorkbenchRegistration.SERIALIZER.get(); }
    @Override public RecipeType<?> getType() { return DecorWorkbenchRegistration.RECIPE_TYPE.get(); }
    public static final class Serializer implements RecipeSerializer<DecorWorkbenchRecipe> {
        @Override public MapCodec<DecorWorkbenchRecipe> codec() { return CODEC; }
        @Override public StreamCodec<RegistryFriendlyByteBuf, DecorWorkbenchRecipe> streamCodec() { return STREAM_CODEC; }
    }
}
