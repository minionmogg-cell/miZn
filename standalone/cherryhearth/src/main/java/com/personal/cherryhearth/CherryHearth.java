package com.personal.cherryhearth;

import com.personal.cherryhearth.registry.CherryBlocks;
import com.personal.cherryhearth.registry.CherryBlockEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CherryHearth.MOD_ID)
public final class CherryHearth {
    public static final String MOD_ID = "cherryhearth";
    public CherryHearth(IEventBus modBus) {
        CherryBlocks.register(modBus);
        CherryBlockEntities.register(modBus);
    }
}
