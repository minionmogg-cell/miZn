package com.personal.hearthwild;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Hearthwild.MOD_ID)
public final class Hearthwild {
    public static final String MOD_ID = "hearthwild";
    public Hearthwild(IEventBus modBus) {
        HearthwildEntities.register(modBus);
        HearthwildItems.register(modBus);
        HearthwildCreative.register(modBus);
        HearthwildSpawnEggs.register(modBus);
    }
}
