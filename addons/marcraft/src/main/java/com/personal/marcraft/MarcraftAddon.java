package com.personal.marcraft;

import com.personal.mizunocraft.ModelShapeBlock;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

@Mod(MarcraftAddon.MODID)
public final class MarcraftAddon {
    public static final String MODID = "marcraftaddon";
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final List<DeferredHolder<Item, BlockItem>> DISPLAY = new ArrayList<>();

    public MarcraftAddon(IEventBus bus) {
        GeneratedContent.register();
        TABS.register("freshcit", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.marcraftaddon"))
            .icon(() -> DISPLAY.get(0).get().getDefaultInstance())
            .displayItems((parameters, output) -> DISPLAY.forEach(item -> output.accept(item.get())))
            .build());
        BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus); FurnitureRegistration.register(bus);
        bus.addListener(this::setup);
    }
    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(GeneratedContent::registerCatalog);
    }
    static void register(String id, int light, boolean passable) {
        var block = BLOCKS.register(id, () -> {
            var properties = BlockBehaviour.Properties.of().strength(0.5f).noOcclusion()
                .isSuffocating((state, level, pos) -> false)
                .isViewBlocking((state, level, pos) -> false).lightLevel(state -> light);
            if (passable) properties.noCollission();
            return id.startsWith("tray_rack") ? new TrayBlock(MODID + ":" + id, properties)
                : id.contains("_daybed_") ? new DaybedBlock(MODID + ":" + id, properties)
                : new ModelShapeBlock(MODID + ":" + id, properties);
        });
        DISPLAY.add(ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
    }
}
