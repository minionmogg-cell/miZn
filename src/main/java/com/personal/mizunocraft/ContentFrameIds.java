package com.personal.mizunocraft;

final class ContentFrameIds {
    private ContentFrameIds() { }

    static boolean display(String id) {
        return id.equals("hananacraft_glass_1_display")
                || id.equals("hananacraft_glass_2_display")
                || id.equals("hananacraft_glass_3_display");
    }

    static boolean contains(String id) { return display(id); }
}
