package com.personal.mizunocraft;

/** Runtime knobs for the decoration workbench. Values are deliberately kept in
 * one place so a future config screen/file can replace them without changing
 * recipe or menu code. */
public final class DecorWorkbenchConfig {
    private DecorWorkbenchConfig() { }
    public static volatile double smallModelMax = 64.0;
    public static volatile double mediumModelMax = 192.0;
    public static volatile boolean leaves = true;
    public static volatile boolean wool = true;
    public static volatile boolean planks = true;
    public static volatile boolean glass = true;
    public static volatile boolean stone = true;
    /** Number of foliage items consumed for a foliage recipe. */
    public static volatile int foliageInputCount = 2;
}
