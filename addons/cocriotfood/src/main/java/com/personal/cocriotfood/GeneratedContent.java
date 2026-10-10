package com.personal.cocriotfood;
import com.personal.mizunocraft.ModelShapeBlock;
import com.personal.mizunocraft.DecorWorkbenchCatalog;
import net.minecraft.resources.ResourceLocation;
final class GeneratedContent {
    static void register() {
        register_food_bread_baguette();
        register_food_bread_basket();
        register_food_bread_shelf();
        register_food_bread_shelf_baguette();
        register_food_bread_shelf_empty();
        register_food_bread_woodtray();
        register_food_bread_woodtray1();
        register_food_bread_woodtray2();
        register_food_bread_woodtray3();
        register_food_bread_woodtray4();
        register_food_bread_woodtray_big();
        register_food_bread_woodtray_empty();
        register_food_breakfast_croissant();
        register_food_breakfast_croissant_blue();
        register_food_breakfast_toast();
        register_food_breakfast_toast_blue();
        register_food_cake_stand_cupcake();
        register_food_cake_stand_empty();
        register_food_cake_stand_tart_red();
        register_food_cake_stand_tart_yellow();
        register_food_cake_whole_natural();
        register_food_dish_set_natural();
        register_food_dish_set_red();
        register_food_hamburger_american();
        register_food_hamburger_fastfood();
        register_food_hamburger_plate();
        register_food_jar_cookie();
        register_food_pancake_berry();
        register_food_pancake_chocolate();
        register_food_pancake_plane();
        register_food_pineapple();
        register_food_pizza_cheese();
        register_food_pizza_tomato();
        register_food_steak();
        register_food_steak_luxury();
        register_menu_easel_black();
        register_menu_easel_green();
        register_menu_easel_white();
        register_menu_standframe_green();
        register_menu_wall_black();
        register_menu_wall_green();
        register_menu_wall_white();
        register_panrack();
        register_panrack_empty();
        registerTops();
        registerRacks();
    }
    static void registerTops() {
        ModelShapeBlock.registerExternalShape("cocriotfood:panrack_top", new double[][]{{1,0.0,1,2.5,15.5,2.5},{13.5,0.0,13.5,15,15.5,15},{13.5,0.0,1,15,15.5,2.5},{1,0.0,13.5,2.5,15.5,15},{2.5,14.0,13.5,13.5,15.5,15},{2.5,14.0,1,13.5,15.5,2.5},{13.5,14.0,2.5,15,15.5,13.5},{1,14.0,2.5,2.5,15.5,13.5},{1.5,0.5,1.5,14.5,1.5,14.5},{1.5,7.0,1.5,14.5,8.0,14.5},{8.7448,1.5,8.04,12.2448,4.0,11.04},{12.28033,1.5,4.50447,15.78033,4.0,7.50447},{8.7448,1.5,0.96893,12.2448,4.0,3.96893},{4.1486,1.5,4.85802,7.6486,4.0,7.85802},{7.7448,1.5,9.02,13.2448,3.0,11.02},{11.28033,1.5,5.48447,16.0,3.0,7.48447},{7.7448,1.5,1.94893,13.2448,3.0,3.94893},{3.1486,1.5,5.83802,8.6486,3.0,7.83802},{6.7448,1.5,10,14.2448,2.5,11},{10.28033,1.5,6.46447,16.0,2.5,7.46447},{6.7448,1.5,2.92893,14.2448,2.5,3.92893},{2.1486,1.5,6.81802,9.6486,2.5,7.81802},{8.7448,8.0,8.04,12.2448,10.5,11.04},{12.28033,8.0,4.50447,15.78033,10.5,7.50447},{8.7448,8.0,0.96893,12.2448,10.5,3.96893},{4.1486,8.0,4.85802,7.6486,10.5,7.85802},{7.7448,8.0,9.02,13.2448,9.5,11.02},{11.28033,8.0,5.48447,16.0,9.5,7.48447},{7.7448,8.0,1.94893,13.2448,9.5,3.94893},{3.1486,8.0,5.83802,8.6486,9.5,7.83802},{6.7448,8.0,10,14.2448,9.0,11},{10.28033,8.0,6.46447,16.0,9.0,7.46447},{6.7448,8.0,2.92893,14.2448,9.0,3.92893},{2.1486,8.0,6.81802,9.6486,9.0,7.81802}}, 0, 0, false);
        CocriotFoodAddon.registerTop("panrack_top", 0);
        CocriotFoodAddon.registerPair("panrack", "panrack_top");
        ModelShapeBlock.registerExternalShape("cocriotfood:panrack_empty_top", new double[][]{{1,0.0,1,2.5,15.5,2.5},{13.5,0.0,13.5,15,15.5,15},{13.5,0.0,1,15,15.5,2.5},{1,0.0,13.5,2.5,15.5,15},{2.5,14.0,13.5,13.5,15.5,15},{2.5,14.0,1,13.5,15.5,2.5},{13.5,14.0,2.5,15,15.5,13.5},{1,14.0,2.5,2.5,15.5,13.5},{1.5,0.5,1.5,14.5,1.5,14.5},{1.5,7.0,1.5,14.5,8.0,14.5},{8.7448,1.5,8.04,12.2448,4.0,11.04},{12.28033,1.5,4.50447,15.78033,4.0,7.50447},{8.7448,1.5,0.96893,12.2448,4.0,3.96893},{4.1486,1.5,4.85802,7.6486,4.0,7.85802},{7.7448,1.5,9.02,13.2448,3.0,11.02},{11.28033,1.5,5.48447,16.0,3.0,7.48447},{7.7448,1.5,1.94893,13.2448,3.0,3.94893},{3.1486,1.5,5.83802,8.6486,3.0,7.83802},{6.7448,1.5,10,14.2448,2.5,11},{10.28033,1.5,6.46447,16.0,2.5,7.46447},{6.7448,1.5,2.92893,14.2448,2.5,3.92893},{2.1486,1.5,6.81802,9.6486,2.5,7.81802},{8.7448,8.0,8.04,12.2448,10.5,11.04},{12.28033,8.0,4.50447,15.78033,10.5,7.50447},{8.7448,8.0,0.96893,12.2448,10.5,3.96893},{4.1486,8.0,4.85802,7.6486,10.5,7.85802},{7.7448,8.0,9.02,13.2448,9.5,11.02},{11.28033,8.0,5.48447,16.0,9.5,7.48447},{7.7448,8.0,1.94893,13.2448,9.5,3.94893},{3.1486,8.0,5.83802,8.6486,9.5,7.83802},{6.7448,8.0,10,14.2448,9.0,11},{10.28033,8.0,6.46447,16.0,9.0,7.46447},{6.7448,8.0,2.92893,14.2448,9.0,3.92893},{2.1486,8.0,6.81802,9.6486,9.0,7.81802}}, 0, 0, false);
        CocriotFoodAddon.registerTop("panrack_empty_top", 0);
        CocriotFoodAddon.registerPair("panrack_empty", "panrack_empty_top");
    }
    static void registerRacks() {
        CocriotFoodAddon.registerRack("panrack_empty", new double[]{8, 6, 8, 8, 11.5, 8});
        CocriotFoodAddon.registerRack("panrack_empty_top", new double[]{8, 1.5, 8, 8, 8, 8});
    }
    static void registerCatalog() {
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_baguette"), "food", 16.2862773820823);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_basket"), "food", 14.465047184618372);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_shelf"), "food", 16);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_shelf_baguette"), "food", 16);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_shelf_empty"), "food", 16);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray1"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray2"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray3"), "food", 14.643859659213112);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray4"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray_big"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_bread_woodtray_empty"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_breakfast_croissant"), "food", 10.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_breakfast_croissant_blue"), "food", 10.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_breakfast_toast"), "food", 10.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_breakfast_toast_blue"), "food", 10.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_cake_stand_cupcake"), "food", 12.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_cake_stand_empty"), "food", 12.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_cake_stand_tart_red"), "food", 12.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_cake_stand_tart_yellow"), "food", 12.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_cake_whole_natural"), "food", 12);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_dish_set_natural"), "food", 16);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_dish_set_red"), "food", 16);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_hamburger_american"), "food", 13.064381294851643);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_hamburger_fastfood"), "food", 14.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_hamburger_plate"), "food", 11.083630944789018);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_jar_cookie"), "food", 12);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pancake_berry"), "food", 8.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pancake_chocolate"), "food", 8);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pancake_plane"), "food", 8.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pineapple"), "food", 13.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pizza_cheese"), "food", 15.02547409607833);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_pizza_tomato"), "food", 15.02547409607833);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_steak"), "food", 12.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "food_steak_luxury"), "food", 10.5);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_easel_black"), "food", 16.025800787376905);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_easel_green"), "food", 16.025800787376905);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_easel_white"), "food", 16.025800787376905);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_standframe_green"), "food", 10.545358289989244);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_wall_black"), "food", 16.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_wall_green"), "food", 16.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "menu_wall_white"), "food", 16.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "panrack"), "food", 16.0);
        DecorWorkbenchCatalog.registerExternal(ResourceLocation.fromNamespaceAndPath(CocriotFoodAddon.MODID, "panrack_empty"), "food", 16.0);
    }
    private static void register_food_bread_baguette() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_baguette", new double[][]{{2,0.0,2,14,8.0,3},{2,0.0,13,14,12.5,14},{2.01,0.0,2,3.01,11.5,14},{1.99,9.0,7,3.02,10.5,16.0},{13,9.0,7,14.01,10.5,16.0},{12.99,0.0,2,13.99,11.5,14},{10.5,3.0,3.5,13,16.0,7},{9,3.0,9.2,12.5,16.0,11.7},{4,3.0,9.2,7.5,16.0,11.7},{6,2.5,6,9.5,16.0,8.5},{2,0.0,2,14,0.5,14}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_baguette", 0);
    }
    private static void register_food_bread_basket() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_basket", new double[][]{{1,0.0,3,15,4.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_basket", 0);
    }
    private static void register_food_bread_shelf() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_shelf", new double[][]{{0.0,0.0,0.0,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_shelf", 0);
    }
    private static void register_food_bread_shelf_baguette() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_shelf_baguette", new double[][]{{0.0,0.0,0.0,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_shelf_baguette", 0);
    }
    private static void register_food_bread_shelf_empty() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_shelf_empty", new double[][]{{0.0,0.0,0.0,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_shelf_empty", 0);
    }
    private static void register_food_bread_woodtray() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray", new double[][]{{3.1486,1.0,4.85802,8.6486,3.5,7.85802},{1,0.0,1,15,2.0,15},{8.7448,1.0,0.96893,12.2448,3.5,11.04},{7.7448,1.0,1.94893,13.2448,2.5,11.02},{6.7448,1.0,2.92893,14.2448,2.0,11},{10.28033,1.0,5.48447,16.0,2.5,7.48447},{12.28033,1.0,4.50447,15.78033,3.5,7.50447}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray", 0);
    }
    private static void register_food_bread_woodtray1() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray1", new double[][]{{2,1.0,2.5,6.5,3.0,7},{9,1.0,3,13.5,3.0,7.5},{2.5,1.0,8,7,3.0,12.5},{8.5,1.0,8.5,13,3.0,13},{1,0.0,1,15,1.0,15}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray1", 0);
    }
    private static void register_food_bread_woodtray2() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray2", new double[][]{{2.5,1.0,2,7.5,2.5,7},{8.5,1.0,9.5,13.5,2.5,14.5},{10,1.0,3,15,2.5,8},{2,1.0,7,7,2.5,12},{3.5,2.5,3,6.5,3.5,6},{9.5,2.5,10.5,12.5,3.5,13.5},{11,2.5,4,14,3.5,7},{3,2.5,8,6,3.5,11},{1,0.0,1,15,1.0,15}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray2", 0);
    }
    private static void register_food_bread_woodtray3() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray3", new double[][]{{9,1.0,2,14.5,3.5,7.5},{1.5,1.0,4,7,3.5,9.5},{7,1.0,7.5,12.5,4.0,13},{1,0.0,1,15,1.0,15}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray3", 0);
    }
    private static void register_food_bread_woodtray4() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray4", new double[][]{{5,1.0,3,8,3.0,13},{10,1.0,2.5,13,3.0,12.5},{7.5,3.0,3,10.5,5.0,13},{1,0.0,1,15,1.0,15}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray4", 0);
    }
    private static void register_food_bread_woodtray_big() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray_big", new double[][]{{1,0.0,1,15,1.0,15},{1.5,1.0,1.5,7.5,7.0,14.5},{8.5,1.0,1.5,14.5,7.0,14.5}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray_big", 0);
    }
    private static void register_food_bread_woodtray_empty() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_bread_woodtray_empty", new double[][]{{1,0.0,1,15,1.0,15}}, 0, 0, false);
        CocriotFoodAddon.register("food_bread_woodtray_empty", 0);
    }
    private static void register_food_breakfast_croissant() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_breakfast_croissant", new double[][]{{8,1.0,4,11.5,3.0,8},{2.75,0.0,1.25,13.25,1.0,11.75},{8,1.0,3,10.5,2.5,9},{8,1.0,2,9.5,2.0,10}}, 0, 0, false);
        CocriotFoodAddon.register("food_breakfast_croissant", 0);
    }
    private static void register_food_breakfast_croissant_blue() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_breakfast_croissant_blue", new double[][]{{8,1.0,4,11.5,3.0,8},{2.75,0.0,1.25,13.25,1.0,11.75},{8,1.0,3,10.5,2.5,9},{8,1.0,2,9.5,2.0,10}}, 0, 0, false);
        CocriotFoodAddon.register("food_breakfast_croissant_blue", 0);
    }
    private static void register_food_breakfast_toast() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_breakfast_toast", new double[][]{{8,1.0,2,13.5,3.0,8.5},{2.75,0.0,1.25,13.25,1.0,11.75}}, 0, 0, false);
        CocriotFoodAddon.register("food_breakfast_toast", 0);
    }
    private static void register_food_breakfast_toast_blue() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_breakfast_toast_blue", new double[][]{{8,1.0,2,13.5,3.0,8.5},{2.75,0.0,1.25,13.25,1.0,11.75}}, 0, 0, false);
        CocriotFoodAddon.register("food_breakfast_toast_blue", 0);
    }
    private static void register_food_cake_stand_cupcake() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_cake_stand_cupcake", new double[][]{{7.5,10.0,7.5,8.5,11.0,8.5},{7,11.0,7,9,12.5,9},{2,3.0,2,14,4.0,14},{7,1.0,7,9,3.0,9},{5,0.0,5,11,1.0,11},{3,4.0,3,13,10.0,13},{5,4.0,8,8,7.5,11},{9,4.0,6,12,7.5,9},{5.5,4.0,4,8.5,7.5,7}}, 0, 0, false);
        CocriotFoodAddon.register("food_cake_stand_cupcake", 0);
    }
    private static void register_food_cake_stand_empty() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_cake_stand_empty", new double[][]{{7.5,10.0,7.5,8.5,11.0,8.5},{7,11.0,7,9,12.5,9},{2,3.0,2,14,4.0,14},{7,1.0,7,9,3.0,9},{5,0.0,5,11,1.0,11},{3,4.0,3,13,10.0,13}}, 0, 0, false);
        CocriotFoodAddon.register("food_cake_stand_empty", 0);
    }
    private static void register_food_cake_stand_tart_red() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_cake_stand_tart_red", new double[][]{{4,4.0,4,12,6.0,12},{7.5,10.0,7.5,8.5,11.0,8.5},{7,11.0,7,9,12.5,9},{2,3.0,2,14,4.0,14},{7,1.0,7,9,3.0,9},{5,0.0,5,11,1.0,11},{3,4.0,3,13,10.0,13}}, 0, 0, false);
        CocriotFoodAddon.register("food_cake_stand_tart_red", 0);
    }
    private static void register_food_cake_stand_tart_yellow() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_cake_stand_tart_yellow", new double[][]{{4,4.0,4,12,6.0,12},{7.5,10.0,7.5,8.5,11.0,8.5},{7,11.0,7,9,12.5,9},{2,3.0,2,14,4.0,14},{7,1.0,7,9,3.0,9},{5,0.0,5,11,1.0,11},{3,4.0,3,13,10.0,13}}, 0, 0, false);
        CocriotFoodAddon.register("food_cake_stand_tart_yellow", 0);
    }
    private static void register_food_cake_whole_natural() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_cake_whole_natural", new double[][]{{2,0.0,2,14,1.0,14},{4,1.0,4,8,4.5,12},{8,1.0,4,12,4.5,8}}, 0, 0, false);
        CocriotFoodAddon.register("food_cake_whole_natural", 0);
    }
    private static void register_food_dish_set_natural() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_dish_set_natural", new double[][]{{2.5,0.0,0.0,13.5,1.0,16.0},{7,1.0,5,9.5,2.0,13},{0.5,1.0,6,2,1.5,8.5},{1,1.0,8.5,1.5,1.5,14},{15,1.0,5.5,15.5,1.5,14},{14.5,1.0,6,15,1.5,10.5}}, 0, 0, false);
        CocriotFoodAddon.register("food_dish_set_natural", 0);
    }
    private static void register_food_dish_set_red() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_dish_set_red", new double[][]{{2.5,0.0,0.0,13.5,1.0,16.0},{7,1.0,5,9.5,2.0,13},{0.5,1.0,6,2,1.5,8.5},{1,1.0,8.5,1.5,1.5,14},{15,1.0,5.5,15.5,1.5,14},{14.5,1.0,6,15,1.5,10.5}}, 0, 0, false);
        CocriotFoodAddon.register("food_dish_set_red", 0);
    }
    private static void register_food_hamburger_american() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_hamburger_american", new double[][]{{9.5,0.1,3.5,14,3.6,8},{0.5,0.0,13.5,3,1.5,16.0},{0.5,3.0,13.5,3,6.0,16.0},{1,1.5,14,2.5,7.5,15.5},{1.4,7.5,14.4,2.15,9.5,15.15}}, 0, 0, false);
        CocriotFoodAddon.register("food_hamburger_american", 0);
    }
    private static void register_food_hamburger_fastfood() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_hamburger_fastfood", new double[][]{{2,1.0,3.5,6.5,4.0,8},{0.75,0.0,1.25,15.25,1.0,11.75},{8,1.0,9,10.5,3.5,11.5},{7.5,3.5,8.5,11,6.0,12},{9.5,1.0,3,14,2.5,6.5},{8.5,6.0,9.5,9,8.5,10}}, 0, 0, false);
        CocriotFoodAddon.register("food_hamburger_fastfood", 0);
    }
    private static void register_food_hamburger_plate() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_hamburger_plate", new double[][]{{5.5,1.0,4.5,10,4.5,9},{2.75,0.0,1.25,13.25,1.0,11.75},{5,1.0,8.5,7.5,2.5,11}}, 0, 0, false);
        CocriotFoodAddon.register("food_hamburger_plate", 0);
    }
    private static void register_food_jar_cookie() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_jar_cookie", new double[][]{{4,0.0,5,8.5,8.0,10},{5,0.0,4,10,8.0,8.5},{6.5,10.0,6.5,8.5,12.0,8.5},{5,0.0,5,10,9.0,11},{4.5,0.0,4.5,10.5,10.0,10.5},{6.5,1.0,5,10,4.5,9.5},{10,0.0,5,11,8.0,10}}, 0, 0, false);
        CocriotFoodAddon.register("food_jar_cookie", 0);
    }
    private static void register_food_pancake_berry() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pancake_berry", new double[][]{{4,0.0,3,12,1.0,11},{5.7269,1.0,4.6944,10.2269,3.5,9.1944},{6.5,3.5,5.5,8,4.0,7.5},{8,4.0,7,9.5,4.5,9},{8.5,3.5,5,10,4.0,7},{7,3.5,7.5,8,4.5,8.5},{9,3.5,6.5,10,4.5,7.5},{5,1.0,5.5,6,2.0,6.5},{9.5,1.0,4,10.5,2.0,5}}, 0, 0, false);
        CocriotFoodAddon.register("food_pancake_berry", 0);
    }
    private static void register_food_pancake_chocolate() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pancake_chocolate", new double[][]{{6,1.0,4.5,7.5,4.0,8},{5.7269,1.0,4.6944,10.2269,4.5,9.1944},{4,0.0,3,12,5.0,11},{7.5,1.0,4,9.5,4.0,8.5},{8.5,3.5,5,10,4.5,9},{8.5,1.0,4,11,4.5,7.5},{10.5733,1.1768,7.5,11.0733,2.6768,9}}, 0, 0, false);
        CocriotFoodAddon.register("food_pancake_chocolate", 0);
    }
    private static void register_food_pancake_plane() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pancake_plane", new double[][]{{4,0.0,3,12,1.0,11},{5.7269,1.0,4.6944,10.2269,3.5,9.1944},{7.5,3.5,6,9,4.0,7.5}}, 0, 0, false);
        CocriotFoodAddon.register("food_pancake_plane", 0);
    }
    private static void register_food_pineapple() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pineapple", new double[][]{{5.5,0.0,5.5,10.5,6.5,10.5}}, 0, 0, false);
        CocriotFoodAddon.register("food_pineapple", 0);
    }
    private static void register_food_pizza_cheese() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pizza_cheese", new double[][]{{2.75,1.0,2.75,13.25,2.0,13.25},{2.25,0.0,2.25,13.75,1.0,13.75}}, 0, 0, false);
        CocriotFoodAddon.register("food_pizza_cheese", 0);
    }
    private static void register_food_pizza_tomato() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_pizza_tomato", new double[][]{{2.75,1.0,2.75,13.25,2.0,13.25},{2.25,0.0,2.25,13.75,1.0,13.75}}, 0, 0, false);
        CocriotFoodAddon.register("food_pizza_tomato", 0);
    }
    private static void register_food_steak() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_steak", new double[][]{{2,0.0,1.5,14,1.0,10.5},{4.3056,1.0,3.2269,11.8056,2.5,8.2269}}, 0, 0, false);
        CocriotFoodAddon.register("food_steak", 0);
    }
    private static void register_food_steak_luxury() {
        ModelShapeBlock.registerExternalShape("cocriotfood:food_steak_luxury", new double[][]{{11,1.0,3,13,2.0,6.5},{3.5,1.0,4,5.5,2.0,7.5},{6.5,0.0,4.5,8.5,1.0,8},{2.75,0.0,1.25,13.25,1.0,11.75}}, 0, 0, false);
        CocriotFoodAddon.register("food_steak_luxury", 0);
    }
    private static void register_menu_easel_black() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_easel_black", new double[][]{{14,0.0,2.5,16.0,16.0,4.5},{0.125,0.75,11.5,2.125,16.0,13.5},{14,0.0,11.5,16.0,16.0,13.5},{0.125,0.75,2.5,2.125,16.0,4.5},{0.5,4.0,2.5,1.5,16.0,13.5},{14.625,3.5,2.5,15.625,16.0,13.5},{4.5,6.5,3.5,11.5,8.0,12.501}}, 0, 0, false);
        CocriotFoodAddon.register("menu_easel_black", 0);
    }
    private static void register_menu_easel_green() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_easel_green", new double[][]{{14,0.0,2.5,16.0,16.0,4.5},{0.125,0.75,11.5,2.125,16.0,13.5},{14,0.0,11.5,16.0,16.0,13.5},{0.125,0.75,2.5,2.125,16.0,4.5},{0.5,4.0,2.5,1.5,16.0,13.5},{14.625,3.5,2.5,15.625,16.0,13.5},{4.5,6.5,3.5,11.5,8.0,12.501}}, 0, 0, false);
        CocriotFoodAddon.register("menu_easel_green", 0);
    }
    private static void register_menu_easel_white() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_easel_white", new double[][]{{14,0.0,2.5,16.0,16.0,4.5},{0.125,0.75,11.5,2.125,16.0,13.5},{14,0.0,11.5,16.0,16.0,13.5},{0.125,0.75,2.5,2.125,16.0,4.5},{0.5,4.0,2.5,1.5,16.0,13.5},{14.625,3.5,2.5,15.625,16.0,13.5},{4.5,6.5,3.5,11.5,8.0,12.501}}, 0, 0, false);
        CocriotFoodAddon.register("menu_easel_white", 0);
    }
    private static void register_menu_standframe_green() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_standframe_green", new double[][]{{6,0.0,5,7,11.0,13},{6.5,0.0,8.5,10.5,1.0,9.5}}, 0, 0, false);
        CocriotFoodAddon.register("menu_standframe_green", 0);
    }
    private static void register_menu_wall_black() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_wall_black", new double[][]{{0.0,0.0,15,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("menu_wall_black", 0);
    }
    private static void register_menu_wall_green() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_wall_green", new double[][]{{0.0,0.0,15,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("menu_wall_green", 0);
    }
    private static void register_menu_wall_white() {
        ModelShapeBlock.registerExternalShape("cocriotfood:menu_wall_white", new double[][]{{0.0,0.0,15,16.0,16.0,16.0}}, 0, 0, false);
        CocriotFoodAddon.register("menu_wall_white", 0);
    }
    private static void register_panrack() {
        ModelShapeBlock.registerExternalShape("cocriotfood:panrack", new double[][]{{1,2.5,1,2.5,16.0,2.5},{13.5,2.5,13.5,15,16.0,15},{13.5,2.5,1,15,16.0,2.5},{1,2.5,13.5,2.5,16.0,15},{1,0.0,13,2.5,2.5,15.5},{0.5,0.0,1,3,2.5,2.5},{13,0.0,13.5,15.5,2.5,15},{1.5,5.0,1.5,14.5,6.0,14.5},{1.5,10.5,1.5,14.5,11.5,14.5},{9,6.0,2,14.5,8.5,7.5},{1.5,6.0,4,7,8.5,9.5},{7,6.0,7.5,12.5,9.0,13},{7.2362,11.5,8.18977,12.7362,14.0,13.68977},{6.30692,11.5,1.03387,11.80692,14.0,6.53387},{1.1992,11.5,4.88948,6.6992,14.5,10.38948}}, 0, 0, false);
        CocriotFoodAddon.registerFrame("panrack", 0);
    }
    private static void register_panrack_empty() {
        ModelShapeBlock.registerExternalShape("cocriotfood:panrack_empty", new double[][]{{1,2.5,1,2.5,16.0,2.5},{13.5,2.5,13.5,15,16.0,15},{13.5,2.5,1,15,16.0,2.5},{1,2.5,13.5,2.5,16.0,15},{1,0.0,13,2.5,2.5,15.5},{0.5,0.0,1,3,2.5,2.5},{13,0.0,13.5,15.5,2.5,15},{1.5,5.0,1.5,14.5,6.0,14.5},{1.5,10.5,1.5,14.5,11.5,14.5},{9,6.0,2,14.5,8.5,7.5},{1.5,6.0,4,7,8.5,9.5},{7,6.0,7.5,12.5,9.0,13},{7.2362,11.5,8.18977,12.7362,14.0,13.68977},{6.30692,11.5,1.03387,11.80692,14.0,6.53387},{1.1992,11.5,4.88948,6.6992,14.5,10.38948}}, 0, 0, false);
        CocriotFoodAddon.registerFrame("panrack_empty", 0);
    }
}
