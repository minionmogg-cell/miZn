package com.personal.mizunocraft;
final class SmallDecorIds {
    private SmallDecorIds() {}
    static boolean isSmall(String id) {
        return switch (id) {
            case "garden_breeze_big_shovel" -> true;
            case "garden_breeze_seed_box" -> true;
            case "ghoulcraft_furniture_bed_iron_orange" -> true;
            case "ghoulcraft_furniture_canopy_acacia_lime" -> true;
            case "ghoulcraft_furniture_canopy_acacia_orange" -> true;
            case "ghoulcraft_furniture_canopy_birch_lime" -> true;
            case "ghoulcraft_furniture_canopy_birch_orange" -> true;
            case "ghoulcraft_furniture_canopy_dark_lime" -> true;
            case "ghoulcraft_furniture_canopy_dark_orange" -> true;
            case "ghoulcraft_furniture_canopy_junge_lime" -> true;
            case "ghoulcraft_furniture_canopy_jungle_lime" -> true;
            case "ghoulcraft_furniture_canopy_jungle_orange" -> true;
            case "ghoulcraft_furniture_canopy_oak_lime" -> true;
            case "ghoulcraft_furniture_canopy_oak_orange" -> true;
            case "ghoulcraft_furniture_canopy_spruce_lime" -> true;
            case "ghoulcraft_furniture_canopy_spruce_orange" -> true;
            case "ghoulcraft_furniture_tablecloth_lime" -> true;
            case "ghoulcraft_furniture_tablecloth_orange" -> true;
            case "ghoulcraft_furniture_utah_teapot" -> true;
            case "ghoulcraft_garden_honey_jar" -> true;
            case "ghoulcraft_garden_lime_awning" -> true;
            case "ghoulcraft_garden_orange_awning" -> true;
            case "ghoulcraft_garden_pepper_green" -> true;
            case "ghoulcraft_garden_pepper_red" -> true;
            case "ghoulcraft_garden_pepper_yellow" -> true;
            case "ghoulcraft_garden_shutter_lime" -> true;
            case "ghoulcraft_garden_shutter_orange" -> true;
            case "hananacraft_glass_bottle_1_drinkdispenser" -> true;
            case "hananacraft_glass_bottle_perfume" -> true;
            case "hananacraft_glass_bottle_perfumesmall" -> true;
            case "hananacraft_golden_apple_orangebasket" -> true;
            case "hananacraft_leather_boots_1_shoes" -> true;
            case "hananacraft_leather_boots_2_shoes" -> true;
            case "hananacraft_leather_boots_3_shoes" -> true;
            case "hananacraft_lime_carpet_1_stairs" -> true;
            case "hananacraft_lime_wool_2_tablecloth" -> true;
            case "hananacraft_orange_carpet_1_stairs" -> true;
            case "hananacraft_orange_wool_2_tablecloth" -> true;
            case "hananacraft_paper_1_polaroid" -> true;
            case "hananacraft_paper_2_polaroid" -> true;
            default -> false;
        };
    }
}
