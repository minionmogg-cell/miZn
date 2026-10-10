package com.personal.cocriotfood;

import com.personal.mizunocraft.ModelShapeBlock;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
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
    private static final DeferredRegister<BlockEntityType<?>> BE_TYPES =
        DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    private static final List<DeferredHolder<Item, BlockItem>> DISPLAY = new ArrayList<>();
    private static final Map<String, double[]> RACK_SHELVES = new ConcurrentHashMap<>();
    private static final Map<String, String> PARTNERS = new ConcurrentHashMap<>();

    /** Block entity type owned by this addon; every rack half is valid in it. */
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<PanRackBlockEntity>> RACK_TYPE =
        BE_TYPES.register("panrack_rack", () -> {
            List<Block> racks = new ArrayList<>();
            for (Block entry : BuiltInRegistries.BLOCK) {
                if (entry instanceof PanRackBlock) racks.add(entry);
            }
            return BlockEntityType.Builder.of(PanRackBlockEntity::new, racks.toArray(new Block[0])).build(null);
        });

    /** Shelf anchor points in unrotated model pixels (x,y,z per shelf). */
    public static void registerRack(String id, double[] points) {
        RACK_SHELVES.put(MODID + ":" + id, points);
    }

    public static double[] rackShelves(String id) {
        return RACK_SHELVES.get(id);
    }

    /** Registers a base/top rack pair; the base places and drops its top. */
    public static void registerPair(String baseId, String topId) {
        PARTNERS.put(MODID + ":" + baseId, MODID + ":" + topId);
        PARTNERS.put(MODID + ":" + topId, MODID + ":" + baseId);
    }

    public static String partnerOf(String id) {
        return PARTNERS.get(id);
    }

    public CocriotFoodAddon(IEventBus bus) {
        GeneratedContent.register();
        TABS.register("cocriotfood", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.cocriotfood"))
            .icon(() -> DISPLAY.get(0).get().getDefaultInstance())
            .displayItems((parameters, output) -> DISPLAY.forEach(item -> output.accept(item.get())))
            .build());
        BLOCKS.register(bus); ITEMS.register(bus); BE_TYPES.register(bus); TABS.register(bus);
        bus.addListener(this::setup);
    }
    private void setup(FMLCommonSetupEvent event) {
        event.enqueueWork(GeneratedContent::registerCatalog);
    }
    static void register(String id, int light) {
        var block = BLOCKS.register(id, () -> new ModelShapeBlock(MODID + ":" + id, properties(light)));
        DISPLAY.add(ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
    }
    /** Item rack base: right-click with any item stores it on a shelf. */
    static void registerFrame(String id, int light) {
        var block = BLOCKS.register(id, () -> new PanRackBlock(MODID + ":" + id, properties(light), false));
        DISPLAY.add(ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties())));
    }
    /** Rack top half: no item form, placed and removed together with the base. */
    static void registerTop(String id, int light) {
        BLOCKS.register(id, () -> new PanRackBlock(MODID + ":" + id, properties(light), true));
    }
    private static BlockBehaviour.Properties properties(int light) {
        return BlockBehaviour.Properties.of().strength(0.5f).noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false)
            .lightLevel(state -> light);
    }
}
