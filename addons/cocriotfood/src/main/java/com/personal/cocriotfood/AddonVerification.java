package com.personal.cocriotfood;

import com.personal.mizunocraft.DecorWorkbenchCatalog;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

@EventBusSubscriber(modid = CocriotFoodAddon.MODID)
public final class AddonVerification {
    @SubscribeEvent public static void verify(ServerStartedEvent event) {
        if (!Boolean.getBoolean("cocriotfood.verify")) return;
        var level = event.getServer().overworld();
        int blocks = 0, states = 0;
        for (var id : BuiltInRegistries.BLOCK.keySet()) {
            if (!id.getNamespace().equals(CocriotFoodAddon.MODID)) continue;
            var block = BuiltInRegistries.BLOCK.get(id);
            if (!id.getPath().endsWith("_top")) {
                var entry = DecorWorkbenchCatalog.get(id);
                if (entry == null || entry.stack().isEmpty() || DecorWorkbenchCatalog.recipe(level, id) == null)
                    throw new IllegalStateException("Addon catalog/recipe missing: " + id);
            }
            int count = block.getStateDefinition().getPossibleStates().size();
            if (count != 8 && count != 16)
                throw new IllegalStateException("Unexpected state count " + count + ": " + id);
            for (var state : block.getStateDefinition().getPossibleStates()) {
                if (state.getShape(level, BlockPos.ZERO, CollisionContext.empty()).isEmpty())
                    throw new IllegalStateException("Empty addon selection shape: " + id);
                states++;
            }
            blocks++;
        }
        if (blocks != 46 || states != 400) throw new IllegalStateException("Addon registry incomplete: blocks=" + blocks + " states=" + states);
        org.slf4j.LoggerFactory.getLogger(CocriotFoodAddon.MODID).info("COCRIOTFOOD_VERIFIED: {} blocks, {} states; catalog, recipes and runtime shapes pass", blocks, states);
    }
}
