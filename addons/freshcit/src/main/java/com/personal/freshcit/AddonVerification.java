package com.personal.freshcit;

import com.personal.mizunocraft.DecorWorkbenchCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber(modid = FreshCitAddon.MODID)
public final class AddonVerification {
    @SubscribeEvent public static void verify(ServerStartedEvent event) {
        if (!Boolean.getBoolean("freshcitaddon.verify")) return;
        var level = event.getServer().overworld();
        int blocks = 0, states = 0;
        for (var id : BuiltInRegistries.BLOCK.keySet()) {
            if (!id.getNamespace().equals(FreshCitAddon.MODID)) continue;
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
        if (blocks != 176 || states != 1408) throw new IllegalStateException("Addon registry incomplete");
        CropFrameVerification.verify(level);
        org.slf4j.LoggerFactory.getLogger(FreshCitAddon.MODID).info("FRESHCIT_VERIFIED: {} blocks, {} states; catalog, recipes and runtime shapes pass", blocks, states);
    }
}
