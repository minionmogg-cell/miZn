package com.personal.mizunocraft;

import com.google.gson.JsonParser;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Pack metadata; membership in result tags and prices are checked at use time. */
public final class DecorWorkbenchCatalog {
    public record Entry(ResourceLocation id, String category, double extent) {
        public int tier() { return DecorWorkbenchConfig.tier(extent); }
        public ItemStack stack() { return new ItemStack(BuiltInRegistries.ITEM.get(id)); }
    }
    private static final Map<ResourceLocation, Entry> ENTRIES = new java.util.concurrent.ConcurrentHashMap<>(load());
    private DecorWorkbenchCatalog() { }

    /** Add an addon block to the existing workbench catalog after registry initialization. */
    public static void registerExternal(ResourceLocation id, String category, double extent) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(category, "category");
        if (extent < 0.0 || !Double.isFinite(extent)) throw new IllegalArgumentException("Invalid extent: " + extent);
        if (!Set.of(DecorWorkbenchConfig.CATEGORIES).contains(category)) {
            throw new IllegalArgumentException("Unknown workbench category: " + category);
        }
        Entry previous = ENTRIES.putIfAbsent(id, new Entry(id, category, extent));
        if (previous != null) throw new IllegalArgumentException("Catalog ID already registered: " + id);
    }
    private static Map<ResourceLocation, Entry> load() {
        var entries = new LinkedHashMap<ResourceLocation, Entry>();
        try (var stream = DecorWorkbenchCatalog.class.getResourceAsStream("/assets/mizunocraft/decor_catalog.json")) {
            if (stream == null) throw new IllegalStateException("Missing decor catalog");
            var root = JsonParser.parseReader(new InputStreamReader(stream, StandardCharsets.UTF_8)).getAsJsonObject();
            for (var row : root.getAsJsonObject("entries").entrySet()) {
                var value = row.getValue().getAsJsonObject();
                var id = ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, row.getKey());
                entries.put(id, new Entry(id, value.get("category").getAsString(), value.get("extent").getAsDouble()));
            }
        } catch (Exception e) { throw new IllegalStateException("Invalid decoration catalog", e); }
        return entries;
    }
    public static Entry get(ResourceLocation id) { return ENTRIES.get(id); }
    public static Collection<Entry> entries() { return ENTRIES.values(); }
    public static TagKey<Item> inputTag(String category) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, "decor_inputs/" + category));
    }
    public static boolean accepts(ItemStack stack) {
        if (stack.isEmpty()) return false;
        for (String category : DecorWorkbenchConfig.CATEGORIES)
            if (DecorWorkbenchConfig.enabled(category) && stack.is(inputTag(category))) return true;
        return false;
    }
    public static DecorWorkbenchRecipe recipe(Level level, ResourceLocation selected) {
        var entry = get(selected);
        if (entry == null || !DecorWorkbenchConfig.enabled(entry.category())) return null;
        for (var holder : level.getRecipeManager().getAllRecipesFor(DecorWorkbenchRegistration.RECIPE_TYPE.get()))
            if (holder.value().allows(entry)) return holder.value();
        return null;
    }
}
