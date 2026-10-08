package com.personal.marcraft;

import com.personal.mizunocraft.DecorWorkbenchCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber(modid = MarcraftAddon.MODID)
public final class AddonVerification {
    @SubscribeEvent public static void verify(ServerStartedEvent event) {
        if (!Boolean.getBoolean("marcraftaddon.verify")) return;
        var level = event.getServer().overworld();
        int blocks = 0, states = 0;
        for (var id : BuiltInRegistries.BLOCK.keySet()) {
            if (!id.getNamespace().equals(MarcraftAddon.MODID)) continue;
            var block = BuiltInRegistries.BLOCK.get(id);
            var entry = DecorWorkbenchCatalog.get(id);
            if (entry == null || entry.stack().isEmpty() || DecorWorkbenchCatalog.recipe(level, id) == null)
                throw new IllegalStateException("Addon catalog/recipe missing: " + id);
            if (block.getStateDefinition().getPossibleStates().size() != 8)
                throw new IllegalStateException("Wrong state count: " + id);
            for (var state : block.getStateDefinition().getPossibleStates()) {
                if (state.getShape(level, BlockPos.ZERO, CollisionContext.empty()).isEmpty())
                    throw new IllegalStateException("Empty addon selection shape: " + id);
                states++;
            }
            blocks++;
        }
        if (blocks != 59 || states != 472) throw new IllegalStateException("Addon registry incomplete");
        FurnitureVerification.verify(level);
        org.slf4j.LoggerFactory.getLogger(MarcraftAddon.MODID).info("MARCRAFT_VERIFIED: {} blocks, {} states; catalog, recipes and runtime shapes pass", blocks, states);
    }
}
