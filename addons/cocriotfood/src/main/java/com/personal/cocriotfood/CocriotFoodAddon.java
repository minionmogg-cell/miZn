package com.personal.cocriotfood;

import com.personal.mizunocraft.ContentFrameBlock;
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

@Mod(CocriotFoodAddon.MODID)
public final class CocriotFoodAddon {
    public static final String MODID = "cocriotfood";
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final List<DeferredHolder<Item, BlockItem>> DISPLAY = new ArrayList<>();

    public CocriotFoodAddon(IEventBus bus) {
        GeneratedContent.register();
        TABS.register("cocriotfood", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cocriotfood"))
            .icon(() -> DISPLAY.get(0).get().getDefaultInstance())
            .displayItems((parameters, output) -> DISPLAY.forEach(item -> output.accept(item.get())))
            .build());
        BLOCKS.register(bus); ITEMS.register(bus); TABS.register(bus);
        bus.addListener(this::setup);
    }
    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(GeneratedContent::registerCatalog);
    }
    static void register(String id, int light) {
        var block = BLOCKS.register(id, () -> new ModelShapeBlock(MODID + ":" + id, properties(light)));
        DISPLAY.add(ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
    }
    /** Content frame: right-click with any item stores it on the rack. */
    static void registerFrame(String id, int light) {
        var block = BLOCKS.register(id, () -> new ContentFrameBlock(MODID + ":" + id, properties(light)));
        DISPLAY.add(ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
    }
    private static BlockBehaviour.Properties properties(int light) {
        return BlockBehaviour.Properties.of().strength(0.5f).noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false)
            .lightLevel(state -> light);
    }
}
