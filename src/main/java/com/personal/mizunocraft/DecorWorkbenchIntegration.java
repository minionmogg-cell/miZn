package com.personal.mizunocraft;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Optional JEI/EMI bridge. It deliberately has no compile-time dependency, so
 * the base mod remains loadable when either viewer is absent. Dedicated servers
 * only perform the cheap class-presence check. */
final class DecorWorkbenchIntegration {
    private static final Logger LOGGER = LoggerFactory.getLogger(MizunoCraft.MODID);
    private DecorWorkbenchIntegration() { }

    static void discover() {
        boolean jei = present("mezz.jei.api.IModPlugin");
        boolean emi = present("dev.emi.emi.api.EmiPlugin");
        if (jei || emi) LOGGER.info("Decor workbench viewer integration: JEI={}, EMI={} (dynamic material groups)", jei, emi);
    }

    private static boolean present(String name) {
        try { Class.forName(name, false, DecorWorkbenchIntegration.class.getClassLoader()); return true; }
        catch (ClassNotFoundException ignored) { return false; }
    }
}
