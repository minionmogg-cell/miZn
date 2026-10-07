package com.personal.mizunocraft;

final class ContentFrameIds {
    private ContentFrameIds() { }

    static boolean display(String id) {
        return id.equals("hananacraft_glass_1_display")
                || id.equals("hananacraft_glass_2_display")
                || id.equals("hananacraft_glass_3_display");
    }

    static boolean tablecloth(String id) { return id.endsWith("_tablecloth"); }

    static boolean bed(String id) {
        return id.matches("bed_[0-5]")
                || id.startsWith("ghoulcraft_furniture_canopy_")
                || id.startsWith("ghoulcraft_furniture_bed_iron")
                || id.startsWith("ghoulcraft_furniture_bunkbed_")
                || id.startsWith("ghoulcraft_furniture_logbed_");
    }

    static boolean contains(String id) { return display(id) || tablecloth(id) || bed(id); }
}
