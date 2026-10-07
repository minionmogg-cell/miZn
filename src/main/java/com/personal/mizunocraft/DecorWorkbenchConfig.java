package com.personal.mizunocraft;

import java.util.LinkedHashMap;
import java.util.Map;
import net.neoforged.neoforge.common.ModConfigSpec;

/** SERVER configs are stored in world/serverconfig and synchronized by NeoForge. */
public final class DecorWorkbenchConfig {
    public static final String[] CATEGORIES = {"plants", "textiles", "furniture", "glass", "stone", "metal", "food", "paper", "ceramic", "misc"};
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.DoubleValue SMALL, MEDIUM;
    public static final ModConfigSpec.IntValue FOLIAGE_MULTIPLIER;
    public static final Map<String, ModConfigSpec.BooleanValue> ENABLED = new LinkedHashMap<>();
    static {
        var b = new ModConfigSpec.Builder();
        b.comment("Longest rendered bounding-box axis, in model pixels. Generated tertiles: 16 and 21.").push("cost");
        SMALL = b.defineInRange("smallMaxPixels", 16.0, 0.01, 1024.0);
        MEDIUM = b.defineInRange("mediumMaxPixels", 21.0, 0.01, 1024.0);
        FOLIAGE_MULTIPLIER = b.comment("Leaves consumed = size tier (1/2/3) times this multiplier.")
                .defineInRange("foliageMultiplier", 1, 1, 16);
        b.pop().push("categories");
        for (String category : CATEGORIES) ENABLED.put(category, b.define(category, true));
        b.pop(); SPEC = b.build();
    }
    private DecorWorkbenchConfig() { }
    public static boolean enabled(String category) {
        var value = ENABLED.get(category);
        return value != null && value.get();
    }
    public static int tier(double extent) { return tier(extent, SMALL.get(), MEDIUM.get()); }
    public static int tier(double extent, double small, double medium) {
        if (!Double.isFinite(extent) || extent < 0) throw new IllegalArgumentException("Invalid model extent");
        return extent <= small ? 1 : extent <= Math.max(small, medium) ? 2 : 3;
    }
    public static int cost(String category, int tier) {
        return tier * (category.equals("plants") ? FOLIAGE_MULTIPLIER.get() : 1);
    }
}
