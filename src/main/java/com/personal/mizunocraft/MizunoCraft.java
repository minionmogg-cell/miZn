package com.personal.mizunocraft;

import java.util.function.Supplier;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(MizunoCraft.MODID)
public final class MizunoCraft {
    public static final String MODID = "mizunocraft";
    private static final Logger LOGGER = LoggerFactory.getLogger(MODID);
    private static final String VERSION = "1.4.2";
    private static final long REGISTRATION_START = System.nanoTime();
    private static final RegistryTimer BLOCK_TIMER = new RegistryTimer("blocks", 2227);
    private static final RegistryTimer ITEM_TIMER = new RegistryTimer("items", 2228);
    private static final RegistryTimer TAB_TIMER = new RegistryTimer("creative tabs", 5);
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final Item.Properties SHARED_ITEM_PROPS = new Item.Properties();
    public static final BlockBehaviour.Properties SHARED_BLOCK_PROPS = BlockBehaviour.Properties.of().noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false);
    public static final DeferredItem<RotationKeyItem> ROTATION_KEY = registerItem("rotation_key", () -> new RotationKeyItem(new Item.Properties()));
    public static final DeferredBlock<DecorWorkbenchBlock> DECOR_WORKBENCH = registerBlock("decor_workbench",
            () -> new DecorWorkbenchBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.CRAFTING_TABLE)
                    .strength(2.5f).noOcclusion()));
    public static final DeferredItem<BlockItem> DECOR_WORKBENCH_ITEM = registerItem("decor_workbench",
            () -> new BlockItem(DECOR_WORKBENCH.get(), new Item.Properties()));
    public static final DeferredBlock<Block> ACACIA_FENCE_0 = registerBlock("acacia_fence_0", () -> new ModelShapeBlock("acacia_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_FENCE_1 = registerBlock("acacia_fence_1", () -> new ModelShapeBlock("acacia_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_ARMORER = registerBlock("acacia_sign_armorer", () -> new ModelShapeBlock("acacia_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BAKERY = registerBlock("acacia_sign_bakery", () -> new ModelShapeBlock("acacia_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BAR = registerBlock("acacia_sign_bar", () -> new ModelShapeBlock("acacia_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BLACKSMITH = registerBlock("acacia_sign_blacksmith", () -> new ModelShapeBlock("acacia_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BUTCHER = registerBlock("acacia_sign_butcher", () -> new ModelShapeBlock("acacia_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_CLERIC = registerBlock("acacia_sign_cleric", () -> new ModelShapeBlock("acacia_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_COFFEE = registerBlock("acacia_sign_coffee", () -> new ModelShapeBlock("acacia_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_ENCHANT = registerBlock("acacia_sign_enchant", () -> new ModelShapeBlock("acacia_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FARMER = registerBlock("acacia_sign_farmer", () -> new ModelShapeBlock("acacia_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FISHERMAN = registerBlock("acacia_sign_fisherman", () -> new ModelShapeBlock("acacia_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FLETCHER = registerBlock("acacia_sign_fletcher", () -> new ModelShapeBlock("acacia_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_INN = registerBlock("acacia_sign_inn", () -> new ModelShapeBlock("acacia_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_LIBRARY = registerBlock("acacia_sign_library", () -> new ModelShapeBlock("acacia_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_MAP = registerBlock("acacia_sign_map", () -> new ModelShapeBlock("acacia_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_OPEN = registerBlock("acacia_sign_open", () -> new ModelShapeBlock("acacia_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_POTION = registerBlock("acacia_sign_potion", () -> new ModelShapeBlock("acacia_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_SHEPHERD = registerBlock("acacia_sign_shepherd", () -> new ModelShapeBlock("acacia_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_SHOP = registerBlock("acacia_sign_shop", () -> new ModelShapeBlock("acacia_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_STONEMASON = registerBlock("acacia_sign_stonemason", () -> new ModelShapeBlock("acacia_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TANNERY = registerBlock("acacia_sign_tannery", () -> new ModelShapeBlock("acacia_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TAVERN = registerBlock("acacia_sign_tavern", () -> new ModelShapeBlock("acacia_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TOOLSMITH = registerBlock("acacia_sign_toolsmith", () -> new ModelShapeBlock("acacia_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_WEAPONSMITH = registerBlock("acacia_sign_weaponsmith", () -> new ModelShapeBlock("acacia_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_WELCOME = registerBlock("acacia_sign_welcome", () -> new ModelShapeBlock("acacia_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_XP_FARM = registerBlock("acacia_sign_xp_farm", () -> new ModelShapeBlock("acacia_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_TRAPDOOR_0 = registerBlock("acacia_trapdoor_0", () -> new ModelShapeBlock("acacia_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ALLIUM_0 = registerBlock("allium_0", () -> new AttachmentGeometryBlock("allium_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> APPLE_0 = registerBlock("apple_0", () -> new SmallModelShapeBlock("apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0 = registerBlock("azure_bluet_0", () -> new AttachmentGeometryBlock("azure_bluet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0_TOP = registerBlock("azure_bluet_0_top", () -> new AttachmentGeometryBlock("azure_bluet_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0_WALL = registerBlock("azure_bluet_0_wall", () -> new AttachmentGeometryBlock("azure_bluet_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BAKED_POTATO_0 = registerBlock("baked_potato_0", () -> new SmallModelShapeBlock("baked_potato_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BAMBOO_0 = registerBlock("bamboo_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0 = registerBlock("barrel_0", () -> new AttachmentGeometryBlock("barrel_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0A = registerBlock("barrel_0a", () -> new AttachmentGeometryBlock("barrel_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0B = registerBlock("barrel_0b", () -> new AttachmentGeometryBlock("barrel_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0C = registerBlock("barrel_0c", () -> new AttachmentGeometryBlock("barrel_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0D = registerBlock("barrel_0d", () -> new AttachmentGeometryBlock("barrel_0d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1 = registerBlock("barrel_1", () -> new AttachmentGeometryBlock("barrel_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1A = registerBlock("barrel_1a", () -> new AttachmentGeometryBlock("barrel_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1B = registerBlock("barrel_1b", () -> new AttachmentGeometryBlock("barrel_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1C = registerBlock("barrel_1c", () -> new AttachmentGeometryBlock("barrel_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1D = registerBlock("barrel_1d", () -> new AttachmentGeometryBlock("barrel_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_2 = registerBlock("barrel_2", () -> new AttachmentGeometryBlock("barrel_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_0 = registerBlock("bed_0", () -> new ContentFrameBlock("bed_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_1 = registerBlock("bed_1", () -> new ContentFrameBlock("bed_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_2 = registerBlock("bed_2", () -> new ContentFrameBlock("bed_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_3 = registerBlock("bed_3", () -> new ContentFrameBlock("bed_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_4 = registerBlock("bed_4", () -> new ContentFrameBlock("bed_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_5 = registerBlock("bed_5", () -> new ContentFrameBlock("bed_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_0 = registerBlock("beetroot_0", () -> new SmallModelShapeBlock("beetroot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_1 = registerBlock("beetroot_1", () -> new SmallModelShapeBlock("beetroot_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_1_TOP = registerBlock("beetroot_1_top", () -> new SmallModelShapeBlock("beetroot_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_2 = registerBlock("beetroot_2", () -> new SmallModelShapeBlock("beetroot_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_SEEDS_0 = registerBlock("beetroot_seeds_0", () -> new SmallModelShapeBlock("beetroot_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_SOUP_0 = registerBlock("beetroot_soup_0", () -> new SmallModelShapeBlock("beetroot_soup_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_FENCE_0 = registerBlock("birch_fence_0", () -> new ModelShapeBlock("birch_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_FENCE_1 = registerBlock("birch_fence_1", () -> new ModelShapeBlock("birch_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_0 = registerBlock("birch_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_1 = registerBlock("birch_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_2 = registerBlock("birch_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_2A = registerBlock("birch_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_0 = registerBlock("birch_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_1 = registerBlock("birch_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_2 = registerBlock("birch_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_3 = registerBlock("birch_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_4 = registerBlock("birch_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_5 = registerBlock("birch_sapling_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_6 = registerBlock("birch_sapling_6", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_7 = registerBlock("birch_sapling_7", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_8 = registerBlock("birch_sapling_8", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SIGN_ARMORER = registerBlock("birch_sign_armorer", () -> new ModelShapeBlock("birch_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BAKERY = registerBlock("birch_sign_bakery", () -> new ModelShapeBlock("birch_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BAR = registerBlock("birch_sign_bar", () -> new ModelShapeBlock("birch_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BLACKSMITH = registerBlock("birch_sign_blacksmith", () -> new ModelShapeBlock("birch_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BUTCHER = registerBlock("birch_sign_butcher", () -> new ModelShapeBlock("birch_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_CLERIC = registerBlock("birch_sign_cleric", () -> new ModelShapeBlock("birch_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_COFFEE = registerBlock("birch_sign_coffee", () -> new ModelShapeBlock("birch_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_ENCHANT = registerBlock("birch_sign_enchant", () -> new ModelShapeBlock("birch_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FARMER = registerBlock("birch_sign_farmer", () -> new ModelShapeBlock("birch_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FISHERMAN = registerBlock("birch_sign_fisherman", () -> new ModelShapeBlock("birch_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FLETCHER = registerBlock("birch_sign_fletcher", () -> new ModelShapeBlock("birch_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_INN = registerBlock("birch_sign_inn", () -> new ModelShapeBlock("birch_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_LIBRARY = registerBlock("birch_sign_library", () -> new ModelShapeBlock("birch_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_MAP = registerBlock("birch_sign_map", () -> new ModelShapeBlock("birch_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_OPEN = registerBlock("birch_sign_open", () -> new ModelShapeBlock("birch_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_POTION = registerBlock("birch_sign_potion", () -> new ModelShapeBlock("birch_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_SHEPHERD = registerBlock("birch_sign_shepherd", () -> new ModelShapeBlock("birch_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_SHOP = registerBlock("birch_sign_shop", () -> new ModelShapeBlock("birch_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_STONEMASON = registerBlock("birch_sign_stonemason", () -> new ModelShapeBlock("birch_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TANNERY = registerBlock("birch_sign_tannery", () -> new ModelShapeBlock("birch_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TAVERN = registerBlock("birch_sign_tavern", () -> new ModelShapeBlock("birch_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TOOLSMITH = registerBlock("birch_sign_toolsmith", () -> new ModelShapeBlock("birch_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_WEAPONSMITH = registerBlock("birch_sign_weaponsmith", () -> new ModelShapeBlock("birch_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_WELCOME = registerBlock("birch_sign_welcome", () -> new ModelShapeBlock("birch_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_XP_FARM = registerBlock("birch_sign_xp_farm", () -> new ModelShapeBlock("birch_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_0 = registerBlock("birch_trapdoor_0", () -> new ModelShapeBlock("birch_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_1 = registerBlock("birch_trapdoor_1", () -> new ModelShapeBlock("birch_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_2 = registerBlock("birch_trapdoor_2", () -> new ModelShapeBlock("birch_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_CARPET_0 = registerBlock("black_carpet_0", () -> new ModelShapeBlock("black_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_CARPET_0A = registerBlock("black_carpet_0a", () -> new ModelShapeBlock("black_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_WOOL_0 = registerBlock("black_wool_0", () -> new ModelShapeBlock("black_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLAZE_POWDER_0 = registerBlock("blaze_powder_0", () -> new ModelShapeBlock("blaze_powder_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_CARPET_0 = registerBlock("blue_carpet_0", () -> new ModelShapeBlock("blue_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_CARPET_0A = registerBlock("blue_carpet_0a", () -> new ModelShapeBlock("blue_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0 = registerBlock("blue_orchid_0", () -> new AttachmentGeometryBlock("blue_orchid_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0_TOP = registerBlock("blue_orchid_0_top", () -> new AttachmentGeometryBlock("blue_orchid_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0_WALL = registerBlock("blue_orchid_0_wall", () -> new AttachmentGeometryBlock("blue_orchid_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_1 = registerBlock("blue_orchid_1", () -> new AttachmentGeometryBlock("blue_orchid_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_WOOL_0 = registerBlock("blue_wool_0", () -> new ModelShapeBlock("blue_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_0 = registerBlock("bone_0", () -> new ModelShapeBlock("bone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_1 = registerBlock("bone_1", () -> new ModelShapeBlock("bone_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_1A = registerBlock("bone_1a", () -> new ModelShapeBlock("bone_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_2 = registerBlock("bone_2", () -> new ModelShapeBlock("bone_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_0 = registerBlock("book_0", () -> new SmallModelShapeBlock("book_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_0A = registerBlock("book_0a", () -> new SmallModelShapeBlock("book_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_1 = registerBlock("book_1", () -> new SmallModelShapeBlock("book_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_10 = registerBlock("book_10", () -> new SmallModelShapeBlock("book_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_11 = registerBlock("book_11", () -> new SmallModelShapeBlock("book_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_12 = registerBlock("book_12", () -> new SmallModelShapeBlock("book_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_13 = registerBlock("book_13", () -> new SmallModelShapeBlock("book_13", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_1A = registerBlock("book_1a", () -> new SmallModelShapeBlock("book_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_2 = registerBlock("book_2", () -> new SmallModelShapeBlock("book_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_2A = registerBlock("book_2a", () -> new SmallModelShapeBlock("book_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_3 = registerBlock("book_3", () -> new SmallModelShapeBlock("book_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_3A = registerBlock("book_3a", () -> new SmallModelShapeBlock("book_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_4 = registerBlock("book_4", () -> new SmallModelShapeBlock("book_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_4A = registerBlock("book_4a", () -> new SmallModelShapeBlock("book_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_5 = registerBlock("book_5", () -> new SmallModelShapeBlock("book_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_5A = registerBlock("book_5a", () -> new SmallModelShapeBlock("book_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_6 = registerBlock("book_6", () -> new SmallModelShapeBlock("book_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_6A = registerBlock("book_6a", () -> new SmallModelShapeBlock("book_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_7 = registerBlock("book_7", () -> new SmallModelShapeBlock("book_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_8 = registerBlock("book_8", () -> new SmallModelShapeBlock("book_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_9 = registerBlock("book_9", () -> new SmallModelShapeBlock("book_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_0 = registerBlock("book_and_quill_0", () -> new SmallModelShapeBlock("book_and_quill_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_1 = registerBlock("book_and_quill_1", () -> new SmallModelShapeBlock("book_and_quill_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_2 = registerBlock("book_and_quill_2", () -> new SmallModelShapeBlock("book_and_quill_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_3 = registerBlock("book_and_quill_3", () -> new SmallModelShapeBlock("book_and_quill_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_4 = registerBlock("book_and_quill_4", () -> new SmallModelShapeBlock("book_and_quill_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_0 = registerBlock("bowl_0", () -> new SmallModelShapeBlock("bowl_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_1 = registerBlock("bowl_1", () -> new SmallModelShapeBlock("bowl_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_2 = registerBlock("bowl_2", () -> new SmallModelShapeBlock("bowl_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_2A = registerBlock("bowl_2a", () -> new SmallModelShapeBlock("bowl_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_3 = registerBlock("bowl_3", () -> new SmallModelShapeBlock("bowl_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_3A = registerBlock("bowl_3a", () -> new SmallModelShapeBlock("bowl_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4 = registerBlock("bowl_4", () -> new SmallModelShapeBlock("bowl_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4_WALL = registerBlock("bowl_4_wall", () -> new SmallModelShapeBlock("bowl_4_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4A = registerBlock("bowl_4a", () -> new SmallModelShapeBlock("bowl_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4A_WALL = registerBlock("bowl_4a_wall", () -> new SmallModelShapeBlock("bowl_4a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4B = registerBlock("bowl_4b", () -> new SmallModelShapeBlock("bowl_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4B_WALL = registerBlock("bowl_4b_wall", () -> new SmallModelShapeBlock("bowl_4b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5 = registerBlock("bowl_5", () -> new SmallModelShapeBlock("bowl_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5A = registerBlock("bowl_5a", () -> new SmallModelShapeBlock("bowl_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5B = registerBlock("bowl_5b", () -> new SmallModelShapeBlock("bowl_5b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5C = registerBlock("bowl_5c", () -> new SmallModelShapeBlock("bowl_5c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_6 = registerBlock("bowl_6", () -> new SmallModelShapeBlock("bowl_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_7 = registerBlock("bowl_7", () -> new SmallModelShapeBlock("bowl_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_0 = registerBlock("bread_0", () -> new SmallModelShapeBlock("bread_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_1 = registerBlock("bread_1", () -> new SmallModelShapeBlock("bread_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_2 = registerBlock("bread_2", () -> new SmallModelShapeBlock("bread_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_3 = registerBlock("bread_3", () -> new SmallModelShapeBlock("bread_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_4 = registerBlock("bread_4", () -> new SmallModelShapeBlock("bread_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_5 = registerBlock("bread_5", () -> new SmallModelShapeBlock("bread_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_6 = registerBlock("bread_6", () -> new SmallModelShapeBlock("bread_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_6A = registerBlock("bread_6a", () -> new SmallModelShapeBlock("bread_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BRICK_0 = registerBlock("brick_0", () -> new ModelShapeBlock("brick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_CARPET_0 = registerBlock("brown_carpet_0", () -> new ModelShapeBlock("brown_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_CARPET_0A = registerBlock("brown_carpet_0a", () -> new ModelShapeBlock("brown_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_WOOL_0 = registerBlock("brown_wool_0", () -> new ModelShapeBlock("brown_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_0 = registerBlock("bucket_0", () -> new SmallModelShapeBlock("bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_1 = registerBlock("bucket_1", () -> new SmallModelShapeBlock("bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_2 = registerBlock("bucket_2", () -> new SmallModelShapeBlock("bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_3 = registerBlock("bucket_3", () -> new SmallModelShapeBlock("bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_COD_0 = registerBlock("bucket_of_cod_0", () -> new SmallModelShapeBlock("bucket_of_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_PUFFERFISH_0 = registerBlock("bucket_of_pufferfish_0", () -> new SmallModelShapeBlock("bucket_of_pufferfish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_SALMON_0 = registerBlock("bucket_of_salmon_0", () -> new SmallModelShapeBlock("bucket_of_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_TROPICAL_FISH_0 = registerBlock("bucket_of_tropical_fish_0", () -> new SmallModelShapeBlock("bucket_of_tropical_fish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_TROPICAL_FISH_1 = registerBlock("bucket_of_tropical_fish_1", () -> new SmallModelShapeBlock("bucket_of_tropical_fish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_0 = registerBlock("cactus_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_1 = registerBlock("cactus_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_2 = registerBlock("cactus_2", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0 = registerBlock("cake_0", () -> new SmallModelShapeBlock("cake_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0A = registerBlock("cake_0a", () -> new SmallModelShapeBlock("cake_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0B = registerBlock("cake_0b", () -> new SmallModelShapeBlock("cake_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_1 = registerBlock("cake_1", () -> new SmallModelShapeBlock("cake_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_2 = registerBlock("cake_2", () -> new SmallModelShapeBlock("cake_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_0 = registerBlock("carrot_0", () -> new SmallModelShapeBlock("carrot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_1 = registerBlock("carrot_1", () -> new SmallModelShapeBlock("carrot_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_1_TOP = registerBlock("carrot_1_top", () -> new SmallModelShapeBlock("carrot_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_2 = registerBlock("carrot_2", () -> new SmallModelShapeBlock("carrot_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_0 = registerBlock("cartography_table_0", () -> new ModelShapeBlock("cartography_table_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_0A = registerBlock("cartography_table_0a", () -> new ModelShapeBlock("cartography_table_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_1 = registerBlock("cartography_table_1", () -> new ModelShapeBlock("cartography_table_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_1A = registerBlock("cartography_table_1a", () -> new ModelShapeBlock("cartography_table_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_2 = registerBlock("cartography_table_2", () -> new ModelShapeBlock("cartography_table_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_0 = registerBlock("cauldron_0", () -> new ModelShapeBlock("cauldron_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_0A = registerBlock("cauldron_0a", () -> new ModelShapeBlock("cauldron_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_1 = registerBlock("cauldron_1", () -> new ModelShapeBlock("cauldron_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_1A = registerBlock("cauldron_1a", () -> new ModelShapeBlock("cauldron_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_2 = registerBlock("cauldron_2", () -> new ModelShapeBlock("cauldron_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_3 = registerBlock("cauldron_3", () -> new ModelShapeBlock("cauldron_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4 = registerBlock("cauldron_4", () -> new ModelShapeBlock("cauldron_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4A = registerBlock("cauldron_4a", () -> new ModelShapeBlock("cauldron_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4B = registerBlock("cauldron_4b", () -> new ModelShapeBlock("cauldron_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4C = registerBlock("cauldron_4c", () -> new ModelShapeBlock("cauldron_4c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4D = registerBlock("cauldron_4d", () -> new ModelShapeBlock("cauldron_4d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_5 = registerBlock("cauldron_5", () -> new ModelShapeBlock("cauldron_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_6 = registerBlock("cauldron_6", () -> new ModelShapeBlock("cauldron_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_0 = registerBlock("chest_0", () -> new ModelShapeBlock("chest_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_1 = registerBlock("chest_1", () -> new ModelShapeBlock("chest_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_2 = registerBlock("chest_2", () -> new ModelShapeBlock("chest_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_2A = registerBlock("chest_2a", () -> new ModelShapeBlock("chest_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_3 = registerBlock("chest_3", () -> new ModelShapeBlock("chest_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_4 = registerBlock("chest_4", () -> new ModelShapeBlock("chest_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0 = registerBlock("clock_0", () -> new ModelShapeBlock("clock_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0A = registerBlock("clock_0a", () -> new ModelShapeBlock("clock_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0B = registerBlock("clock_0b", () -> new ModelShapeBlock("clock_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0C = registerBlock("clock_0c", () -> new ModelShapeBlock("clock_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1 = registerBlock("clock_1", () -> new ModelShapeBlock("clock_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1A = registerBlock("clock_1a", () -> new ModelShapeBlock("clock_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1B = registerBlock("clock_1b", () -> new ModelShapeBlock("clock_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1C = registerBlock("clock_1c", () -> new ModelShapeBlock("clock_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COCOA_BEANS_0 = registerBlock("cocoa_beans_0", () -> new ModelShapeBlock("cocoa_beans_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_CHICKEN_0 = registerBlock("cooked_chicken_0", () -> new ModelShapeBlock("cooked_chicken_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_COD_0 = registerBlock("cooked_cod_0", () -> new ModelShapeBlock("cooked_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_MUTTON_0 = registerBlock("cooked_mutton_0", () -> new ModelShapeBlock("cooked_mutton_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_PORKCHOP_0 = registerBlock("cooked_porkchop_0", () -> new ModelShapeBlock("cooked_porkchop_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_RABBIT_0 = registerBlock("cooked_rabbit_0", () -> new ModelShapeBlock("cooked_rabbit_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_SALMON_0 = registerBlock("cooked_salmon_0", () -> new ModelShapeBlock("cooked_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_0 = registerBlock("cookie_0", () -> new SmallModelShapeBlock("cookie_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_1 = registerBlock("cookie_1", () -> new SmallModelShapeBlock("cookie_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_2 = registerBlock("cookie_2", () -> new SmallModelShapeBlock("cookie_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_3 = registerBlock("cookie_3", () -> new SmallModelShapeBlock("cookie_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CORNFLOWER_0 = registerBlock("cornflower_0", () -> new AttachmentGeometryBlock("cornflower_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CORNFLOWER_0_TOP = registerBlock("cornflower_0_top", () -> new AttachmentGeometryBlock("cornflower_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CORNFLOWER_0_WALL = registerBlock("cornflower_0_wall", () -> new AttachmentGeometryBlock("cornflower_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_0 = registerBlock("crafting_table_0", () -> new ModelShapeBlock("crafting_table_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_0A = registerBlock("crafting_table_0a", () -> new ModelShapeBlock("crafting_table_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_1 = registerBlock("crafting_table_1", () -> new ModelShapeBlock("crafting_table_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_1A = registerBlock("crafting_table_1a", () -> new ModelShapeBlock("crafting_table_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_2 = registerBlock("crafting_table_2", () -> new ModelShapeBlock("crafting_table_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_2A = registerBlock("crafting_table_2a", () -> new ModelShapeBlock("crafting_table_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_3 = registerBlock("crafting_table_3", () -> new ModelShapeBlock("crafting_table_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_3A = registerBlock("crafting_table_3a", () -> new ModelShapeBlock("crafting_table_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_4 = registerBlock("crafting_table_4", () -> new ModelShapeBlock("crafting_table_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_4A = registerBlock("crafting_table_4a", () -> new ModelShapeBlock("crafting_table_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_5 = registerBlock("crafting_table_5", () -> new ModelShapeBlock("crafting_table_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_5A = registerBlock("crafting_table_5a", () -> new ModelShapeBlock("crafting_table_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_6 = registerBlock("crafting_table_6", () -> new ModelShapeBlock("crafting_table_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_6A = registerBlock("crafting_table_6a", () -> new ModelShapeBlock("crafting_table_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_7 = registerBlock("crafting_table_7", () -> new ModelShapeBlock("crafting_table_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_7A = registerBlock("crafting_table_7a", () -> new ModelShapeBlock("crafting_table_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_0 = registerBlock("creeper_head_0", () -> new ModelShapeBlock("creeper_head_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_1 = registerBlock("creeper_head_1", () -> new ModelShapeBlock("creeper_head_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_2 = registerBlock("creeper_head_2", () -> new ModelShapeBlock("creeper_head_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_CARPET_0 = registerBlock("cyan_carpet_0", () -> new ModelShapeBlock("cyan_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_CARPET_0A = registerBlock("cyan_carpet_0a", () -> new ModelShapeBlock("cyan_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_WOOL_0 = registerBlock("cyan_wool_0", () -> new ModelShapeBlock("cyan_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0 = registerBlock("dandelion_0", () -> new AttachmentGeometryBlock("dandelion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0_TOP = registerBlock("dandelion_0_top", () -> new AttachmentGeometryBlock("dandelion_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0_WALL = registerBlock("dandelion_0_wall", () -> new AttachmentGeometryBlock("dandelion_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_1 = registerBlock("dandelion_1", () -> new AttachmentGeometryBlock("dandelion_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_2 = registerBlock("dandelion_2", () -> new AttachmentGeometryBlock("dandelion_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_FENCE_0 = registerBlock("dark_oak_fence_0", () -> new ModelShapeBlock("dark_oak_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_FENCE_1 = registerBlock("dark_oak_fence_1", () -> new ModelShapeBlock("dark_oak_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_ARMORER = registerBlock("dark_oak_sign_armorer", () -> new ModelShapeBlock("dark_oak_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BAKERY = registerBlock("dark_oak_sign_bakery", () -> new ModelShapeBlock("dark_oak_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BAR = registerBlock("dark_oak_sign_bar", () -> new ModelShapeBlock("dark_oak_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BLACKSMITH = registerBlock("dark_oak_sign_blacksmith", () -> new ModelShapeBlock("dark_oak_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BUTCHER = registerBlock("dark_oak_sign_butcher", () -> new ModelShapeBlock("dark_oak_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_CLERIC = registerBlock("dark_oak_sign_cleric", () -> new ModelShapeBlock("dark_oak_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_COFFEE = registerBlock("dark_oak_sign_coffee", () -> new ModelShapeBlock("dark_oak_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_ENCHANT = registerBlock("dark_oak_sign_enchant", () -> new ModelShapeBlock("dark_oak_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FARMER = registerBlock("dark_oak_sign_farmer", () -> new ModelShapeBlock("dark_oak_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FISHERMAN = registerBlock("dark_oak_sign_fisherman", () -> new ModelShapeBlock("dark_oak_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FLETCHER = registerBlock("dark_oak_sign_fletcher", () -> new ModelShapeBlock("dark_oak_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_INN = registerBlock("dark_oak_sign_inn", () -> new ModelShapeBlock("dark_oak_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_LIBRARY = registerBlock("dark_oak_sign_library", () -> new ModelShapeBlock("dark_oak_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_MAP = registerBlock("dark_oak_sign_map", () -> new ModelShapeBlock("dark_oak_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_OPEN = registerBlock("dark_oak_sign_open", () -> new ModelShapeBlock("dark_oak_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_POTION = registerBlock("dark_oak_sign_potion", () -> new ModelShapeBlock("dark_oak_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_SHEPHERD = registerBlock("dark_oak_sign_shepherd", () -> new ModelShapeBlock("dark_oak_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_SHOP = registerBlock("dark_oak_sign_shop", () -> new ModelShapeBlock("dark_oak_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_STONEMASON = registerBlock("dark_oak_sign_stonemason", () -> new ModelShapeBlock("dark_oak_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TANNERY = registerBlock("dark_oak_sign_tannery", () -> new ModelShapeBlock("dark_oak_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TAVERN = registerBlock("dark_oak_sign_tavern", () -> new ModelShapeBlock("dark_oak_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TOOLSMITH = registerBlock("dark_oak_sign_toolsmith", () -> new ModelShapeBlock("dark_oak_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_WEAPONSMITH = registerBlock("dark_oak_sign_weaponsmith", () -> new ModelShapeBlock("dark_oak_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_WELCOME = registerBlock("dark_oak_sign_welcome", () -> new ModelShapeBlock("dark_oak_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_XP_FARM = registerBlock("dark_oak_sign_xp_farm", () -> new ModelShapeBlock("dark_oak_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> EGG_1 = registerBlock("egg_1", () -> new SmallModelShapeBlock("egg_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_0 = registerBlock("enchanted_book_0", () -> new SmallModelShapeBlock("enchanted_book_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_1 = registerBlock("enchanted_book_1", () -> new SmallModelShapeBlock("enchanted_book_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_2 = registerBlock("enchanted_book_2", () -> new SmallModelShapeBlock("enchanted_book_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_GOLDEN_APPLE_0 = registerBlock("enchanted_golden_apple_0", () -> new SmallModelShapeBlock("enchanted_golden_apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> FERN_0 = registerBlock("fern_0", () -> new AttachmentGeometryBlock("fern_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_0_TOP = registerBlock("fern_0_top", () -> new AttachmentGeometryBlock("fern_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_0_WALL = registerBlock("fern_0_wall", () -> new AttachmentGeometryBlock("fern_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_1 = registerBlock("fern_1", () -> new AttachmentGeometryBlock("fern_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_2 = registerBlock("fern_2", () -> new AttachmentGeometryBlock("fern_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_3 = registerBlock("fern_3", () -> new AttachmentGeometryBlock("fern_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_4 = registerBlock("fern_4", () -> new AttachmentGeometryBlock("fern_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0 = registerBlock("flower_pot_0", () -> new AttachmentGeometryBlock("flower_pot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0A = registerBlock("flower_pot_0a", () -> new AttachmentGeometryBlock("flower_pot_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0B = registerBlock("flower_pot_0b", () -> new AttachmentGeometryBlock("flower_pot_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_1 = registerBlock("flower_pot_1", () -> new AttachmentGeometryBlock("flower_pot_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_0 = registerBlock("glass_bottle_0", () -> new SmallModelShapeBlock("glass_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_1 = registerBlock("glass_bottle_1", () -> new SmallModelShapeBlock("glass_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_10 = registerBlock("glass_bottle_10", () -> new SmallModelShapeBlock("glass_bottle_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_11 = registerBlock("glass_bottle_11", () -> new SmallModelShapeBlock("glass_bottle_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_12 = registerBlock("glass_bottle_12", () -> new SmallModelShapeBlock("glass_bottle_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_1A = registerBlock("glass_bottle_1a", () -> new SmallModelShapeBlock("glass_bottle_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_2 = registerBlock("glass_bottle_2", () -> new SmallModelShapeBlock("glass_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_2A = registerBlock("glass_bottle_2a", () -> new SmallModelShapeBlock("glass_bottle_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_3 = registerBlock("glass_bottle_3", () -> new SmallModelShapeBlock("glass_bottle_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_4 = registerBlock("glass_bottle_4", () -> new SmallModelShapeBlock("glass_bottle_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_5 = registerBlock("glass_bottle_5", () -> new SmallModelShapeBlock("glass_bottle_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_6 = registerBlock("glass_bottle_6", () -> new SmallModelShapeBlock("glass_bottle_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_7 = registerBlock("glass_bottle_7", () -> new SmallModelShapeBlock("glass_bottle_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_8 = registerBlock("glass_bottle_8", () -> new SmallModelShapeBlock("glass_bottle_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_9 = registerBlock("glass_bottle_9", () -> new SmallModelShapeBlock("glass_bottle_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLISTERING_MELON_SLICE_0 = registerBlock("glistering_melon_slice_0", () -> new ModelShapeBlock("glistering_melon_slice_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_0 = registerBlock("glow_berries_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_1 = registerBlock("glow_berries_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_1_TOP = registerBlock("glow_berries_1_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOWSTONE_0 = registerBlock("glowstone_0", () -> new ModelShapeBlock("glowstone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOWSTONE_DUST_0 = registerBlock("glowstone_dust_0", () -> new ModelShapeBlock("glowstone_dust_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_BLOCK_0 = registerBlock("gold_block_0", () -> new ModelShapeBlock("gold_block_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_BLOCK_1 = registerBlock("gold_block_1", () -> new ModelShapeBlock("gold_block_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_INGOT_0 = registerBlock("gold_ingot_0", () -> new ModelShapeBlock("gold_ingot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLDEN_APPLE_0 = registerBlock("golden_apple_0", () -> new SmallModelShapeBlock("golden_apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLDEN_CARROT_0 = registerBlock("golden_carrot_0", () -> new SmallModelShapeBlock("golden_carrot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRASS_0 = registerBlock("grass_0", () -> new AttachmentGeometryBlock("grass_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_0_TOP = registerBlock("grass_0_top", () -> new AttachmentGeometryBlock("grass_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_0_WALL = registerBlock("grass_0_wall", () -> new AttachmentGeometryBlock("grass_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_1 = registerBlock("grass_1", () -> new AttachmentGeometryBlock("grass_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_2 = registerBlock("grass_2", () -> new AttachmentGeometryBlock("grass_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_3 = registerBlock("grass_3", () -> new AttachmentGeometryBlock("grass_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_4 = registerBlock("grass_4", () -> new AttachmentGeometryBlock("grass_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_5 = registerBlock("grass_5", () -> new AttachmentGeometryBlock("grass_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_6 = registerBlock("grass_6", () -> new AttachmentGeometryBlock("grass_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRAY_CARPET_0 = registerBlock("gray_carpet_0", () -> new ModelShapeBlock("gray_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRAY_CARPET_0A = registerBlock("gray_carpet_0a", () -> new ModelShapeBlock("gray_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRAY_WOOL_0 = registerBlock("gray_wool_0", () -> new ModelShapeBlock("gray_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_CARPET_0 = registerBlock("green_carpet_0", () -> new ModelShapeBlock("green_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_CARPET_0A = registerBlock("green_carpet_0a", () -> new ModelShapeBlock("green_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_WOOL_0 = registerBlock("green_wool_0", () -> new ModelShapeBlock("green_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GUNPOWDER_0 = registerBlock("gunpowder_0", () -> new ModelShapeBlock("gunpowder_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HEAVY_WEIGHTED_PRESSURE_PLATE_0 = registerBlock("heavy_weighted_pressure_plate_0", () -> new SmallModelShapeBlock("heavy_weighted_pressure_plate_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_0 = registerBlock("honey_bottle_0", () -> new SmallModelShapeBlock("honey_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_1 = registerBlock("honey_bottle_1", () -> new SmallModelShapeBlock("honey_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_2 = registerBlock("honey_bottle_2", () -> new SmallModelShapeBlock("honey_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_BARS_0 = registerBlock("iron_bars_0", () -> new ModelShapeBlock("iron_bars_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_BARS_1 = registerBlock("iron_bars_1", () -> new ModelShapeBlock("iron_bars_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_INGOT_0 = registerBlock("iron_ingot_0", () -> new ModelShapeBlock("iron_ingot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_0 = registerBlock("item_frame_0", () -> new ModelShapeBlock("item_frame_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_1 = registerBlock("item_frame_1", () -> new ModelShapeBlock("item_frame_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_1A = registerBlock("item_frame_1a", () -> new ModelShapeBlock("item_frame_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_FENCE_0 = registerBlock("jungle_fence_0", () -> new ModelShapeBlock("jungle_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_FENCE_1 = registerBlock("jungle_fence_1", () -> new ModelShapeBlock("jungle_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> JUNGLE_LEAVES_0 = registerBlock("jungle_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> JUNGLE_LEAVES_1 = registerBlock("jungle_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_0 = registerBlock("jungle_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_1 = registerBlock("jungle_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_2 = registerBlock("jungle_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_3 = registerBlock("jungle_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_4 = registerBlock("jungle_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_ARMORER = registerBlock("jungle_sign_armorer", () -> new ModelShapeBlock("jungle_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BAKERY = registerBlock("jungle_sign_bakery", () -> new ModelShapeBlock("jungle_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BAR = registerBlock("jungle_sign_bar", () -> new ModelShapeBlock("jungle_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BLACKSMITH = registerBlock("jungle_sign_blacksmith", () -> new ModelShapeBlock("jungle_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BUTCHER = registerBlock("jungle_sign_butcher", () -> new ModelShapeBlock("jungle_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_CLERIC = registerBlock("jungle_sign_cleric", () -> new ModelShapeBlock("jungle_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_COFFEE = registerBlock("jungle_sign_coffee", () -> new ModelShapeBlock("jungle_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_ENCHANT = registerBlock("jungle_sign_enchant", () -> new ModelShapeBlock("jungle_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FARMER = registerBlock("jungle_sign_farmer", () -> new ModelShapeBlock("jungle_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FISHERMAN = registerBlock("jungle_sign_fisherman", () -> new ModelShapeBlock("jungle_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FLETCHER = registerBlock("jungle_sign_fletcher", () -> new ModelShapeBlock("jungle_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_INN = registerBlock("jungle_sign_inn", () -> new ModelShapeBlock("jungle_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_LIBRARY = registerBlock("jungle_sign_library", () -> new ModelShapeBlock("jungle_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_MAP = registerBlock("jungle_sign_map", () -> new ModelShapeBlock("jungle_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_OPEN = registerBlock("jungle_sign_open", () -> new ModelShapeBlock("jungle_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_POTION = registerBlock("jungle_sign_potion", () -> new ModelShapeBlock("jungle_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_SHEPHERD = registerBlock("jungle_sign_shepherd", () -> new ModelShapeBlock("jungle_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_SHOP = registerBlock("jungle_sign_shop", () -> new ModelShapeBlock("jungle_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_STONEMASON = registerBlock("jungle_sign_stonemason", () -> new ModelShapeBlock("jungle_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TANNERY = registerBlock("jungle_sign_tannery", () -> new ModelShapeBlock("jungle_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TAVERN = registerBlock("jungle_sign_tavern", () -> new ModelShapeBlock("jungle_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TOOLSMITH = registerBlock("jungle_sign_toolsmith", () -> new ModelShapeBlock("jungle_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_WEAPONSMITH = registerBlock("jungle_sign_weaponsmith", () -> new ModelShapeBlock("jungle_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_WELCOME = registerBlock("jungle_sign_welcome", () -> new ModelShapeBlock("jungle_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_XP_FARM = registerBlock("jungle_sign_xp_farm", () -> new ModelShapeBlock("jungle_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_0 = registerBlock("lantern_0", () -> new LitModelShapeBlock("lantern_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_0_TOP = registerBlock("lantern_0_top", () -> new LitModelShapeBlock("lantern_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1 = registerBlock("lantern_1", () -> new LitModelShapeBlock("lantern_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1A = registerBlock("lantern_1a", () -> new LitModelShapeBlock("lantern_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1B = registerBlock("lantern_1b", () -> new LitModelShapeBlock("lantern_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2 = registerBlock("lantern_2", () -> new LitModelShapeBlock("lantern_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2A = registerBlock("lantern_2a", () -> new LitModelShapeBlock("lantern_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2B = registerBlock("lantern_2b", () -> new LitModelShapeBlock("lantern_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3 = registerBlock("lantern_3", () -> new LitModelShapeBlock("lantern_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3A = registerBlock("lantern_3a", () -> new LitModelShapeBlock("lantern_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3B = registerBlock("lantern_3b", () -> new LitModelShapeBlock("lantern_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LAVA_BUCKET_0 = registerBlock("lava_bucket_0", () -> new SmallModelShapeBlock("lava_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0 = registerBlock("leather_0", () -> new SmallModelShapeBlock("leather_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0_WALL = registerBlock("leather_0_wall", () -> new SmallModelShapeBlock("leather_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0A = registerBlock("leather_0a", () -> new SmallModelShapeBlock("leather_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0A_WALL = registerBlock("leather_0a_wall", () -> new SmallModelShapeBlock("leather_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_1 = registerBlock("leather_1", () -> new SmallModelShapeBlock("leather_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_2 = registerBlock("leather_2", () -> new SmallModelShapeBlock("leather_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_CARPET_0 = registerBlock("light_blue_carpet_0", () -> new ModelShapeBlock("light_blue_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_CARPET_0A = registerBlock("light_blue_carpet_0a", () -> new ModelShapeBlock("light_blue_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_WOOL_0 = registerBlock("light_blue_wool_0", () -> new ModelShapeBlock("light_blue_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_CARPET_0 = registerBlock("light_gray_carpet_0", () -> new ModelShapeBlock("light_gray_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_CARPET_0A = registerBlock("light_gray_carpet_0a", () -> new ModelShapeBlock("light_gray_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_WOOL_0 = registerBlock("light_gray_wool_0", () -> new ModelShapeBlock("light_gray_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_WEIGHTED_PRESSURE_PLATE_0 = registerBlock("light_weighted_pressure_plate_0", () -> new SmallModelShapeBlock("light_weighted_pressure_plate_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LILAC_0 = registerBlock("lilac_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LILY_OF_THE_VALLEY_0 = registerBlock("lily_of_the_valley_0", () -> new AttachmentGeometryBlock("lily_of_the_valley_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_CARPET_0 = registerBlock("lime_carpet_0", () -> new SmallModelShapeBlock("lime_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_CARPET_0A = registerBlock("lime_carpet_0a", () -> new SmallModelShapeBlock("lime_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_WOOL_0 = registerBlock("lime_wool_0", () -> new SmallModelShapeBlock("lime_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LINGERING_POTION_0 = registerBlock("lingering_potion_0", () -> new SmallModelShapeBlock("lingering_potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_CARPET_0 = registerBlock("magenta_carpet_0", () -> new ModelShapeBlock("magenta_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_CARPET_0A = registerBlock("magenta_carpet_0a", () -> new ModelShapeBlock("magenta_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_WOOL_0 = registerBlock("magenta_wool_0", () -> new ModelShapeBlock("magenta_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MELON_SEEDS_0 = registerBlock("melon_seeds_0", () -> new ModelShapeBlock("melon_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MELON_SLICE_0 = registerBlock("melon_slice_0", () -> new ModelShapeBlock("melon_slice_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_0 = registerBlock("milk_bucket_0", () -> new SmallModelShapeBlock("milk_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_1 = registerBlock("milk_bucket_1", () -> new SmallModelShapeBlock("milk_bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_2 = registerBlock("milk_bucket_2", () -> new SmallModelShapeBlock("milk_bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_3 = registerBlock("milk_bucket_3", () -> new SmallModelShapeBlock("milk_bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4 = registerBlock("milk_bucket_4", () -> new SmallModelShapeBlock("milk_bucket_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4A = registerBlock("milk_bucket_4a", () -> new SmallModelShapeBlock("milk_bucket_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4B = registerBlock("milk_bucket_4b", () -> new SmallModelShapeBlock("milk_bucket_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_5 = registerBlock("milk_bucket_5", () -> new SmallModelShapeBlock("milk_bucket_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_6 = registerBlock("milk_bucket_6", () -> new SmallModelShapeBlock("milk_bucket_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_7 = registerBlock("milk_bucket_7", () -> new SmallModelShapeBlock("milk_bucket_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MUSHROOM_STEW_0 = registerBlock("mushroom_stew_0", () -> new SmallModelShapeBlock("mushroom_stew_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_BRICK_0 = registerBlock("nether_brick_0", () -> new ModelShapeBlock("nether_brick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_BRICK_FENCE_0 = registerBlock("nether_brick_fence_0", () -> new ModelShapeBlock("nether_brick_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_WART_0 = registerBlock("nether_wart_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_WART_1 = registerBlock("nether_wart_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_FENCE_0 = registerBlock("oak_fence_0", () -> new ModelShapeBlock("oak_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_FENCE_1 = registerBlock("oak_fence_1", () -> new ModelShapeBlock("oak_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_0 = registerBlock("oak_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_1 = registerBlock("oak_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_2 = registerBlock("oak_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_2A = registerBlock("oak_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> OAK_LOG_0 = registerBlock("oak_log_0", () -> new ModelShapeBlock("oak_log_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_LOG_1 = registerBlock("oak_log_1", () -> new ModelShapeBlock("oak_log_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_LOG_2 = registerBlock("oak_log_2", () -> new ModelShapeBlock("oak_log_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SAPLING_0 = registerBlock("oak_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_0_TOP = registerBlock("oak_sapling_0_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_0_WALL = registerBlock("oak_sapling_0_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1 = registerBlock("oak_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1_TOP = registerBlock("oak_sapling_1_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1_WALL = registerBlock("oak_sapling_1_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2 = registerBlock("oak_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2_TOP = registerBlock("oak_sapling_2_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2_WALL = registerBlock("oak_sapling_2_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3 = registerBlock("oak_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3_TOP = registerBlock("oak_sapling_3_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3_WALL = registerBlock("oak_sapling_3_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_4 = registerBlock("oak_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_5 = registerBlock("oak_sapling_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_6 = registerBlock("oak_sapling_6", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_7 = registerBlock("oak_sapling_7", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_8 = registerBlock("oak_sapling_8", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_9 = registerBlock("oak_sapling_9", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SIGN_0 = registerBlock("oak_sign_0", () -> new ModelShapeBlock("oak_sign_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_1 = registerBlock("oak_sign_1", () -> new ModelShapeBlock("oak_sign_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_2 = registerBlock("oak_sign_2", () -> new ModelShapeBlock("oak_sign_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_ARMORER = registerBlock("oak_sign_armorer", () -> new ModelShapeBlock("oak_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BAKERY = registerBlock("oak_sign_bakery", () -> new ModelShapeBlock("oak_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BAR = registerBlock("oak_sign_bar", () -> new ModelShapeBlock("oak_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BLACKSMITH = registerBlock("oak_sign_blacksmith", () -> new ModelShapeBlock("oak_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BUTCHER = registerBlock("oak_sign_butcher", () -> new ModelShapeBlock("oak_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_CLERIC = registerBlock("oak_sign_cleric", () -> new ModelShapeBlock("oak_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_COFFEE = registerBlock("oak_sign_coffee", () -> new ModelShapeBlock("oak_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_ENCHANT = registerBlock("oak_sign_enchant", () -> new ModelShapeBlock("oak_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FARMER = registerBlock("oak_sign_farmer", () -> new ModelShapeBlock("oak_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FISHERMAN = registerBlock("oak_sign_fisherman", () -> new ModelShapeBlock("oak_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FLETCHER = registerBlock("oak_sign_fletcher", () -> new ModelShapeBlock("oak_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_INN = registerBlock("oak_sign_inn", () -> new ModelShapeBlock("oak_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_LIBRARY = registerBlock("oak_sign_library", () -> new ModelShapeBlock("oak_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_MAP = registerBlock("oak_sign_map", () -> new ModelShapeBlock("oak_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_OPEN = registerBlock("oak_sign_open", () -> new ModelShapeBlock("oak_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_POTION = registerBlock("oak_sign_potion", () -> new ModelShapeBlock("oak_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_SHEPHERD = registerBlock("oak_sign_shepherd", () -> new ModelShapeBlock("oak_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_SHOP = registerBlock("oak_sign_shop", () -> new ModelShapeBlock("oak_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_STONEMASON = registerBlock("oak_sign_stonemason", () -> new ModelShapeBlock("oak_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TANNERY = registerBlock("oak_sign_tannery", () -> new ModelShapeBlock("oak_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TAVERN = registerBlock("oak_sign_tavern", () -> new ModelShapeBlock("oak_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TOOLSMITH = registerBlock("oak_sign_toolsmith", () -> new ModelShapeBlock("oak_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_WEAPONSMITH = registerBlock("oak_sign_weaponsmith", () -> new ModelShapeBlock("oak_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_WELCOME = registerBlock("oak_sign_welcome", () -> new ModelShapeBlock("oak_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_XP_FARM = registerBlock("oak_sign_xp_farm", () -> new ModelShapeBlock("oak_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_0 = registerBlock("oak_trapdoor_0", () -> new ModelShapeBlock("oak_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_1 = registerBlock("oak_trapdoor_1", () -> new ModelShapeBlock("oak_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_2 = registerBlock("oak_trapdoor_2", () -> new ModelShapeBlock("oak_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_CARPET_0 = registerBlock("orange_carpet_0", () -> new SmallModelShapeBlock("orange_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_CARPET_0A = registerBlock("orange_carpet_0a", () -> new SmallModelShapeBlock("orange_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0 = registerBlock("orange_tulip_0", () -> new AttachmentGeometryBlock("orange_tulip_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0_WALL = registerBlock("orange_tulip_0_wall", () -> new AttachmentGeometryBlock("orange_tulip_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0A = registerBlock("orange_tulip_0a", () -> new AttachmentGeometryBlock("orange_tulip_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0A_WALL = registerBlock("orange_tulip_0a_wall", () -> new AttachmentGeometryBlock("orange_tulip_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_WOOL_0 = registerBlock("orange_wool_0", () -> new SmallModelShapeBlock("orange_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0 = registerBlock("oxeye_daisy_0", () -> new AttachmentGeometryBlock("oxeye_daisy_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0_TOP = registerBlock("oxeye_daisy_0_top", () -> new AttachmentGeometryBlock("oxeye_daisy_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0_WALL = registerBlock("oxeye_daisy_0_wall", () -> new AttachmentGeometryBlock("oxeye_daisy_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0 = registerBlock("painting_0", () -> new ModelShapeBlock("painting_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0A = registerBlock("painting_0a", () -> new ModelShapeBlock("painting_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0B = registerBlock("painting_0b", () -> new ModelShapeBlock("painting_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0C = registerBlock("painting_0c", () -> new ModelShapeBlock("painting_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0D = registerBlock("painting_0d", () -> new ModelShapeBlock("painting_0d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1 = registerBlock("painting_1", () -> new ModelShapeBlock("painting_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1A = registerBlock("painting_1a", () -> new ModelShapeBlock("painting_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1B = registerBlock("painting_1b", () -> new ModelShapeBlock("painting_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1C = registerBlock("painting_1c", () -> new ModelShapeBlock("painting_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1D = registerBlock("painting_1d", () -> new ModelShapeBlock("painting_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2 = registerBlock("painting_2", () -> new ModelShapeBlock("painting_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2A = registerBlock("painting_2a", () -> new ModelShapeBlock("painting_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2B = registerBlock("painting_2b", () -> new ModelShapeBlock("painting_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2C = registerBlock("painting_2c", () -> new ModelShapeBlock("painting_2c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2D = registerBlock("painting_2d", () -> new ModelShapeBlock("painting_2d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2E = registerBlock("painting_2e", () -> new ModelShapeBlock("painting_2e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2F = registerBlock("painting_2f", () -> new ModelShapeBlock("painting_2f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3 = registerBlock("painting_3", () -> new ModelShapeBlock("painting_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3A = registerBlock("painting_3a", () -> new ModelShapeBlock("painting_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3B = registerBlock("painting_3b", () -> new ModelShapeBlock("painting_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3C = registerBlock("painting_3c", () -> new ModelShapeBlock("painting_3c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4 = registerBlock("painting_4", () -> new ModelShapeBlock("painting_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4A = registerBlock("painting_4a", () -> new ModelShapeBlock("painting_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4B = registerBlock("painting_4b", () -> new ModelShapeBlock("painting_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4C = registerBlock("painting_4c", () -> new ModelShapeBlock("painting_4c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4D = registerBlock("painting_4d", () -> new ModelShapeBlock("painting_4d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4E = registerBlock("painting_4e", () -> new ModelShapeBlock("painting_4e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4F = registerBlock("painting_4f", () -> new ModelShapeBlock("painting_4f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4G = registerBlock("painting_4g", () -> new ModelShapeBlock("painting_4g", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4H = registerBlock("painting_4h", () -> new ModelShapeBlock("painting_4h", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4I = registerBlock("painting_4i", () -> new ModelShapeBlock("painting_4i", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4J = registerBlock("painting_4j", () -> new ModelShapeBlock("painting_4j", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4K = registerBlock("painting_4k", () -> new ModelShapeBlock("painting_4k", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5 = registerBlock("painting_5", () -> new ModelShapeBlock("painting_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5A = registerBlock("painting_5a", () -> new ModelShapeBlock("painting_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5B = registerBlock("painting_5b", () -> new ModelShapeBlock("painting_5b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5C = registerBlock("painting_5c", () -> new ModelShapeBlock("painting_5c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6 = registerBlock("painting_6", () -> new ModelShapeBlock("painting_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6A = registerBlock("painting_6a", () -> new ModelShapeBlock("painting_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6B = registerBlock("painting_6b", () -> new ModelShapeBlock("painting_6b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6C = registerBlock("painting_6c", () -> new ModelShapeBlock("painting_6c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6D = registerBlock("painting_6d", () -> new ModelShapeBlock("painting_6d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6E = registerBlock("painting_6e", () -> new ModelShapeBlock("painting_6e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6F = registerBlock("painting_6f", () -> new ModelShapeBlock("painting_6f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_7 = registerBlock("painting_7", () -> new ModelShapeBlock("painting_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_7A = registerBlock("painting_7a", () -> new ModelShapeBlock("painting_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_8 = registerBlock("painting_8", () -> new ModelShapeBlock("painting_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_0 = registerBlock("painting_decor_0", () -> new ModelShapeBlock("painting_decor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_1 = registerBlock("painting_decor_1", () -> new ModelShapeBlock("painting_decor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10 = registerBlock("painting_decor_10", () -> new ModelShapeBlock("painting_decor_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10A = registerBlock("painting_decor_10a", () -> new ModelShapeBlock("painting_decor_10a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10B = registerBlock("painting_decor_10b", () -> new ModelShapeBlock("painting_decor_10b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_11 = registerBlock("painting_decor_11", () -> new ModelShapeBlock("painting_decor_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_11A = registerBlock("painting_decor_11a", () -> new ModelShapeBlock("painting_decor_11a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_12 = registerBlock("painting_decor_12", () -> new ModelShapeBlock("painting_decor_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_13 = registerBlock("painting_decor_13", () -> new ModelShapeBlock("painting_decor_13", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14 = registerBlock("painting_decor_14", () -> new ModelShapeBlock("painting_decor_14", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14_TOP = registerBlock("painting_decor_14_top", () -> new ModelShapeBlock("painting_decor_14_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14A = registerBlock("painting_decor_14a", () -> new ModelShapeBlock("painting_decor_14a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14A_TOP = registerBlock("painting_decor_14a_top", () -> new ModelShapeBlock("painting_decor_14a_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14B = registerBlock("painting_decor_14b", () -> new ModelShapeBlock("painting_decor_14b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14B_TOP = registerBlock("painting_decor_14b_top", () -> new ModelShapeBlock("painting_decor_14b_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14C = registerBlock("painting_decor_14c", () -> new ModelShapeBlock("painting_decor_14c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14C_TOP = registerBlock("painting_decor_14c_top", () -> new ModelShapeBlock("painting_decor_14c_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14D = registerBlock("painting_decor_14d", () -> new ModelShapeBlock("painting_decor_14d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14D_TOP = registerBlock("painting_decor_14d_top", () -> new ModelShapeBlock("painting_decor_14d_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14E = registerBlock("painting_decor_14e", () -> new ModelShapeBlock("painting_decor_14e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14E_TOP = registerBlock("painting_decor_14e_top", () -> new ModelShapeBlock("painting_decor_14e_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14F = registerBlock("painting_decor_14f", () -> new ModelShapeBlock("painting_decor_14f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14F_TOP = registerBlock("painting_decor_14f_top", () -> new ModelShapeBlock("painting_decor_14f_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15 = registerBlock("painting_decor_15", () -> new ModelShapeBlock("painting_decor_15", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15A = registerBlock("painting_decor_15a", () -> new ModelShapeBlock("painting_decor_15a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15B = registerBlock("painting_decor_15b", () -> new ModelShapeBlock("painting_decor_15b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15C = registerBlock("painting_decor_15c", () -> new ModelShapeBlock("painting_decor_15c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_16 = registerBlock("painting_decor_16", () -> new ModelShapeBlock("painting_decor_16", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_16A = registerBlock("painting_decor_16a", () -> new ModelShapeBlock("painting_decor_16a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_1A = registerBlock("painting_decor_1a", () -> new ModelShapeBlock("painting_decor_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_2 = registerBlock("painting_decor_2", () -> new ModelShapeBlock("painting_decor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_20 = registerBlock("painting_decor_20", () -> new ModelShapeBlock("painting_decor_20", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_20A = registerBlock("painting_decor_20a", () -> new ModelShapeBlock("painting_decor_20a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_3 = registerBlock("painting_decor_3", () -> new ModelShapeBlock("painting_decor_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30 = registerBlock("painting_decor_30", () -> new ModelShapeBlock("painting_decor_30", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30A = registerBlock("painting_decor_30a", () -> new ModelShapeBlock("painting_decor_30a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30B = registerBlock("painting_decor_30b", () -> new ModelShapeBlock("painting_decor_30b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31 = registerBlock("painting_decor_31", () -> new ModelShapeBlock("painting_decor_31", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31A = registerBlock("painting_decor_31a", () -> new ModelShapeBlock("painting_decor_31a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31B = registerBlock("painting_decor_31b", () -> new ModelShapeBlock("painting_decor_31b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32 = registerBlock("painting_decor_32", () -> new ModelShapeBlock("painting_decor_32", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32A = registerBlock("painting_decor_32a", () -> new ModelShapeBlock("painting_decor_32a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32B = registerBlock("painting_decor_32b", () -> new ModelShapeBlock("painting_decor_32b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33 = registerBlock("painting_decor_33", () -> new ModelShapeBlock("painting_decor_33", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33A = registerBlock("painting_decor_33a", () -> new ModelShapeBlock("painting_decor_33a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33B = registerBlock("painting_decor_33b", () -> new ModelShapeBlock("painting_decor_33b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34 = registerBlock("painting_decor_34", () -> new ModelShapeBlock("painting_decor_34", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34A = registerBlock("painting_decor_34a", () -> new ModelShapeBlock("painting_decor_34a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34B = registerBlock("painting_decor_34b", () -> new ModelShapeBlock("painting_decor_34b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_3A = registerBlock("painting_decor_3a", () -> new ModelShapeBlock("painting_decor_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_4 = registerBlock("painting_decor_4", () -> new ModelShapeBlock("painting_decor_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_40 = registerBlock("painting_decor_40", () -> new ModelShapeBlock("painting_decor_40", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_41 = registerBlock("painting_decor_41", () -> new ModelShapeBlock("painting_decor_41", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_42 = registerBlock("painting_decor_42", () -> new ModelShapeBlock("painting_decor_42", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_5 = registerBlock("painting_decor_5", () -> new ModelShapeBlock("painting_decor_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50 = registerBlock("painting_decor_50", () -> new ModelShapeBlock("painting_decor_50", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50A = registerBlock("painting_decor_50a", () -> new ModelShapeBlock("painting_decor_50a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50B = registerBlock("painting_decor_50b", () -> new ModelShapeBlock("painting_decor_50b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50C = registerBlock("painting_decor_50c", () -> new ModelShapeBlock("painting_decor_50c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50D = registerBlock("painting_decor_50d", () -> new ModelShapeBlock("painting_decor_50d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50E = registerBlock("painting_decor_50e", () -> new ModelShapeBlock("painting_decor_50e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51 = registerBlock("painting_decor_51", () -> new ModelShapeBlock("painting_decor_51", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51A = registerBlock("painting_decor_51a", () -> new ModelShapeBlock("painting_decor_51a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51B = registerBlock("painting_decor_51b", () -> new ModelShapeBlock("painting_decor_51b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51C = registerBlock("painting_decor_51c", () -> new ModelShapeBlock("painting_decor_51c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51D = registerBlock("painting_decor_51d", () -> new ModelShapeBlock("painting_decor_51d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51E = registerBlock("painting_decor_51e", () -> new ModelShapeBlock("painting_decor_51e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52 = registerBlock("painting_decor_52", () -> new ModelShapeBlock("painting_decor_52", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52A = registerBlock("painting_decor_52a", () -> new ModelShapeBlock("painting_decor_52a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52B = registerBlock("painting_decor_52b", () -> new ModelShapeBlock("painting_decor_52b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52C = registerBlock("painting_decor_52c", () -> new ModelShapeBlock("painting_decor_52c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52D = registerBlock("painting_decor_52d", () -> new ModelShapeBlock("painting_decor_52d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52E = registerBlock("painting_decor_52e", () -> new ModelShapeBlock("painting_decor_52e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_6 = registerBlock("painting_decor_6", () -> new ModelShapeBlock("painting_decor_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_7 = registerBlock("painting_decor_7", () -> new ModelShapeBlock("painting_decor_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_90 = registerBlock("painting_decor_90", () -> new ModelShapeBlock("painting_decor_90", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_91 = registerBlock("painting_decor_91", () -> new ModelShapeBlock("painting_decor_91", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_0 = registerBlock("paper_0", () -> new SmallModelShapeBlock("paper_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_1 = registerBlock("paper_1", () -> new SmallModelShapeBlock("paper_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_2 = registerBlock("paper_2", () -> new SmallModelShapeBlock("paper_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_3 = registerBlock("paper_3", () -> new SmallModelShapeBlock("paper_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_4 = registerBlock("paper_4", () -> new SmallModelShapeBlock("paper_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_5 = registerBlock("paper_5", () -> new SmallModelShapeBlock("paper_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PEONY_0 = registerBlock("peony_0", () -> new AttachmentGeometryBlock("peony_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_CARPET_0 = registerBlock("pink_carpet_0", () -> new ModelShapeBlock("pink_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_CARPET_0A = registerBlock("pink_carpet_0a", () -> new ModelShapeBlock("pink_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0 = registerBlock("pink_tulip_0", () -> new AttachmentGeometryBlock("pink_tulip_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0_WALL = registerBlock("pink_tulip_0_wall", () -> new AttachmentGeometryBlock("pink_tulip_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0A = registerBlock("pink_tulip_0a", () -> new AttachmentGeometryBlock("pink_tulip_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0A_WALL = registerBlock("pink_tulip_0a_wall", () -> new AttachmentGeometryBlock("pink_tulip_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_WOOL_0 = registerBlock("pink_wool_0", () -> new ModelShapeBlock("pink_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0 = registerBlock("poppy_0", () -> new AttachmentGeometryBlock("poppy_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0_TOP = registerBlock("poppy_0_top", () -> new AttachmentGeometryBlock("poppy_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0_WALL = registerBlock("poppy_0_wall", () -> new AttachmentGeometryBlock("poppy_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_0 = registerBlock("potato_0", () -> new SmallModelShapeBlock("potato_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_1 = registerBlock("potato_1", () -> new SmallModelShapeBlock("potato_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_1_TOP = registerBlock("potato_1_top", () -> new SmallModelShapeBlock("potato_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_2 = registerBlock("potato_2", () -> new SmallModelShapeBlock("potato_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTION_0 = registerBlock("potion_0", () -> new SmallModelShapeBlock("potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUFFERFISH_0 = registerBlock("pufferfish_0", () -> new ModelShapeBlock("pufferfish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUFFERFISH_1 = registerBlock("pufferfish_1", () -> new ModelShapeBlock("pufferfish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_0 = registerBlock("pumpkin_0", () -> new ModelShapeBlock("pumpkin_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_1 = registerBlock("pumpkin_1", () -> new ModelShapeBlock("pumpkin_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_PIE_0 = registerBlock("pumpkin_pie_0", () -> new ModelShapeBlock("pumpkin_pie_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_SEEDS_0 = registerBlock("pumpkin_seeds_0", () -> new ModelShapeBlock("pumpkin_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_CARPET_0 = registerBlock("purple_carpet_0", () -> new ModelShapeBlock("purple_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_CARPET_0A = registerBlock("purple_carpet_0a", () -> new ModelShapeBlock("purple_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_WOOL_0 = registerBlock("purple_wool_0", () -> new ModelShapeBlock("purple_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0 = registerBlock("rabbit_hide_0", () -> new SmallModelShapeBlock("rabbit_hide_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0_WALL = registerBlock("rabbit_hide_0_wall", () -> new SmallModelShapeBlock("rabbit_hide_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0A = registerBlock("rabbit_hide_0a", () -> new SmallModelShapeBlock("rabbit_hide_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0A_WALL = registerBlock("rabbit_hide_0a_wall", () -> new SmallModelShapeBlock("rabbit_hide_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1 = registerBlock("rabbit_hide_1", () -> new SmallModelShapeBlock("rabbit_hide_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1A = registerBlock("rabbit_hide_1a", () -> new SmallModelShapeBlock("rabbit_hide_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1B = registerBlock("rabbit_hide_1b", () -> new SmallModelShapeBlock("rabbit_hide_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1C = registerBlock("rabbit_hide_1c", () -> new SmallModelShapeBlock("rabbit_hide_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1D = registerBlock("rabbit_hide_1d", () -> new SmallModelShapeBlock("rabbit_hide_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1E = registerBlock("rabbit_hide_1e", () -> new SmallModelShapeBlock("rabbit_hide_1e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_STEW_0 = registerBlock("rabbit_stew_0", () -> new SmallModelShapeBlock("rabbit_stew_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_BEEF_0 = registerBlock("raw_beef_0", () -> new ModelShapeBlock("raw_beef_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_BEEF_1 = registerBlock("raw_beef_1", () -> new ModelShapeBlock("raw_beef_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_CHICKEN_0 = registerBlock("raw_chicken_0", () -> new ModelShapeBlock("raw_chicken_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_CHICKEN_0_TOP = registerBlock("raw_chicken_0_top", () -> new ModelShapeBlock("raw_chicken_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_0 = registerBlock("raw_cod_0", () -> new ModelShapeBlock("raw_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_1 = registerBlock("raw_cod_1", () -> new ModelShapeBlock("raw_cod_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_1A = registerBlock("raw_cod_1a", () -> new ModelShapeBlock("raw_cod_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_MUTTON_0 = registerBlock("raw_mutton_0", () -> new ModelShapeBlock("raw_mutton_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_0 = registerBlock("raw_porkchop_0", () -> new ModelShapeBlock("raw_porkchop_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_1 = registerBlock("raw_porkchop_1", () -> new ModelShapeBlock("raw_porkchop_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_2 = registerBlock("raw_porkchop_2", () -> new ModelShapeBlock("raw_porkchop_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_3 = registerBlock("raw_porkchop_3", () -> new ModelShapeBlock("raw_porkchop_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_4 = registerBlock("raw_porkchop_4", () -> new ModelShapeBlock("raw_porkchop_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_RABBIT_0 = registerBlock("raw_rabbit_0", () -> new ModelShapeBlock("raw_rabbit_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_0 = registerBlock("raw_salmon_0", () -> new ModelShapeBlock("raw_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_1 = registerBlock("raw_salmon_1", () -> new ModelShapeBlock("raw_salmon_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_2 = registerBlock("raw_salmon_2", () -> new ModelShapeBlock("raw_salmon_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_CARPET_0 = registerBlock("red_carpet_0", () -> new ModelShapeBlock("red_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_CARPET_0A = registerBlock("red_carpet_0a", () -> new ModelShapeBlock("red_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0 = registerBlock("red_tulip_0", () -> new AttachmentGeometryBlock("red_tulip_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0_WALL = registerBlock("red_tulip_0_wall", () -> new AttachmentGeometryBlock("red_tulip_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0A = registerBlock("red_tulip_0a", () -> new AttachmentGeometryBlock("red_tulip_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0A_WALL = registerBlock("red_tulip_0a_wall", () -> new AttachmentGeometryBlock("red_tulip_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_WOOL_0 = registerBlock("red_wool_0", () -> new ModelShapeBlock("red_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> REDSTONE_0 = registerBlock("redstone_0", () -> new ModelShapeBlock("redstone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ROSE_BUSH_0 = registerBlock("rose_bush_0", () -> new AttachmentGeometryBlock("rose_bush_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SKELETON_SKULL_0 = registerBlock("skeleton_skull_0", () -> new ModelShapeBlock("skeleton_skull_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_0 = registerBlock("snow_block_0", () -> new ModelShapeBlock("snow_block_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_1 = registerBlock("snow_block_1", () -> new ModelShapeBlock("snow_block_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_1A = registerBlock("snow_block_1a", () -> new ModelShapeBlock("snow_block_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOWBALL_0 = registerBlock("snowball_0", () -> new ModelShapeBlock("snowball_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPLASH_POTION_0 = registerBlock("splash_potion_0", () -> new SmallModelShapeBlock("splash_potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_FENCE_0 = registerBlock("spruce_fence_0", () -> new ModelShapeBlock("spruce_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_FENCE_1 = registerBlock("spruce_fence_1", () -> new ModelShapeBlock("spruce_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_0 = registerBlock("spruce_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_1 = registerBlock("spruce_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_1A = registerBlock("spruce_leaves_1a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2 = registerBlock("spruce_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2A = registerBlock("spruce_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2B = registerBlock("spruce_leaves_2b", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_3 = registerBlock("spruce_leaves_3", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_3A = registerBlock("spruce_leaves_3a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> SPRUCE_SAPLING_0 = registerBlock("spruce_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SPRUCE_SAPLING_1 = registerBlock("spruce_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_ARMORER = registerBlock("spruce_sign_armorer", () -> new ModelShapeBlock("spruce_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BAKERY = registerBlock("spruce_sign_bakery", () -> new ModelShapeBlock("spruce_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BAR = registerBlock("spruce_sign_bar", () -> new ModelShapeBlock("spruce_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BLACKSMITH = registerBlock("spruce_sign_blacksmith", () -> new ModelShapeBlock("spruce_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BUTCHER = registerBlock("spruce_sign_butcher", () -> new ModelShapeBlock("spruce_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_CLERIC = registerBlock("spruce_sign_cleric", () -> new ModelShapeBlock("spruce_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_COFFEE = registerBlock("spruce_sign_coffee", () -> new ModelShapeBlock("spruce_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_ENCHANT = registerBlock("spruce_sign_enchant", () -> new ModelShapeBlock("spruce_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FARMER = registerBlock("spruce_sign_farmer", () -> new ModelShapeBlock("spruce_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FISHERMAN = registerBlock("spruce_sign_fisherman", () -> new ModelShapeBlock("spruce_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FLETCHER = registerBlock("spruce_sign_fletcher", () -> new ModelShapeBlock("spruce_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_INN = registerBlock("spruce_sign_inn", () -> new ModelShapeBlock("spruce_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_LIBRARY = registerBlock("spruce_sign_library", () -> new ModelShapeBlock("spruce_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_MAP = registerBlock("spruce_sign_map", () -> new ModelShapeBlock("spruce_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_OPEN = registerBlock("spruce_sign_open", () -> new ModelShapeBlock("spruce_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_POTION = registerBlock("spruce_sign_potion", () -> new ModelShapeBlock("spruce_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_SHEPHERD = registerBlock("spruce_sign_shepherd", () -> new ModelShapeBlock("spruce_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_SHOP = registerBlock("spruce_sign_shop", () -> new ModelShapeBlock("spruce_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_STONEMASON = registerBlock("spruce_sign_stonemason", () -> new ModelShapeBlock("spruce_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TANNERY = registerBlock("spruce_sign_tannery", () -> new ModelShapeBlock("spruce_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TAVERN = registerBlock("spruce_sign_tavern", () -> new ModelShapeBlock("spruce_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TOOLSMITH = registerBlock("spruce_sign_toolsmith", () -> new ModelShapeBlock("spruce_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_WEAPONSMITH = registerBlock("spruce_sign_weaponsmith", () -> new ModelShapeBlock("spruce_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_WELCOME = registerBlock("spruce_sign_welcome", () -> new ModelShapeBlock("spruce_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_XP_FARM = registerBlock("spruce_sign_xp_farm", () -> new ModelShapeBlock("spruce_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_0 = registerBlock("spruce_trapdoor_0", () -> new ModelShapeBlock("spruce_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_1 = registerBlock("spruce_trapdoor_1", () -> new ModelShapeBlock("spruce_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_2 = registerBlock("spruce_trapdoor_2", () -> new ModelShapeBlock("spruce_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STEAK_0 = registerBlock("steak_0", () -> new ModelShapeBlock("steak_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STICK_0 = registerBlock("stick_0", () -> new ModelShapeBlock("stick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STONE_0 = registerBlock("stone_0", () -> new ModelShapeBlock("stone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_0 = registerBlock("sugar_0", () -> new ModelShapeBlock("sugar_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1 = registerBlock("sugar_1", () -> new ModelShapeBlock("sugar_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1A = registerBlock("sugar_1a", () -> new ModelShapeBlock("sugar_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1B = registerBlock("sugar_1b", () -> new ModelShapeBlock("sugar_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_2 = registerBlock("sugar_2", () -> new ModelShapeBlock("sugar_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_3 = registerBlock("sugar_3", () -> new ModelShapeBlock("sugar_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_4 = registerBlock("sugar_4", () -> new ModelShapeBlock("sugar_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_5 = registerBlock("sugar_5", () -> new ModelShapeBlock("sugar_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_5A = registerBlock("sugar_5a", () -> new ModelShapeBlock("sugar_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_6 = registerBlock("sugar_6", () -> new ModelShapeBlock("sugar_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_7 = registerBlock("sugar_7", () -> new ModelShapeBlock("sugar_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUNFLOWER_0 = registerBlock("sunflower_0", () -> new AttachmentGeometryBlock("sunflower_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SWEET_BERRIES_0 = registerBlock("sweet_berries_0", () -> new ModelShapeBlock("sweet_berries_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SWEET_BERRIES_1 = registerBlock("sweet_berries_1", () -> new ModelShapeBlock("sweet_berries_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SWEET_BERRIES_1_TOP = registerBlock("sweet_berries_1_top", () -> new ModelShapeBlock("sweet_berries_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_0 = registerBlock("terracotta_0", () -> new ModelShapeBlock("terracotta_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_1 = registerBlock("terracotta_1", () -> new ModelShapeBlock("terracotta_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_1A = registerBlock("terracotta_1a", () -> new ModelShapeBlock("terracotta_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2 = registerBlock("terracotta_2", () -> new ModelShapeBlock("terracotta_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2A = registerBlock("terracotta_2a", () -> new ModelShapeBlock("terracotta_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2B = registerBlock("terracotta_2b", () -> new ModelShapeBlock("terracotta_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_3 = registerBlock("terracotta_3", () -> new ModelShapeBlock("terracotta_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4 = registerBlock("terracotta_4", () -> new ModelShapeBlock("terracotta_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4A = registerBlock("terracotta_4a", () -> new ModelShapeBlock("terracotta_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4B = registerBlock("terracotta_4b", () -> new ModelShapeBlock("terracotta_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0 = registerBlock("torch_0", () -> new ModelShapeBlock("torch_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0_WALL = registerBlock("torch_0_wall", () -> new ModelShapeBlock("torch_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0A = registerBlock("torch_0a", () -> new ModelShapeBlock("torch_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0A_WALL = registerBlock("torch_0a_wall", () -> new ModelShapeBlock("torch_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_1 = registerBlock("torch_1", () -> new ModelShapeBlock("torch_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_1_WALL = registerBlock("torch_1_wall", () -> new ModelShapeBlock("torch_1_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_2 = registerBlock("torch_2", () -> new ModelShapeBlock("torch_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_2_WALL = registerBlock("torch_2_wall", () -> new ModelShapeBlock("torch_2_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3 = registerBlock("torch_3", () -> new ModelShapeBlock("torch_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3_WALL = registerBlock("torch_3_wall", () -> new ModelShapeBlock("torch_3_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3A = registerBlock("torch_3a", () -> new ModelShapeBlock("torch_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3A_WALL = registerBlock("torch_3a_wall", () -> new ModelShapeBlock("torch_3a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3B = registerBlock("torch_3b", () -> new ModelShapeBlock("torch_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3B_WALL = registerBlock("torch_3b_wall", () -> new ModelShapeBlock("torch_3b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4 = registerBlock("torch_4", () -> new ModelShapeBlock("torch_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4_WALL = registerBlock("torch_4_wall", () -> new ModelShapeBlock("torch_4_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4A = registerBlock("torch_4a", () -> new ModelShapeBlock("torch_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4A_WALL = registerBlock("torch_4a_wall", () -> new ModelShapeBlock("torch_4a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4B = registerBlock("torch_4b", () -> new ModelShapeBlock("torch_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4B_WALL = registerBlock("torch_4b_wall", () -> new ModelShapeBlock("torch_4b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5 = registerBlock("torch_5", () -> new ModelShapeBlock("torch_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5_WALL = registerBlock("torch_5_wall", () -> new ModelShapeBlock("torch_5_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5A = registerBlock("torch_5a", () -> new ModelShapeBlock("torch_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5A_WALL = registerBlock("torch_5a_wall", () -> new ModelShapeBlock("torch_5a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_6 = registerBlock("torch_6", () -> new ModelShapeBlock("torch_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_6_WALL = registerBlock("torch_6_wall", () -> new ModelShapeBlock("torch_6_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_7 = registerBlock("torch_7", () -> new ModelShapeBlock("torch_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_7_WALL = registerBlock("torch_7_wall", () -> new ModelShapeBlock("torch_7_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_8 = registerBlock("torch_8", () -> new ModelShapeBlock("torch_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_8_WALL = registerBlock("torch_8_wall", () -> new ModelShapeBlock("torch_8_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_9 = registerBlock("torch_9", () -> new ModelShapeBlock("torch_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_9_WALL = registerBlock("torch_9_wall", () -> new ModelShapeBlock("torch_9_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TOTEM_OF_UNDYING_0 = registerBlock("totem_of_undying_0", () -> new ModelShapeBlock("totem_of_undying_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TOTEM_OF_UNDYING_1 = registerBlock("totem_of_undying_1", () -> new ModelShapeBlock("totem_of_undying_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TROPICAL_FISH_0 = registerBlock("tropical_fish_0", () -> new SmallModelShapeBlock("tropical_fish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TROPICAL_FISH_1 = registerBlock("tropical_fish_1", () -> new SmallModelShapeBlock("tropical_fish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> VINE_0 = registerBlock("vine_0", () -> new AttachmentGeometryBlock("vine_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_1 = registerBlock("vine_1", () -> new AttachmentGeometryBlock("vine_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_2 = registerBlock("vine_2", () -> new AttachmentGeometryBlock("vine_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_3 = registerBlock("vine_3", () -> new AttachmentGeometryBlock("vine_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_4 = registerBlock("vine_4", () -> new AttachmentGeometryBlock("vine_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_5 = registerBlock("vine_5", () -> new AttachmentGeometryBlock("vine_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> WATER_BOTTLE_0 = registerBlock("water_bottle_0", () -> new SmallModelShapeBlock("water_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1 = registerBlock("water_bottle_1", () -> new SmallModelShapeBlock("water_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1A = registerBlock("water_bottle_1a", () -> new SmallModelShapeBlock("water_bottle_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1B = registerBlock("water_bottle_1b", () -> new SmallModelShapeBlock("water_bottle_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_2 = registerBlock("water_bottle_2", () -> new SmallModelShapeBlock("water_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_3 = registerBlock("water_bottle_3", () -> new SmallModelShapeBlock("water_bottle_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_3A = registerBlock("water_bottle_3a", () -> new SmallModelShapeBlock("water_bottle_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_4 = registerBlock("water_bottle_4", () -> new SmallModelShapeBlock("water_bottle_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_5 = registerBlock("water_bottle_5", () -> new SmallModelShapeBlock("water_bottle_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_6 = registerBlock("water_bottle_6", () -> new SmallModelShapeBlock("water_bottle_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7 = registerBlock("water_bottle_7", () -> new SmallModelShapeBlock("water_bottle_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7A = registerBlock("water_bottle_7a", () -> new SmallModelShapeBlock("water_bottle_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7B = registerBlock("water_bottle_7b", () -> new SmallModelShapeBlock("water_bottle_7b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_0 = registerBlock("water_bucket_0", () -> new SmallModelShapeBlock("water_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_1 = registerBlock("water_bucket_1", () -> new SmallModelShapeBlock("water_bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_1A = registerBlock("water_bucket_1a", () -> new SmallModelShapeBlock("water_bucket_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_2 = registerBlock("water_bucket_2", () -> new SmallModelShapeBlock("water_bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_3 = registerBlock("water_bucket_3", () -> new SmallModelShapeBlock("water_bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_4 = registerBlock("water_bucket_4", () -> new SmallModelShapeBlock("water_bucket_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_0 = registerBlock("wheat_0", () -> new ModelShapeBlock("wheat_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_1 = registerBlock("wheat_1", () -> new ModelShapeBlock("wheat_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_SEEDS_0 = registerBlock("wheat_seeds_0", () -> new ModelShapeBlock("wheat_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_0 = registerBlock("white_banner_0", () -> new ModelShapeBlock("white_banner_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_1 = registerBlock("white_banner_1", () -> new ModelShapeBlock("white_banner_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_2 = registerBlock("white_banner_2", () -> new ModelShapeBlock("white_banner_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_3 = registerBlock("white_banner_3", () -> new ModelShapeBlock("white_banner_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_4 = registerBlock("white_banner_4", () -> new ModelShapeBlock("white_banner_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_0 = registerBlock("white_carpet_0", () -> new ModelShapeBlock("white_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_1 = registerBlock("white_carpet_1", () -> new ModelShapeBlock("white_carpet_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2 = registerBlock("white_carpet_2", () -> new ModelShapeBlock("white_carpet_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2A = registerBlock("white_carpet_2a", () -> new ModelShapeBlock("white_carpet_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2B = registerBlock("white_carpet_2b", () -> new ModelShapeBlock("white_carpet_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3 = registerBlock("white_carpet_3", () -> new ModelShapeBlock("white_carpet_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3A = registerBlock("white_carpet_3a", () -> new ModelShapeBlock("white_carpet_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3B = registerBlock("white_carpet_3b", () -> new ModelShapeBlock("white_carpet_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0 = registerBlock("white_tulip_0", () -> new AttachmentGeometryBlock("white_tulip_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0_WALL = registerBlock("white_tulip_0_wall", () -> new AttachmentGeometryBlock("white_tulip_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0A = registerBlock("white_tulip_0a", () -> new AttachmentGeometryBlock("white_tulip_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0A_WALL = registerBlock("white_tulip_0a_wall", () -> new AttachmentGeometryBlock("white_tulip_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_WOOL_0 = registerBlock("white_wool_0", () -> new ModelShapeBlock("white_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_WOOL_0A = registerBlock("white_wool_0a", () -> new ModelShapeBlock("white_wool_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WITHER_ROSE_0 = registerBlock("wither_rose_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_CARPET_0 = registerBlock("yellow_carpet_0", () -> new ModelShapeBlock("yellow_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_CARPET_0A = registerBlock("yellow_carpet_0a", () -> new ModelShapeBlock("yellow_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_WOOL_0 = registerBlock("yellow_wool_0", () -> new ModelShapeBlock("yellow_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredItem<BlockItem> ACACIA_FENCE_0_ITEM = registerItem("acacia_fence_0", () -> new BlockItem(ACACIA_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_FENCE_1_ITEM = registerItem("acacia_fence_1", () -> new BlockItem(ACACIA_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_ARMORER_ITEM = registerItem("acacia_sign_armorer", () -> new BlockItem(ACACIA_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BAKERY_ITEM = registerItem("acacia_sign_bakery", () -> new BlockItem(ACACIA_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BAR_ITEM = registerItem("acacia_sign_bar", () -> new BlockItem(ACACIA_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BLACKSMITH_ITEM = registerItem("acacia_sign_blacksmith", () -> new BlockItem(ACACIA_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BUTCHER_ITEM = registerItem("acacia_sign_butcher", () -> new BlockItem(ACACIA_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_CLERIC_ITEM = registerItem("acacia_sign_cleric", () -> new BlockItem(ACACIA_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_COFFEE_ITEM = registerItem("acacia_sign_coffee", () -> new BlockItem(ACACIA_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_ENCHANT_ITEM = registerItem("acacia_sign_enchant", () -> new BlockItem(ACACIA_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FARMER_ITEM = registerItem("acacia_sign_farmer", () -> new BlockItem(ACACIA_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FISHERMAN_ITEM = registerItem("acacia_sign_fisherman", () -> new BlockItem(ACACIA_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FLETCHER_ITEM = registerItem("acacia_sign_fletcher", () -> new BlockItem(ACACIA_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_INN_ITEM = registerItem("acacia_sign_inn", () -> new BlockItem(ACACIA_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_LIBRARY_ITEM = registerItem("acacia_sign_library", () -> new BlockItem(ACACIA_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_MAP_ITEM = registerItem("acacia_sign_map", () -> new BlockItem(ACACIA_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_OPEN_ITEM = registerItem("acacia_sign_open", () -> new BlockItem(ACACIA_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_POTION_ITEM = registerItem("acacia_sign_potion", () -> new BlockItem(ACACIA_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_SHEPHERD_ITEM = registerItem("acacia_sign_shepherd", () -> new BlockItem(ACACIA_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_SHOP_ITEM = registerItem("acacia_sign_shop", () -> new BlockItem(ACACIA_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_STONEMASON_ITEM = registerItem("acacia_sign_stonemason", () -> new BlockItem(ACACIA_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TANNERY_ITEM = registerItem("acacia_sign_tannery", () -> new BlockItem(ACACIA_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TAVERN_ITEM = registerItem("acacia_sign_tavern", () -> new BlockItem(ACACIA_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TOOLSMITH_ITEM = registerItem("acacia_sign_toolsmith", () -> new BlockItem(ACACIA_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_WEAPONSMITH_ITEM = registerItem("acacia_sign_weaponsmith", () -> new BlockItem(ACACIA_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_WELCOME_ITEM = registerItem("acacia_sign_welcome", () -> new BlockItem(ACACIA_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_XP_FARM_ITEM = registerItem("acacia_sign_xp_farm", () -> new BlockItem(ACACIA_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_TRAPDOOR_0_ITEM = registerItem("acacia_trapdoor_0", () -> new BlockItem(ACACIA_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ALLIUM_0_ITEM = registerItem("allium_0", () -> new BlockItem(ALLIUM_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> APPLE_0_ITEM = registerItem("apple_0", () -> new BlockItem(APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_ITEM = registerItem("azure_bluet_0", () -> new BlockItem(AZURE_BLUET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_TOP_ITEM = registerItem("azure_bluet_0_top", () -> new BlockItem(AZURE_BLUET_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_WALL_ITEM = registerItem("azure_bluet_0_wall", () -> new BlockItem(AZURE_BLUET_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BAKED_POTATO_0_ITEM = registerItem("baked_potato_0", () -> new BlockItem(BAKED_POTATO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BAMBOO_0_ITEM = registerItem("bamboo_0", () -> new BlockItem(BAMBOO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0_ITEM = registerItem("barrel_0", () -> new BlockItem(BARREL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0A_ITEM = registerItem("barrel_0a", () -> new BlockItem(BARREL_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0B_ITEM = registerItem("barrel_0b", () -> new BlockItem(BARREL_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0C_ITEM = registerItem("barrel_0c", () -> new BlockItem(BARREL_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0D_ITEM = registerItem("barrel_0d", () -> new BlockItem(BARREL_0D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1_ITEM = registerItem("barrel_1", () -> new BlockItem(BARREL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1A_ITEM = registerItem("barrel_1a", () -> new BlockItem(BARREL_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1B_ITEM = registerItem("barrel_1b", () -> new BlockItem(BARREL_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1C_ITEM = registerItem("barrel_1c", () -> new BlockItem(BARREL_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1D_ITEM = registerItem("barrel_1d", () -> new BlockItem(BARREL_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_2_ITEM = registerItem("barrel_2", () -> new BlockItem(BARREL_2.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_0_ITEM = registerItem("bed_0", () -> new BedFrameItem(BED_0.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_1_ITEM = registerItem("bed_1", () -> new BedFrameItem(BED_1.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_2_ITEM = registerItem("bed_2", () -> new BedFrameItem(BED_2.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_3_ITEM = registerItem("bed_3", () -> new BedFrameItem(BED_3.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_4_ITEM = registerItem("bed_4", () -> new BedFrameItem(BED_4.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_5_ITEM = registerItem("bed_5", () -> new BedFrameItem(BED_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_0_ITEM = registerItem("beetroot_0", () -> new BlockItem(BEETROOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_1_ITEM = registerItem("beetroot_1", () -> new BlockItem(BEETROOT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_1_TOP_ITEM = registerItem("beetroot_1_top", () -> new BlockItem(BEETROOT_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_2_ITEM = registerItem("beetroot_2", () -> new BlockItem(BEETROOT_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_SEEDS_0_ITEM = registerItem("beetroot_seeds_0", () -> new BlockItem(BEETROOT_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_SOUP_0_ITEM = registerItem("beetroot_soup_0", () -> new BlockItem(BEETROOT_SOUP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_FENCE_0_ITEM = registerItem("birch_fence_0", () -> new BlockItem(BIRCH_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_FENCE_1_ITEM = registerItem("birch_fence_1", () -> new BlockItem(BIRCH_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_0_ITEM = registerItem("birch_leaves_0", () -> new BlockItem(BIRCH_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_1_ITEM = registerItem("birch_leaves_1", () -> new BlockItem(BIRCH_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_2_ITEM = registerItem("birch_leaves_2", () -> new BlockItem(BIRCH_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_2A_ITEM = registerItem("birch_leaves_2a", () -> new BlockItem(BIRCH_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_0_ITEM = registerItem("birch_sapling_0", () -> new BlockItem(BIRCH_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_1_ITEM = registerItem("birch_sapling_1", () -> new BlockItem(BIRCH_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_2_ITEM = registerItem("birch_sapling_2", () -> new BlockItem(BIRCH_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_3_ITEM = registerItem("birch_sapling_3", () -> new BlockItem(BIRCH_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_4_ITEM = registerItem("birch_sapling_4", () -> new BlockItem(BIRCH_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_5_ITEM = registerItem("birch_sapling_5", () -> new BlockItem(BIRCH_SAPLING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_6_ITEM = registerItem("birch_sapling_6", () -> new BlockItem(BIRCH_SAPLING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_7_ITEM = registerItem("birch_sapling_7", () -> new BlockItem(BIRCH_SAPLING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_8_ITEM = registerItem("birch_sapling_8", () -> new BlockItem(BIRCH_SAPLING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_ARMORER_ITEM = registerItem("birch_sign_armorer", () -> new BlockItem(BIRCH_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BAKERY_ITEM = registerItem("birch_sign_bakery", () -> new BlockItem(BIRCH_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BAR_ITEM = registerItem("birch_sign_bar", () -> new BlockItem(BIRCH_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BLACKSMITH_ITEM = registerItem("birch_sign_blacksmith", () -> new BlockItem(BIRCH_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BUTCHER_ITEM = registerItem("birch_sign_butcher", () -> new BlockItem(BIRCH_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_CLERIC_ITEM = registerItem("birch_sign_cleric", () -> new BlockItem(BIRCH_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_COFFEE_ITEM = registerItem("birch_sign_coffee", () -> new BlockItem(BIRCH_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_ENCHANT_ITEM = registerItem("birch_sign_enchant", () -> new BlockItem(BIRCH_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FARMER_ITEM = registerItem("birch_sign_farmer", () -> new BlockItem(BIRCH_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FISHERMAN_ITEM = registerItem("birch_sign_fisherman", () -> new BlockItem(BIRCH_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FLETCHER_ITEM = registerItem("birch_sign_fletcher", () -> new BlockItem(BIRCH_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_INN_ITEM = registerItem("birch_sign_inn", () -> new BlockItem(BIRCH_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_LIBRARY_ITEM = registerItem("birch_sign_library", () -> new BlockItem(BIRCH_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_MAP_ITEM = registerItem("birch_sign_map", () -> new BlockItem(BIRCH_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_OPEN_ITEM = registerItem("birch_sign_open", () -> new BlockItem(BIRCH_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_POTION_ITEM = registerItem("birch_sign_potion", () -> new BlockItem(BIRCH_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_SHEPHERD_ITEM = registerItem("birch_sign_shepherd", () -> new BlockItem(BIRCH_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_SHOP_ITEM = registerItem("birch_sign_shop", () -> new BlockItem(BIRCH_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_STONEMASON_ITEM = registerItem("birch_sign_stonemason", () -> new BlockItem(BIRCH_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TANNERY_ITEM = registerItem("birch_sign_tannery", () -> new BlockItem(BIRCH_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TAVERN_ITEM = registerItem("birch_sign_tavern", () -> new BlockItem(BIRCH_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TOOLSMITH_ITEM = registerItem("birch_sign_toolsmith", () -> new BlockItem(BIRCH_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_WEAPONSMITH_ITEM = registerItem("birch_sign_weaponsmith", () -> new BlockItem(BIRCH_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_WELCOME_ITEM = registerItem("birch_sign_welcome", () -> new BlockItem(BIRCH_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_XP_FARM_ITEM = registerItem("birch_sign_xp_farm", () -> new BlockItem(BIRCH_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_0_ITEM = registerItem("birch_trapdoor_0", () -> new BlockItem(BIRCH_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_1_ITEM = registerItem("birch_trapdoor_1", () -> new BlockItem(BIRCH_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_2_ITEM = registerItem("birch_trapdoor_2", () -> new BlockItem(BIRCH_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_CARPET_0_ITEM = registerItem("black_carpet_0", () -> new BlockItem(BLACK_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_CARPET_0A_ITEM = registerItem("black_carpet_0a", () -> new BlockItem(BLACK_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_WOOL_0_ITEM = registerItem("black_wool_0", () -> new BlockItem(BLACK_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLAZE_POWDER_0_ITEM = registerItem("blaze_powder_0", () -> new BlockItem(BLAZE_POWDER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_CARPET_0_ITEM = registerItem("blue_carpet_0", () -> new BlockItem(BLUE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_CARPET_0A_ITEM = registerItem("blue_carpet_0a", () -> new BlockItem(BLUE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_ITEM = registerItem("blue_orchid_0", () -> new BlockItem(BLUE_ORCHID_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_TOP_ITEM = registerItem("blue_orchid_0_top", () -> new BlockItem(BLUE_ORCHID_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_WALL_ITEM = registerItem("blue_orchid_0_wall", () -> new BlockItem(BLUE_ORCHID_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_1_ITEM = registerItem("blue_orchid_1", () -> new BlockItem(BLUE_ORCHID_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_WOOL_0_ITEM = registerItem("blue_wool_0", () -> new BlockItem(BLUE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_0_ITEM = registerItem("bone_0", () -> new BlockItem(BONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_1_ITEM = registerItem("bone_1", () -> new BlockItem(BONE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_1A_ITEM = registerItem("bone_1a", () -> new BlockItem(BONE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_2_ITEM = registerItem("bone_2", () -> new BlockItem(BONE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_0_ITEM = registerItem("book_0", () -> new BlockItem(BOOK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_0A_ITEM = registerItem("book_0a", () -> new BlockItem(BOOK_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_1_ITEM = registerItem("book_1", () -> new BlockItem(BOOK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_10_ITEM = registerItem("book_10", () -> new BlockItem(BOOK_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_11_ITEM = registerItem("book_11", () -> new BlockItem(BOOK_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_12_ITEM = registerItem("book_12", () -> new BlockItem(BOOK_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_13_ITEM = registerItem("book_13", () -> new BlockItem(BOOK_13.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_1A_ITEM = registerItem("book_1a", () -> new BlockItem(BOOK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_2_ITEM = registerItem("book_2", () -> new BlockItem(BOOK_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_2A_ITEM = registerItem("book_2a", () -> new BlockItem(BOOK_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_3_ITEM = registerItem("book_3", () -> new BlockItem(BOOK_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_3A_ITEM = registerItem("book_3a", () -> new BlockItem(BOOK_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_4_ITEM = registerItem("book_4", () -> new BlockItem(BOOK_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_4A_ITEM = registerItem("book_4a", () -> new BlockItem(BOOK_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_5_ITEM = registerItem("book_5", () -> new BlockItem(BOOK_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_5A_ITEM = registerItem("book_5a", () -> new BlockItem(BOOK_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_6_ITEM = registerItem("book_6", () -> new BlockItem(BOOK_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_6A_ITEM = registerItem("book_6a", () -> new BlockItem(BOOK_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_7_ITEM = registerItem("book_7", () -> new BlockItem(BOOK_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_8_ITEM = registerItem("book_8", () -> new BlockItem(BOOK_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_9_ITEM = registerItem("book_9", () -> new BlockItem(BOOK_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_0_ITEM = registerItem("book_and_quill_0", () -> new BlockItem(BOOK_AND_QUILL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_1_ITEM = registerItem("book_and_quill_1", () -> new BlockItem(BOOK_AND_QUILL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_2_ITEM = registerItem("book_and_quill_2", () -> new BlockItem(BOOK_AND_QUILL_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_3_ITEM = registerItem("book_and_quill_3", () -> new BlockItem(BOOK_AND_QUILL_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_4_ITEM = registerItem("book_and_quill_4", () -> new BlockItem(BOOK_AND_QUILL_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_0_ITEM = registerItem("bowl_0", () -> new BlockItem(BOWL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_1_ITEM = registerItem("bowl_1", () -> new BlockItem(BOWL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_2_ITEM = registerItem("bowl_2", () -> new BlockItem(BOWL_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_2A_ITEM = registerItem("bowl_2a", () -> new BlockItem(BOWL_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_3_ITEM = registerItem("bowl_3", () -> new BlockItem(BOWL_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_3A_ITEM = registerItem("bowl_3a", () -> new BlockItem(BOWL_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4_ITEM = registerItem("bowl_4", () -> new BlockItem(BOWL_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4_WALL_ITEM = registerItem("bowl_4_wall", () -> new BlockItem(BOWL_4_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4A_ITEM = registerItem("bowl_4a", () -> new BlockItem(BOWL_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4A_WALL_ITEM = registerItem("bowl_4a_wall", () -> new BlockItem(BOWL_4A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4B_ITEM = registerItem("bowl_4b", () -> new BlockItem(BOWL_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4B_WALL_ITEM = registerItem("bowl_4b_wall", () -> new BlockItem(BOWL_4B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5_ITEM = registerItem("bowl_5", () -> new BlockItem(BOWL_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5A_ITEM = registerItem("bowl_5a", () -> new BlockItem(BOWL_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5B_ITEM = registerItem("bowl_5b", () -> new BlockItem(BOWL_5B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5C_ITEM = registerItem("bowl_5c", () -> new BlockItem(BOWL_5C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_6_ITEM = registerItem("bowl_6", () -> new BlockItem(BOWL_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_7_ITEM = registerItem("bowl_7", () -> new BlockItem(BOWL_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_0_ITEM = registerItem("bread_0", () -> new BlockItem(BREAD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_1_ITEM = registerItem("bread_1", () -> new BlockItem(BREAD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_2_ITEM = registerItem("bread_2", () -> new BlockItem(BREAD_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_3_ITEM = registerItem("bread_3", () -> new BlockItem(BREAD_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_4_ITEM = registerItem("bread_4", () -> new BlockItem(BREAD_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_5_ITEM = registerItem("bread_5", () -> new BlockItem(BREAD_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_6_ITEM = registerItem("bread_6", () -> new BlockItem(BREAD_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_6A_ITEM = registerItem("bread_6a", () -> new BlockItem(BREAD_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BRICK_0_ITEM = registerItem("brick_0", () -> new BlockItem(BRICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_CARPET_0_ITEM = registerItem("brown_carpet_0", () -> new BlockItem(BROWN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_CARPET_0A_ITEM = registerItem("brown_carpet_0a", () -> new BlockItem(BROWN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_WOOL_0_ITEM = registerItem("brown_wool_0", () -> new BlockItem(BROWN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_0_ITEM = registerItem("bucket_0", () -> new BlockItem(BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_1_ITEM = registerItem("bucket_1", () -> new BlockItem(BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_2_ITEM = registerItem("bucket_2", () -> new BlockItem(BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_3_ITEM = registerItem("bucket_3", () -> new BlockItem(BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_COD_0_ITEM = registerItem("bucket_of_cod_0", () -> new BlockItem(BUCKET_OF_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_PUFFERFISH_0_ITEM = registerItem("bucket_of_pufferfish_0", () -> new BlockItem(BUCKET_OF_PUFFERFISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_SALMON_0_ITEM = registerItem("bucket_of_salmon_0", () -> new BlockItem(BUCKET_OF_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_TROPICAL_FISH_0_ITEM = registerItem("bucket_of_tropical_fish_0", () -> new BlockItem(BUCKET_OF_TROPICAL_FISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_TROPICAL_FISH_1_ITEM = registerItem("bucket_of_tropical_fish_1", () -> new BlockItem(BUCKET_OF_TROPICAL_FISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_0_ITEM = registerItem("cactus_0", () -> new BlockItem(CACTUS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_1_ITEM = registerItem("cactus_1", () -> new BlockItem(CACTUS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_2_ITEM = registerItem("cactus_2", () -> new BlockItem(CACTUS_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0_ITEM = registerItem("cake_0", () -> new BlockItem(CAKE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0A_ITEM = registerItem("cake_0a", () -> new BlockItem(CAKE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0B_ITEM = registerItem("cake_0b", () -> new BlockItem(CAKE_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_1_ITEM = registerItem("cake_1", () -> new BlockItem(CAKE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_2_ITEM = registerItem("cake_2", () -> new BlockItem(CAKE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_0_ITEM = registerItem("carrot_0", () -> new BlockItem(CARROT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_1_ITEM = registerItem("carrot_1", () -> new BlockItem(CARROT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_1_TOP_ITEM = registerItem("carrot_1_top", () -> new BlockItem(CARROT_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_2_ITEM = registerItem("carrot_2", () -> new BlockItem(CARROT_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_0_ITEM = registerItem("cartography_table_0", () -> new BlockItem(CARTOGRAPHY_TABLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_0A_ITEM = registerItem("cartography_table_0a", () -> new BlockItem(CARTOGRAPHY_TABLE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_1_ITEM = registerItem("cartography_table_1", () -> new BlockItem(CARTOGRAPHY_TABLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_1A_ITEM = registerItem("cartography_table_1a", () -> new BlockItem(CARTOGRAPHY_TABLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_2_ITEM = registerItem("cartography_table_2", () -> new BlockItem(CARTOGRAPHY_TABLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_0_ITEM = registerItem("cauldron_0", () -> new BlockItem(CAULDRON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_0A_ITEM = registerItem("cauldron_0a", () -> new BlockItem(CAULDRON_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_1_ITEM = registerItem("cauldron_1", () -> new BlockItem(CAULDRON_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_1A_ITEM = registerItem("cauldron_1a", () -> new BlockItem(CAULDRON_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_2_ITEM = registerItem("cauldron_2", () -> new BlockItem(CAULDRON_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_3_ITEM = registerItem("cauldron_3", () -> new BlockItem(CAULDRON_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4_ITEM = registerItem("cauldron_4", () -> new BlockItem(CAULDRON_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4A_ITEM = registerItem("cauldron_4a", () -> new BlockItem(CAULDRON_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4B_ITEM = registerItem("cauldron_4b", () -> new BlockItem(CAULDRON_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4C_ITEM = registerItem("cauldron_4c", () -> new BlockItem(CAULDRON_4C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4D_ITEM = registerItem("cauldron_4d", () -> new BlockItem(CAULDRON_4D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_5_ITEM = registerItem("cauldron_5", () -> new BlockItem(CAULDRON_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_6_ITEM = registerItem("cauldron_6", () -> new BlockItem(CAULDRON_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_0_ITEM = registerItem("chest_0", () -> new BlockItem(CHEST_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_1_ITEM = registerItem("chest_1", () -> new BlockItem(CHEST_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_2_ITEM = registerItem("chest_2", () -> new BlockItem(CHEST_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_2A_ITEM = registerItem("chest_2a", () -> new BlockItem(CHEST_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_3_ITEM = registerItem("chest_3", () -> new BlockItem(CHEST_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_4_ITEM = registerItem("chest_4", () -> new BlockItem(CHEST_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0_ITEM = registerItem("clock_0", () -> new BlockItem(CLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0A_ITEM = registerItem("clock_0a", () -> new BlockItem(CLOCK_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0B_ITEM = registerItem("clock_0b", () -> new BlockItem(CLOCK_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0C_ITEM = registerItem("clock_0c", () -> new BlockItem(CLOCK_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1_ITEM = registerItem("clock_1", () -> new BlockItem(CLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1A_ITEM = registerItem("clock_1a", () -> new BlockItem(CLOCK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1B_ITEM = registerItem("clock_1b", () -> new BlockItem(CLOCK_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1C_ITEM = registerItem("clock_1c", () -> new BlockItem(CLOCK_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COCOA_BEANS_0_ITEM = registerItem("cocoa_beans_0", () -> new BlockItem(COCOA_BEANS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_CHICKEN_0_ITEM = registerItem("cooked_chicken_0", () -> new BlockItem(COOKED_CHICKEN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_COD_0_ITEM = registerItem("cooked_cod_0", () -> new BlockItem(COOKED_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_MUTTON_0_ITEM = registerItem("cooked_mutton_0", () -> new BlockItem(COOKED_MUTTON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_PORKCHOP_0_ITEM = registerItem("cooked_porkchop_0", () -> new BlockItem(COOKED_PORKCHOP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_RABBIT_0_ITEM = registerItem("cooked_rabbit_0", () -> new BlockItem(COOKED_RABBIT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_SALMON_0_ITEM = registerItem("cooked_salmon_0", () -> new BlockItem(COOKED_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_0_ITEM = registerItem("cookie_0", () -> new BlockItem(COOKIE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_1_ITEM = registerItem("cookie_1", () -> new BlockItem(COOKIE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_2_ITEM = registerItem("cookie_2", () -> new BlockItem(COOKIE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_3_ITEM = registerItem("cookie_3", () -> new BlockItem(COOKIE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_ITEM = registerItem("cornflower_0", () -> new BlockItem(CORNFLOWER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_TOP_ITEM = registerItem("cornflower_0_top", () -> new BlockItem(CORNFLOWER_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_WALL_ITEM = registerItem("cornflower_0_wall", () -> new BlockItem(CORNFLOWER_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_0_ITEM = registerItem("crafting_table_0", () -> new BlockItem(CRAFTING_TABLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_0A_ITEM = registerItem("crafting_table_0a", () -> new BlockItem(CRAFTING_TABLE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_1_ITEM = registerItem("crafting_table_1", () -> new BlockItem(CRAFTING_TABLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_1A_ITEM = registerItem("crafting_table_1a", () -> new BlockItem(CRAFTING_TABLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_2_ITEM = registerItem("crafting_table_2", () -> new BlockItem(CRAFTING_TABLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_2A_ITEM = registerItem("crafting_table_2a", () -> new BlockItem(CRAFTING_TABLE_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_3_ITEM = registerItem("crafting_table_3", () -> new BlockItem(CRAFTING_TABLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_3A_ITEM = registerItem("crafting_table_3a", () -> new BlockItem(CRAFTING_TABLE_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_4_ITEM = registerItem("crafting_table_4", () -> new BlockItem(CRAFTING_TABLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_4A_ITEM = registerItem("crafting_table_4a", () -> new BlockItem(CRAFTING_TABLE_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_5_ITEM = registerItem("crafting_table_5", () -> new BlockItem(CRAFTING_TABLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_5A_ITEM = registerItem("crafting_table_5a", () -> new BlockItem(CRAFTING_TABLE_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_6_ITEM = registerItem("crafting_table_6", () -> new BlockItem(CRAFTING_TABLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_6A_ITEM = registerItem("crafting_table_6a", () -> new BlockItem(CRAFTING_TABLE_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_7_ITEM = registerItem("crafting_table_7", () -> new BlockItem(CRAFTING_TABLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_7A_ITEM = registerItem("crafting_table_7a", () -> new BlockItem(CRAFTING_TABLE_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_0_ITEM = registerItem("creeper_head_0", () -> new BlockItem(CREEPER_HEAD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_1_ITEM = registerItem("creeper_head_1", () -> new BlockItem(CREEPER_HEAD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_2_ITEM = registerItem("creeper_head_2", () -> new BlockItem(CREEPER_HEAD_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_CARPET_0_ITEM = registerItem("cyan_carpet_0", () -> new BlockItem(CYAN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_CARPET_0A_ITEM = registerItem("cyan_carpet_0a", () -> new BlockItem(CYAN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_WOOL_0_ITEM = registerItem("cyan_wool_0", () -> new BlockItem(CYAN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_ITEM = registerItem("dandelion_0", () -> new BlockItem(DANDELION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_TOP_ITEM = registerItem("dandelion_0_top", () -> new BlockItem(DANDELION_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_WALL_ITEM = registerItem("dandelion_0_wall", () -> new BlockItem(DANDELION_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_1_ITEM = registerItem("dandelion_1", () -> new BlockItem(DANDELION_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_2_ITEM = registerItem("dandelion_2", () -> new BlockItem(DANDELION_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_FENCE_0_ITEM = registerItem("dark_oak_fence_0", () -> new BlockItem(DARK_OAK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_FENCE_1_ITEM = registerItem("dark_oak_fence_1", () -> new BlockItem(DARK_OAK_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_ARMORER_ITEM = registerItem("dark_oak_sign_armorer", () -> new BlockItem(DARK_OAK_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BAKERY_ITEM = registerItem("dark_oak_sign_bakery", () -> new BlockItem(DARK_OAK_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BAR_ITEM = registerItem("dark_oak_sign_bar", () -> new BlockItem(DARK_OAK_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BLACKSMITH_ITEM = registerItem("dark_oak_sign_blacksmith", () -> new BlockItem(DARK_OAK_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BUTCHER_ITEM = registerItem("dark_oak_sign_butcher", () -> new BlockItem(DARK_OAK_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_CLERIC_ITEM = registerItem("dark_oak_sign_cleric", () -> new BlockItem(DARK_OAK_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_COFFEE_ITEM = registerItem("dark_oak_sign_coffee", () -> new BlockItem(DARK_OAK_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_ENCHANT_ITEM = registerItem("dark_oak_sign_enchant", () -> new BlockItem(DARK_OAK_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FARMER_ITEM = registerItem("dark_oak_sign_farmer", () -> new BlockItem(DARK_OAK_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FISHERMAN_ITEM = registerItem("dark_oak_sign_fisherman", () -> new BlockItem(DARK_OAK_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FLETCHER_ITEM = registerItem("dark_oak_sign_fletcher", () -> new BlockItem(DARK_OAK_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_INN_ITEM = registerItem("dark_oak_sign_inn", () -> new BlockItem(DARK_OAK_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_LIBRARY_ITEM = registerItem("dark_oak_sign_library", () -> new BlockItem(DARK_OAK_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_MAP_ITEM = registerItem("dark_oak_sign_map", () -> new BlockItem(DARK_OAK_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_OPEN_ITEM = registerItem("dark_oak_sign_open", () -> new BlockItem(DARK_OAK_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_POTION_ITEM = registerItem("dark_oak_sign_potion", () -> new BlockItem(DARK_OAK_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_SHEPHERD_ITEM = registerItem("dark_oak_sign_shepherd", () -> new BlockItem(DARK_OAK_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_SHOP_ITEM = registerItem("dark_oak_sign_shop", () -> new BlockItem(DARK_OAK_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_STONEMASON_ITEM = registerItem("dark_oak_sign_stonemason", () -> new BlockItem(DARK_OAK_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TANNERY_ITEM = registerItem("dark_oak_sign_tannery", () -> new BlockItem(DARK_OAK_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TAVERN_ITEM = registerItem("dark_oak_sign_tavern", () -> new BlockItem(DARK_OAK_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TOOLSMITH_ITEM = registerItem("dark_oak_sign_toolsmith", () -> new BlockItem(DARK_OAK_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_WEAPONSMITH_ITEM = registerItem("dark_oak_sign_weaponsmith", () -> new BlockItem(DARK_OAK_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_WELCOME_ITEM = registerItem("dark_oak_sign_welcome", () -> new BlockItem(DARK_OAK_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_XP_FARM_ITEM = registerItem("dark_oak_sign_xp_farm", () -> new BlockItem(DARK_OAK_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> EGG_1_ITEM = registerItem("egg_1", () -> new BlockItem(EGG_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_0_ITEM = registerItem("enchanted_book_0", () -> new BlockItem(ENCHANTED_BOOK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_1_ITEM = registerItem("enchanted_book_1", () -> new BlockItem(ENCHANTED_BOOK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_2_ITEM = registerItem("enchanted_book_2", () -> new BlockItem(ENCHANTED_BOOK_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_GOLDEN_APPLE_0_ITEM = registerItem("enchanted_golden_apple_0", () -> new BlockItem(ENCHANTED_GOLDEN_APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_ITEM = registerItem("fern_0", () -> new BlockItem(FERN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_TOP_ITEM = registerItem("fern_0_top", () -> new BlockItem(FERN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_WALL_ITEM = registerItem("fern_0_wall", () -> new BlockItem(FERN_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_1_ITEM = registerItem("fern_1", () -> new BlockItem(FERN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_2_ITEM = registerItem("fern_2", () -> new BlockItem(FERN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_3_ITEM = registerItem("fern_3", () -> new BlockItem(FERN_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_4_ITEM = registerItem("fern_4", () -> new BlockItem(FERN_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0_ITEM = registerItem("flower_pot_0", () -> new BlockItem(FLOWER_POT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0A_ITEM = registerItem("flower_pot_0a", () -> new BlockItem(FLOWER_POT_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0B_ITEM = registerItem("flower_pot_0b", () -> new BlockItem(FLOWER_POT_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_1_ITEM = registerItem("flower_pot_1", () -> new BlockItem(FLOWER_POT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_0_ITEM = registerItem("glass_bottle_0", () -> new BlockItem(GLASS_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_1_ITEM = registerItem("glass_bottle_1", () -> new BlockItem(GLASS_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_10_ITEM = registerItem("glass_bottle_10", () -> new BlockItem(GLASS_BOTTLE_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_11_ITEM = registerItem("glass_bottle_11", () -> new BlockItem(GLASS_BOTTLE_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_12_ITEM = registerItem("glass_bottle_12", () -> new BlockItem(GLASS_BOTTLE_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_1A_ITEM = registerItem("glass_bottle_1a", () -> new BlockItem(GLASS_BOTTLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_2_ITEM = registerItem("glass_bottle_2", () -> new BlockItem(GLASS_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_2A_ITEM = registerItem("glass_bottle_2a", () -> new BlockItem(GLASS_BOTTLE_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_3_ITEM = registerItem("glass_bottle_3", () -> new BlockItem(GLASS_BOTTLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_4_ITEM = registerItem("glass_bottle_4", () -> new BlockItem(GLASS_BOTTLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_5_ITEM = registerItem("glass_bottle_5", () -> new BlockItem(GLASS_BOTTLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_6_ITEM = registerItem("glass_bottle_6", () -> new BlockItem(GLASS_BOTTLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_7_ITEM = registerItem("glass_bottle_7", () -> new BlockItem(GLASS_BOTTLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_8_ITEM = registerItem("glass_bottle_8", () -> new BlockItem(GLASS_BOTTLE_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_9_ITEM = registerItem("glass_bottle_9", () -> new BlockItem(GLASS_BOTTLE_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLISTERING_MELON_SLICE_0_ITEM = registerItem("glistering_melon_slice_0", () -> new BlockItem(GLISTERING_MELON_SLICE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_0_ITEM = registerItem("glow_berries_0", () -> new BlockItem(GLOW_BERRIES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_1_ITEM = registerItem("glow_berries_1", () -> new BlockItem(GLOW_BERRIES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_1_TOP_ITEM = registerItem("glow_berries_1_top", () -> new BlockItem(GLOW_BERRIES_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOWSTONE_0_ITEM = registerItem("glowstone_0", () -> new BlockItem(GLOWSTONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOWSTONE_DUST_0_ITEM = registerItem("glowstone_dust_0", () -> new BlockItem(GLOWSTONE_DUST_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_BLOCK_0_ITEM = registerItem("gold_block_0", () -> new BlockItem(GOLD_BLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_BLOCK_1_ITEM = registerItem("gold_block_1", () -> new BlockItem(GOLD_BLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_INGOT_0_ITEM = registerItem("gold_ingot_0", () -> new BlockItem(GOLD_INGOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLDEN_APPLE_0_ITEM = registerItem("golden_apple_0", () -> new BlockItem(GOLDEN_APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLDEN_CARROT_0_ITEM = registerItem("golden_carrot_0", () -> new BlockItem(GOLDEN_CARROT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_ITEM = registerItem("grass_0", () -> new BlockItem(GRASS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_TOP_ITEM = registerItem("grass_0_top", () -> new BlockItem(GRASS_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_WALL_ITEM = registerItem("grass_0_wall", () -> new BlockItem(GRASS_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_1_ITEM = registerItem("grass_1", () -> new BlockItem(GRASS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_2_ITEM = registerItem("grass_2", () -> new BlockItem(GRASS_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_3_ITEM = registerItem("grass_3", () -> new BlockItem(GRASS_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_4_ITEM = registerItem("grass_4", () -> new BlockItem(GRASS_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_5_ITEM = registerItem("grass_5", () -> new BlockItem(GRASS_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_6_ITEM = registerItem("grass_6", () -> new BlockItem(GRASS_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_CARPET_0_ITEM = registerItem("gray_carpet_0", () -> new BlockItem(GRAY_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_CARPET_0A_ITEM = registerItem("gray_carpet_0a", () -> new BlockItem(GRAY_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_WOOL_0_ITEM = registerItem("gray_wool_0", () -> new BlockItem(GRAY_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_CARPET_0_ITEM = registerItem("green_carpet_0", () -> new BlockItem(GREEN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_CARPET_0A_ITEM = registerItem("green_carpet_0a", () -> new BlockItem(GREEN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_WOOL_0_ITEM = registerItem("green_wool_0", () -> new BlockItem(GREEN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GUNPOWDER_0_ITEM = registerItem("gunpowder_0", () -> new BlockItem(GUNPOWDER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HEAVY_WEIGHTED_PRESSURE_PLATE_0_ITEM = registerItem("heavy_weighted_pressure_plate_0", () -> new BlockItem(HEAVY_WEIGHTED_PRESSURE_PLATE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_0_ITEM = registerItem("honey_bottle_0", () -> new BlockItem(HONEY_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_1_ITEM = registerItem("honey_bottle_1", () -> new BlockItem(HONEY_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_2_ITEM = registerItem("honey_bottle_2", () -> new BlockItem(HONEY_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_BARS_0_ITEM = registerItem("iron_bars_0", () -> new BlockItem(IRON_BARS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_BARS_1_ITEM = registerItem("iron_bars_1", () -> new BlockItem(IRON_BARS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_INGOT_0_ITEM = registerItem("iron_ingot_0", () -> new BlockItem(IRON_INGOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_0_ITEM = registerItem("item_frame_0", () -> new BlockItem(ITEM_FRAME_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_1_ITEM = registerItem("item_frame_1", () -> new BlockItem(ITEM_FRAME_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_1A_ITEM = registerItem("item_frame_1a", () -> new BlockItem(ITEM_FRAME_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_FENCE_0_ITEM = registerItem("jungle_fence_0", () -> new BlockItem(JUNGLE_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_FENCE_1_ITEM = registerItem("jungle_fence_1", () -> new BlockItem(JUNGLE_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_LEAVES_0_ITEM = registerItem("jungle_leaves_0", () -> new BlockItem(JUNGLE_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_LEAVES_1_ITEM = registerItem("jungle_leaves_1", () -> new BlockItem(JUNGLE_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_0_ITEM = registerItem("jungle_sapling_0", () -> new BlockItem(JUNGLE_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_1_ITEM = registerItem("jungle_sapling_1", () -> new BlockItem(JUNGLE_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_2_ITEM = registerItem("jungle_sapling_2", () -> new BlockItem(JUNGLE_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_3_ITEM = registerItem("jungle_sapling_3", () -> new BlockItem(JUNGLE_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_4_ITEM = registerItem("jungle_sapling_4", () -> new BlockItem(JUNGLE_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_ARMORER_ITEM = registerItem("jungle_sign_armorer", () -> new BlockItem(JUNGLE_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BAKERY_ITEM = registerItem("jungle_sign_bakery", () -> new BlockItem(JUNGLE_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BAR_ITEM = registerItem("jungle_sign_bar", () -> new BlockItem(JUNGLE_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BLACKSMITH_ITEM = registerItem("jungle_sign_blacksmith", () -> new BlockItem(JUNGLE_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BUTCHER_ITEM = registerItem("jungle_sign_butcher", () -> new BlockItem(JUNGLE_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_CLERIC_ITEM = registerItem("jungle_sign_cleric", () -> new BlockItem(JUNGLE_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_COFFEE_ITEM = registerItem("jungle_sign_coffee", () -> new BlockItem(JUNGLE_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_ENCHANT_ITEM = registerItem("jungle_sign_enchant", () -> new BlockItem(JUNGLE_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FARMER_ITEM = registerItem("jungle_sign_farmer", () -> new BlockItem(JUNGLE_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FISHERMAN_ITEM = registerItem("jungle_sign_fisherman", () -> new BlockItem(JUNGLE_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FLETCHER_ITEM = registerItem("jungle_sign_fletcher", () -> new BlockItem(JUNGLE_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_INN_ITEM = registerItem("jungle_sign_inn", () -> new BlockItem(JUNGLE_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_LIBRARY_ITEM = registerItem("jungle_sign_library", () -> new BlockItem(JUNGLE_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_MAP_ITEM = registerItem("jungle_sign_map", () -> new BlockItem(JUNGLE_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_OPEN_ITEM = registerItem("jungle_sign_open", () -> new BlockItem(JUNGLE_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_POTION_ITEM = registerItem("jungle_sign_potion", () -> new BlockItem(JUNGLE_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_SHEPHERD_ITEM = registerItem("jungle_sign_shepherd", () -> new BlockItem(JUNGLE_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_SHOP_ITEM = registerItem("jungle_sign_shop", () -> new BlockItem(JUNGLE_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_STONEMASON_ITEM = registerItem("jungle_sign_stonemason", () -> new BlockItem(JUNGLE_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TANNERY_ITEM = registerItem("jungle_sign_tannery", () -> new BlockItem(JUNGLE_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TAVERN_ITEM = registerItem("jungle_sign_tavern", () -> new BlockItem(JUNGLE_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TOOLSMITH_ITEM = registerItem("jungle_sign_toolsmith", () -> new BlockItem(JUNGLE_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_WEAPONSMITH_ITEM = registerItem("jungle_sign_weaponsmith", () -> new BlockItem(JUNGLE_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_WELCOME_ITEM = registerItem("jungle_sign_welcome", () -> new BlockItem(JUNGLE_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_XP_FARM_ITEM = registerItem("jungle_sign_xp_farm", () -> new BlockItem(JUNGLE_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_0_ITEM = registerItem("lantern_0", () -> new BlockItem(LANTERN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_0_TOP_ITEM = registerItem("lantern_0_top", () -> new BlockItem(LANTERN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1_ITEM = registerItem("lantern_1", () -> new BlockItem(LANTERN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1A_ITEM = registerItem("lantern_1a", () -> new BlockItem(LANTERN_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1B_ITEM = registerItem("lantern_1b", () -> new BlockItem(LANTERN_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2_ITEM = registerItem("lantern_2", () -> new BlockItem(LANTERN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2A_ITEM = registerItem("lantern_2a", () -> new BlockItem(LANTERN_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2B_ITEM = registerItem("lantern_2b", () -> new BlockItem(LANTERN_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3_ITEM = registerItem("lantern_3", () -> new BlockItem(LANTERN_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3A_ITEM = registerItem("lantern_3a", () -> new BlockItem(LANTERN_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3B_ITEM = registerItem("lantern_3b", () -> new BlockItem(LANTERN_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LAVA_BUCKET_0_ITEM = registerItem("lava_bucket_0", () -> new BlockItem(LAVA_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0_ITEM = registerItem("leather_0", () -> new BlockItem(LEATHER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0_WALL_ITEM = registerItem("leather_0_wall", () -> new BlockItem(LEATHER_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0A_ITEM = registerItem("leather_0a", () -> new BlockItem(LEATHER_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0A_WALL_ITEM = registerItem("leather_0a_wall", () -> new BlockItem(LEATHER_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_1_ITEM = registerItem("leather_1", () -> new BlockItem(LEATHER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_2_ITEM = registerItem("leather_2", () -> new BlockItem(LEATHER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_CARPET_0_ITEM = registerItem("light_blue_carpet_0", () -> new BlockItem(LIGHT_BLUE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_CARPET_0A_ITEM = registerItem("light_blue_carpet_0a", () -> new BlockItem(LIGHT_BLUE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_WOOL_0_ITEM = registerItem("light_blue_wool_0", () -> new BlockItem(LIGHT_BLUE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_CARPET_0_ITEM = registerItem("light_gray_carpet_0", () -> new BlockItem(LIGHT_GRAY_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_CARPET_0A_ITEM = registerItem("light_gray_carpet_0a", () -> new BlockItem(LIGHT_GRAY_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_WOOL_0_ITEM = registerItem("light_gray_wool_0", () -> new BlockItem(LIGHT_GRAY_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_WEIGHTED_PRESSURE_PLATE_0_ITEM = registerItem("light_weighted_pressure_plate_0", () -> new BlockItem(LIGHT_WEIGHTED_PRESSURE_PLATE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LILAC_0_ITEM = registerItem("lilac_0", () -> new BlockItem(LILAC_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LILY_OF_THE_VALLEY_0_ITEM = registerItem("lily_of_the_valley_0", () -> new BlockItem(LILY_OF_THE_VALLEY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_CARPET_0_ITEM = registerItem("lime_carpet_0", () -> new BlockItem(LIME_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_CARPET_0A_ITEM = registerItem("lime_carpet_0a", () -> new BlockItem(LIME_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_WOOL_0_ITEM = registerItem("lime_wool_0", () -> new BlockItem(LIME_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LINGERING_POTION_0_ITEM = registerItem("lingering_potion_0", () -> new BlockItem(LINGERING_POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_CARPET_0_ITEM = registerItem("magenta_carpet_0", () -> new BlockItem(MAGENTA_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_CARPET_0A_ITEM = registerItem("magenta_carpet_0a", () -> new BlockItem(MAGENTA_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_WOOL_0_ITEM = registerItem("magenta_wool_0", () -> new BlockItem(MAGENTA_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MELON_SEEDS_0_ITEM = registerItem("melon_seeds_0", () -> new BlockItem(MELON_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MELON_SLICE_0_ITEM = registerItem("melon_slice_0", () -> new BlockItem(MELON_SLICE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_0_ITEM = registerItem("milk_bucket_0", () -> new BlockItem(MILK_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_1_ITEM = registerItem("milk_bucket_1", () -> new BlockItem(MILK_BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_2_ITEM = registerItem("milk_bucket_2", () -> new BlockItem(MILK_BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_3_ITEM = registerItem("milk_bucket_3", () -> new BlockItem(MILK_BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4_ITEM = registerItem("milk_bucket_4", () -> new BlockItem(MILK_BUCKET_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4A_ITEM = registerItem("milk_bucket_4a", () -> new BlockItem(MILK_BUCKET_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4B_ITEM = registerItem("milk_bucket_4b", () -> new BlockItem(MILK_BUCKET_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_5_ITEM = registerItem("milk_bucket_5", () -> new BlockItem(MILK_BUCKET_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_6_ITEM = registerItem("milk_bucket_6", () -> new BlockItem(MILK_BUCKET_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_7_ITEM = registerItem("milk_bucket_7", () -> new BlockItem(MILK_BUCKET_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MUSHROOM_STEW_0_ITEM = registerItem("mushroom_stew_0", () -> new BlockItem(MUSHROOM_STEW_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_BRICK_0_ITEM = registerItem("nether_brick_0", () -> new BlockItem(NETHER_BRICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_BRICK_FENCE_0_ITEM = registerItem("nether_brick_fence_0", () -> new BlockItem(NETHER_BRICK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_WART_0_ITEM = registerItem("nether_wart_0", () -> new BlockItem(NETHER_WART_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_WART_1_ITEM = registerItem("nether_wart_1", () -> new BlockItem(NETHER_WART_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_FENCE_0_ITEM = registerItem("oak_fence_0", () -> new BlockItem(OAK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_FENCE_1_ITEM = registerItem("oak_fence_1", () -> new BlockItem(OAK_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_0_ITEM = registerItem("oak_leaves_0", () -> new BlockItem(OAK_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_1_ITEM = registerItem("oak_leaves_1", () -> new BlockItem(OAK_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_2_ITEM = registerItem("oak_leaves_2", () -> new BlockItem(OAK_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_2A_ITEM = registerItem("oak_leaves_2a", () -> new BlockItem(OAK_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_0_ITEM = registerItem("oak_log_0", () -> new BlockItem(OAK_LOG_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_1_ITEM = registerItem("oak_log_1", () -> new BlockItem(OAK_LOG_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_2_ITEM = registerItem("oak_log_2", () -> new BlockItem(OAK_LOG_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_ITEM = registerItem("oak_sapling_0", () -> new BlockItem(OAK_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_TOP_ITEM = registerItem("oak_sapling_0_top", () -> new BlockItem(OAK_SAPLING_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_WALL_ITEM = registerItem("oak_sapling_0_wall", () -> new BlockItem(OAK_SAPLING_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_ITEM = registerItem("oak_sapling_1", () -> new BlockItem(OAK_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_TOP_ITEM = registerItem("oak_sapling_1_top", () -> new BlockItem(OAK_SAPLING_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_WALL_ITEM = registerItem("oak_sapling_1_wall", () -> new BlockItem(OAK_SAPLING_1_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_ITEM = registerItem("oak_sapling_2", () -> new BlockItem(OAK_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_TOP_ITEM = registerItem("oak_sapling_2_top", () -> new BlockItem(OAK_SAPLING_2_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_WALL_ITEM = registerItem("oak_sapling_2_wall", () -> new BlockItem(OAK_SAPLING_2_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_ITEM = registerItem("oak_sapling_3", () -> new BlockItem(OAK_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_TOP_ITEM = registerItem("oak_sapling_3_top", () -> new BlockItem(OAK_SAPLING_3_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_WALL_ITEM = registerItem("oak_sapling_3_wall", () -> new BlockItem(OAK_SAPLING_3_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_4_ITEM = registerItem("oak_sapling_4", () -> new BlockItem(OAK_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_5_ITEM = registerItem("oak_sapling_5", () -> new BlockItem(OAK_SAPLING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_6_ITEM = registerItem("oak_sapling_6", () -> new BlockItem(OAK_SAPLING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_7_ITEM = registerItem("oak_sapling_7", () -> new BlockItem(OAK_SAPLING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_8_ITEM = registerItem("oak_sapling_8", () -> new BlockItem(OAK_SAPLING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_9_ITEM = registerItem("oak_sapling_9", () -> new BlockItem(OAK_SAPLING_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_0_ITEM = registerItem("oak_sign_0", () -> new BlockItem(OAK_SIGN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_1_ITEM = registerItem("oak_sign_1", () -> new BlockItem(OAK_SIGN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_2_ITEM = registerItem("oak_sign_2", () -> new BlockItem(OAK_SIGN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_ARMORER_ITEM = registerItem("oak_sign_armorer", () -> new BlockItem(OAK_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BAKERY_ITEM = registerItem("oak_sign_bakery", () -> new BlockItem(OAK_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BAR_ITEM = registerItem("oak_sign_bar", () -> new BlockItem(OAK_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BLACKSMITH_ITEM = registerItem("oak_sign_blacksmith", () -> new BlockItem(OAK_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BUTCHER_ITEM = registerItem("oak_sign_butcher", () -> new BlockItem(OAK_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_CLERIC_ITEM = registerItem("oak_sign_cleric", () -> new BlockItem(OAK_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_COFFEE_ITEM = registerItem("oak_sign_coffee", () -> new BlockItem(OAK_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_ENCHANT_ITEM = registerItem("oak_sign_enchant", () -> new BlockItem(OAK_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FARMER_ITEM = registerItem("oak_sign_farmer", () -> new BlockItem(OAK_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FISHERMAN_ITEM = registerItem("oak_sign_fisherman", () -> new BlockItem(OAK_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FLETCHER_ITEM = registerItem("oak_sign_fletcher", () -> new BlockItem(OAK_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_INN_ITEM = registerItem("oak_sign_inn", () -> new BlockItem(OAK_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_LIBRARY_ITEM = registerItem("oak_sign_library", () -> new BlockItem(OAK_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_MAP_ITEM = registerItem("oak_sign_map", () -> new BlockItem(OAK_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_OPEN_ITEM = registerItem("oak_sign_open", () -> new BlockItem(OAK_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_POTION_ITEM = registerItem("oak_sign_potion", () -> new BlockItem(OAK_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_SHEPHERD_ITEM = registerItem("oak_sign_shepherd", () -> new BlockItem(OAK_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_SHOP_ITEM = registerItem("oak_sign_shop", () -> new BlockItem(OAK_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_STONEMASON_ITEM = registerItem("oak_sign_stonemason", () -> new BlockItem(OAK_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TANNERY_ITEM = registerItem("oak_sign_tannery", () -> new BlockItem(OAK_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TAVERN_ITEM = registerItem("oak_sign_tavern", () -> new BlockItem(OAK_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TOOLSMITH_ITEM = registerItem("oak_sign_toolsmith", () -> new BlockItem(OAK_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_WEAPONSMITH_ITEM = registerItem("oak_sign_weaponsmith", () -> new BlockItem(OAK_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_WELCOME_ITEM = registerItem("oak_sign_welcome", () -> new BlockItem(OAK_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_XP_FARM_ITEM = registerItem("oak_sign_xp_farm", () -> new BlockItem(OAK_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_0_ITEM = registerItem("oak_trapdoor_0", () -> new BlockItem(OAK_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_1_ITEM = registerItem("oak_trapdoor_1", () -> new BlockItem(OAK_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_2_ITEM = registerItem("oak_trapdoor_2", () -> new BlockItem(OAK_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_CARPET_0_ITEM = registerItem("orange_carpet_0", () -> new BlockItem(ORANGE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_CARPET_0A_ITEM = registerItem("orange_carpet_0a", () -> new BlockItem(ORANGE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0_ITEM = registerItem("orange_tulip_0", () -> new BlockItem(ORANGE_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0_WALL_ITEM = registerItem("orange_tulip_0_wall", () -> new BlockItem(ORANGE_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0A_ITEM = registerItem("orange_tulip_0a", () -> new BlockItem(ORANGE_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0A_WALL_ITEM = registerItem("orange_tulip_0a_wall", () -> new BlockItem(ORANGE_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_WOOL_0_ITEM = registerItem("orange_wool_0", () -> new BlockItem(ORANGE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_ITEM = registerItem("oxeye_daisy_0", () -> new BlockItem(OXEYE_DAISY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_TOP_ITEM = registerItem("oxeye_daisy_0_top", () -> new BlockItem(OXEYE_DAISY_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_WALL_ITEM = registerItem("oxeye_daisy_0_wall", () -> new BlockItem(OXEYE_DAISY_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0_ITEM = registerItem("painting_0", () -> new BlockItem(PAINTING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0A_ITEM = registerItem("painting_0a", () -> new BlockItem(PAINTING_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0B_ITEM = registerItem("painting_0b", () -> new BlockItem(PAINTING_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0C_ITEM = registerItem("painting_0c", () -> new BlockItem(PAINTING_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0D_ITEM = registerItem("painting_0d", () -> new BlockItem(PAINTING_0D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1_ITEM = registerItem("painting_1", () -> new BlockItem(PAINTING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1A_ITEM = registerItem("painting_1a", () -> new BlockItem(PAINTING_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1B_ITEM = registerItem("painting_1b", () -> new BlockItem(PAINTING_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1C_ITEM = registerItem("painting_1c", () -> new BlockItem(PAINTING_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1D_ITEM = registerItem("painting_1d", () -> new BlockItem(PAINTING_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2_ITEM = registerItem("painting_2", () -> new BlockItem(PAINTING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2A_ITEM = registerItem("painting_2a", () -> new BlockItem(PAINTING_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2B_ITEM = registerItem("painting_2b", () -> new BlockItem(PAINTING_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2C_ITEM = registerItem("painting_2c", () -> new BlockItem(PAINTING_2C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2D_ITEM = registerItem("painting_2d", () -> new BlockItem(PAINTING_2D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2E_ITEM = registerItem("painting_2e", () -> new BlockItem(PAINTING_2E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2F_ITEM = registerItem("painting_2f", () -> new BlockItem(PAINTING_2F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3_ITEM = registerItem("painting_3", () -> new BlockItem(PAINTING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3A_ITEM = registerItem("painting_3a", () -> new BlockItem(PAINTING_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3B_ITEM = registerItem("painting_3b", () -> new BlockItem(PAINTING_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3C_ITEM = registerItem("painting_3c", () -> new BlockItem(PAINTING_3C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4_ITEM = registerItem("painting_4", () -> new BlockItem(PAINTING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4A_ITEM = registerItem("painting_4a", () -> new BlockItem(PAINTING_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4B_ITEM = registerItem("painting_4b", () -> new BlockItem(PAINTING_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4C_ITEM = registerItem("painting_4c", () -> new BlockItem(PAINTING_4C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4D_ITEM = registerItem("painting_4d", () -> new BlockItem(PAINTING_4D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4E_ITEM = registerItem("painting_4e", () -> new BlockItem(PAINTING_4E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4F_ITEM = registerItem("painting_4f", () -> new BlockItem(PAINTING_4F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4G_ITEM = registerItem("painting_4g", () -> new BlockItem(PAINTING_4G.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4H_ITEM = registerItem("painting_4h", () -> new BlockItem(PAINTING_4H.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4I_ITEM = registerItem("painting_4i", () -> new BlockItem(PAINTING_4I.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4J_ITEM = registerItem("painting_4j", () -> new BlockItem(PAINTING_4J.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4K_ITEM = registerItem("painting_4k", () -> new BlockItem(PAINTING_4K.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5_ITEM = registerItem("painting_5", () -> new BlockItem(PAINTING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5A_ITEM = registerItem("painting_5a", () -> new BlockItem(PAINTING_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5B_ITEM = registerItem("painting_5b", () -> new BlockItem(PAINTING_5B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5C_ITEM = registerItem("painting_5c", () -> new BlockItem(PAINTING_5C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6_ITEM = registerItem("painting_6", () -> new BlockItem(PAINTING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6A_ITEM = registerItem("painting_6a", () -> new BlockItem(PAINTING_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6B_ITEM = registerItem("painting_6b", () -> new BlockItem(PAINTING_6B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6C_ITEM = registerItem("painting_6c", () -> new BlockItem(PAINTING_6C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6D_ITEM = registerItem("painting_6d", () -> new BlockItem(PAINTING_6D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6E_ITEM = registerItem("painting_6e", () -> new BlockItem(PAINTING_6E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6F_ITEM = registerItem("painting_6f", () -> new BlockItem(PAINTING_6F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_7_ITEM = registerItem("painting_7", () -> new BlockItem(PAINTING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_7A_ITEM = registerItem("painting_7a", () -> new BlockItem(PAINTING_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_8_ITEM = registerItem("painting_8", () -> new BlockItem(PAINTING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_0_ITEM = registerItem("painting_decor_0", () -> new BlockItem(PAINTING_DECOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_1_ITEM = registerItem("painting_decor_1", () -> new BlockItem(PAINTING_DECOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10_ITEM = registerItem("painting_decor_10", () -> new BlockItem(PAINTING_DECOR_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10A_ITEM = registerItem("painting_decor_10a", () -> new BlockItem(PAINTING_DECOR_10A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10B_ITEM = registerItem("painting_decor_10b", () -> new BlockItem(PAINTING_DECOR_10B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_11_ITEM = registerItem("painting_decor_11", () -> new BlockItem(PAINTING_DECOR_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_11A_ITEM = registerItem("painting_decor_11a", () -> new BlockItem(PAINTING_DECOR_11A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_12_ITEM = registerItem("painting_decor_12", () -> new BlockItem(PAINTING_DECOR_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_13_ITEM = registerItem("painting_decor_13", () -> new BlockItem(PAINTING_DECOR_13.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14_ITEM = registerItem("painting_decor_14", () -> new BlockItem(PAINTING_DECOR_14.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14_TOP_ITEM = registerItem("painting_decor_14_top", () -> new BlockItem(PAINTING_DECOR_14_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14A_ITEM = registerItem("painting_decor_14a", () -> new BlockItem(PAINTING_DECOR_14A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14A_TOP_ITEM = registerItem("painting_decor_14a_top", () -> new BlockItem(PAINTING_DECOR_14A_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14B_ITEM = registerItem("painting_decor_14b", () -> new BlockItem(PAINTING_DECOR_14B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14B_TOP_ITEM = registerItem("painting_decor_14b_top", () -> new BlockItem(PAINTING_DECOR_14B_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14C_ITEM = registerItem("painting_decor_14c", () -> new BlockItem(PAINTING_DECOR_14C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14C_TOP_ITEM = registerItem("painting_decor_14c_top", () -> new BlockItem(PAINTING_DECOR_14C_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14D_ITEM = registerItem("painting_decor_14d", () -> new BlockItem(PAINTING_DECOR_14D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14D_TOP_ITEM = registerItem("painting_decor_14d_top", () -> new BlockItem(PAINTING_DECOR_14D_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14E_ITEM = registerItem("painting_decor_14e", () -> new BlockItem(PAINTING_DECOR_14E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14E_TOP_ITEM = registerItem("painting_decor_14e_top", () -> new BlockItem(PAINTING_DECOR_14E_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14F_ITEM = registerItem("painting_decor_14f", () -> new BlockItem(PAINTING_DECOR_14F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14F_TOP_ITEM = registerItem("painting_decor_14f_top", () -> new BlockItem(PAINTING_DECOR_14F_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15_ITEM = registerItem("painting_decor_15", () -> new BlockItem(PAINTING_DECOR_15.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15A_ITEM = registerItem("painting_decor_15a", () -> new BlockItem(PAINTING_DECOR_15A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15B_ITEM = registerItem("painting_decor_15b", () -> new BlockItem(PAINTING_DECOR_15B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15C_ITEM = registerItem("painting_decor_15c", () -> new BlockItem(PAINTING_DECOR_15C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_16_ITEM = registerItem("painting_decor_16", () -> new BlockItem(PAINTING_DECOR_16.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_16A_ITEM = registerItem("painting_decor_16a", () -> new BlockItem(PAINTING_DECOR_16A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_1A_ITEM = registerItem("painting_decor_1a", () -> new BlockItem(PAINTING_DECOR_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_2_ITEM = registerItem("painting_decor_2", () -> new BlockItem(PAINTING_DECOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_20_ITEM = registerItem("painting_decor_20", () -> new BlockItem(PAINTING_DECOR_20.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_20A_ITEM = registerItem("painting_decor_20a", () -> new BlockItem(PAINTING_DECOR_20A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_3_ITEM = registerItem("painting_decor_3", () -> new BlockItem(PAINTING_DECOR_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30_ITEM = registerItem("painting_decor_30", () -> new BlockItem(PAINTING_DECOR_30.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30A_ITEM = registerItem("painting_decor_30a", () -> new BlockItem(PAINTING_DECOR_30A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30B_ITEM = registerItem("painting_decor_30b", () -> new BlockItem(PAINTING_DECOR_30B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31_ITEM = registerItem("painting_decor_31", () -> new BlockItem(PAINTING_DECOR_31.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31A_ITEM = registerItem("painting_decor_31a", () -> new BlockItem(PAINTING_DECOR_31A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31B_ITEM = registerItem("painting_decor_31b", () -> new BlockItem(PAINTING_DECOR_31B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32_ITEM = registerItem("painting_decor_32", () -> new BlockItem(PAINTING_DECOR_32.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32A_ITEM = registerItem("painting_decor_32a", () -> new BlockItem(PAINTING_DECOR_32A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32B_ITEM = registerItem("painting_decor_32b", () -> new BlockItem(PAINTING_DECOR_32B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33_ITEM = registerItem("painting_decor_33", () -> new BlockItem(PAINTING_DECOR_33.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33A_ITEM = registerItem("painting_decor_33a", () -> new BlockItem(PAINTING_DECOR_33A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33B_ITEM = registerItem("painting_decor_33b", () -> new BlockItem(PAINTING_DECOR_33B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34_ITEM = registerItem("painting_decor_34", () -> new BlockItem(PAINTING_DECOR_34.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34A_ITEM = registerItem("painting_decor_34a", () -> new BlockItem(PAINTING_DECOR_34A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34B_ITEM = registerItem("painting_decor_34b", () -> new BlockItem(PAINTING_DECOR_34B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_3A_ITEM = registerItem("painting_decor_3a", () -> new BlockItem(PAINTING_DECOR_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_4_ITEM = registerItem("painting_decor_4", () -> new BlockItem(PAINTING_DECOR_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_40_ITEM = registerItem("painting_decor_40", () -> new BlockItem(PAINTING_DECOR_40.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_41_ITEM = registerItem("painting_decor_41", () -> new BlockItem(PAINTING_DECOR_41.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_42_ITEM = registerItem("painting_decor_42", () -> new BlockItem(PAINTING_DECOR_42.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_5_ITEM = registerItem("painting_decor_5", () -> new BlockItem(PAINTING_DECOR_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50_ITEM = registerItem("painting_decor_50", () -> new BlockItem(PAINTING_DECOR_50.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50A_ITEM = registerItem("painting_decor_50a", () -> new BlockItem(PAINTING_DECOR_50A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50B_ITEM = registerItem("painting_decor_50b", () -> new BlockItem(PAINTING_DECOR_50B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50C_ITEM = registerItem("painting_decor_50c", () -> new BlockItem(PAINTING_DECOR_50C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50D_ITEM = registerItem("painting_decor_50d", () -> new BlockItem(PAINTING_DECOR_50D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50E_ITEM = registerItem("painting_decor_50e", () -> new BlockItem(PAINTING_DECOR_50E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51_ITEM = registerItem("painting_decor_51", () -> new BlockItem(PAINTING_DECOR_51.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51A_ITEM = registerItem("painting_decor_51a", () -> new BlockItem(PAINTING_DECOR_51A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51B_ITEM = registerItem("painting_decor_51b", () -> new BlockItem(PAINTING_DECOR_51B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51C_ITEM = registerItem("painting_decor_51c", () -> new BlockItem(PAINTING_DECOR_51C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51D_ITEM = registerItem("painting_decor_51d", () -> new BlockItem(PAINTING_DECOR_51D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51E_ITEM = registerItem("painting_decor_51e", () -> new BlockItem(PAINTING_DECOR_51E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52_ITEM = registerItem("painting_decor_52", () -> new BlockItem(PAINTING_DECOR_52.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52A_ITEM = registerItem("painting_decor_52a", () -> new BlockItem(PAINTING_DECOR_52A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52B_ITEM = registerItem("painting_decor_52b", () -> new BlockItem(PAINTING_DECOR_52B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52C_ITEM = registerItem("painting_decor_52c", () -> new BlockItem(PAINTING_DECOR_52C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52D_ITEM = registerItem("painting_decor_52d", () -> new BlockItem(PAINTING_DECOR_52D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52E_ITEM = registerItem("painting_decor_52e", () -> new BlockItem(PAINTING_DECOR_52E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_6_ITEM = registerItem("painting_decor_6", () -> new BlockItem(PAINTING_DECOR_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_7_ITEM = registerItem("painting_decor_7", () -> new BlockItem(PAINTING_DECOR_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_90_ITEM = registerItem("painting_decor_90", () -> new BlockItem(PAINTING_DECOR_90.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_91_ITEM = registerItem("painting_decor_91", () -> new BlockItem(PAINTING_DECOR_91.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_0_ITEM = registerItem("paper_0", () -> new BlockItem(PAPER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_1_ITEM = registerItem("paper_1", () -> new BlockItem(PAPER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_2_ITEM = registerItem("paper_2", () -> new BlockItem(PAPER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_3_ITEM = registerItem("paper_3", () -> new BlockItem(PAPER_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_4_ITEM = registerItem("paper_4", () -> new BlockItem(PAPER_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_5_ITEM = registerItem("paper_5", () -> new BlockItem(PAPER_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PEONY_0_ITEM = registerItem("peony_0", () -> new BlockItem(PEONY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_CARPET_0_ITEM = registerItem("pink_carpet_0", () -> new BlockItem(PINK_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_CARPET_0A_ITEM = registerItem("pink_carpet_0a", () -> new BlockItem(PINK_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0_ITEM = registerItem("pink_tulip_0", () -> new BlockItem(PINK_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0_WALL_ITEM = registerItem("pink_tulip_0_wall", () -> new BlockItem(PINK_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0A_ITEM = registerItem("pink_tulip_0a", () -> new BlockItem(PINK_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0A_WALL_ITEM = registerItem("pink_tulip_0a_wall", () -> new BlockItem(PINK_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_WOOL_0_ITEM = registerItem("pink_wool_0", () -> new BlockItem(PINK_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_ITEM = registerItem("poppy_0", () -> new BlockItem(POPPY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_TOP_ITEM = registerItem("poppy_0_top", () -> new BlockItem(POPPY_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_WALL_ITEM = registerItem("poppy_0_wall", () -> new BlockItem(POPPY_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_0_ITEM = registerItem("potato_0", () -> new BlockItem(POTATO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_1_ITEM = registerItem("potato_1", () -> new BlockItem(POTATO_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_1_TOP_ITEM = registerItem("potato_1_top", () -> new BlockItem(POTATO_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_2_ITEM = registerItem("potato_2", () -> new BlockItem(POTATO_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTION_0_ITEM = registerItem("potion_0", () -> new BlockItem(POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUFFERFISH_0_ITEM = registerItem("pufferfish_0", () -> new BlockItem(PUFFERFISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUFFERFISH_1_ITEM = registerItem("pufferfish_1", () -> new BlockItem(PUFFERFISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_0_ITEM = registerItem("pumpkin_0", () -> new BlockItem(PUMPKIN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_1_ITEM = registerItem("pumpkin_1", () -> new BlockItem(PUMPKIN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_PIE_0_ITEM = registerItem("pumpkin_pie_0", () -> new BlockItem(PUMPKIN_PIE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_SEEDS_0_ITEM = registerItem("pumpkin_seeds_0", () -> new BlockItem(PUMPKIN_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_CARPET_0_ITEM = registerItem("purple_carpet_0", () -> new BlockItem(PURPLE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_CARPET_0A_ITEM = registerItem("purple_carpet_0a", () -> new BlockItem(PURPLE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_WOOL_0_ITEM = registerItem("purple_wool_0", () -> new BlockItem(PURPLE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0_ITEM = registerItem("rabbit_hide_0", () -> new BlockItem(RABBIT_HIDE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0_WALL_ITEM = registerItem("rabbit_hide_0_wall", () -> new BlockItem(RABBIT_HIDE_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0A_ITEM = registerItem("rabbit_hide_0a", () -> new BlockItem(RABBIT_HIDE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0A_WALL_ITEM = registerItem("rabbit_hide_0a_wall", () -> new BlockItem(RABBIT_HIDE_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1_ITEM = registerItem("rabbit_hide_1", () -> new BlockItem(RABBIT_HIDE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1A_ITEM = registerItem("rabbit_hide_1a", () -> new BlockItem(RABBIT_HIDE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1B_ITEM = registerItem("rabbit_hide_1b", () -> new BlockItem(RABBIT_HIDE_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1C_ITEM = registerItem("rabbit_hide_1c", () -> new BlockItem(RABBIT_HIDE_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1D_ITEM = registerItem("rabbit_hide_1d", () -> new BlockItem(RABBIT_HIDE_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1E_ITEM = registerItem("rabbit_hide_1e", () -> new BlockItem(RABBIT_HIDE_1E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_STEW_0_ITEM = registerItem("rabbit_stew_0", () -> new BlockItem(RABBIT_STEW_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_BEEF_0_ITEM = registerItem("raw_beef_0", () -> new BlockItem(RAW_BEEF_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_BEEF_1_ITEM = registerItem("raw_beef_1", () -> new BlockItem(RAW_BEEF_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_CHICKEN_0_ITEM = registerItem("raw_chicken_0", () -> new BlockItem(RAW_CHICKEN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_CHICKEN_0_TOP_ITEM = registerItem("raw_chicken_0_top", () -> new BlockItem(RAW_CHICKEN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_0_ITEM = registerItem("raw_cod_0", () -> new BlockItem(RAW_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_1_ITEM = registerItem("raw_cod_1", () -> new BlockItem(RAW_COD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_1A_ITEM = registerItem("raw_cod_1a", () -> new BlockItem(RAW_COD_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_MUTTON_0_ITEM = registerItem("raw_mutton_0", () -> new BlockItem(RAW_MUTTON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_0_ITEM = registerItem("raw_porkchop_0", () -> new BlockItem(RAW_PORKCHOP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_1_ITEM = registerItem("raw_porkchop_1", () -> new BlockItem(RAW_PORKCHOP_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_2_ITEM = registerItem("raw_porkchop_2", () -> new BlockItem(RAW_PORKCHOP_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_3_ITEM = registerItem("raw_porkchop_3", () -> new BlockItem(RAW_PORKCHOP_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_4_ITEM = registerItem("raw_porkchop_4", () -> new BlockItem(RAW_PORKCHOP_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_RABBIT_0_ITEM = registerItem("raw_rabbit_0", () -> new BlockItem(RAW_RABBIT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_0_ITEM = registerItem("raw_salmon_0", () -> new BlockItem(RAW_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_1_ITEM = registerItem("raw_salmon_1", () -> new BlockItem(RAW_SALMON_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_2_ITEM = registerItem("raw_salmon_2", () -> new BlockItem(RAW_SALMON_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_CARPET_0_ITEM = registerItem("red_carpet_0", () -> new BlockItem(RED_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_CARPET_0A_ITEM = registerItem("red_carpet_0a", () -> new BlockItem(RED_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0_ITEM = registerItem("red_tulip_0", () -> new BlockItem(RED_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0_WALL_ITEM = registerItem("red_tulip_0_wall", () -> new BlockItem(RED_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0A_ITEM = registerItem("red_tulip_0a", () -> new BlockItem(RED_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0A_WALL_ITEM = registerItem("red_tulip_0a_wall", () -> new BlockItem(RED_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_WOOL_0_ITEM = registerItem("red_wool_0", () -> new BlockItem(RED_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> REDSTONE_0_ITEM = registerItem("redstone_0", () -> new BlockItem(REDSTONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ROSE_BUSH_0_ITEM = registerItem("rose_bush_0", () -> new BlockItem(ROSE_BUSH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SKELETON_SKULL_0_ITEM = registerItem("skeleton_skull_0", () -> new BlockItem(SKELETON_SKULL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_0_ITEM = registerItem("snow_block_0", () -> new BlockItem(SNOW_BLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_1_ITEM = registerItem("snow_block_1", () -> new BlockItem(SNOW_BLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_1A_ITEM = registerItem("snow_block_1a", () -> new BlockItem(SNOW_BLOCK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOWBALL_0_ITEM = registerItem("snowball_0", () -> new BlockItem(SNOWBALL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPLASH_POTION_0_ITEM = registerItem("splash_potion_0", () -> new BlockItem(SPLASH_POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_FENCE_0_ITEM = registerItem("spruce_fence_0", () -> new BlockItem(SPRUCE_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_FENCE_1_ITEM = registerItem("spruce_fence_1", () -> new BlockItem(SPRUCE_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_0_ITEM = registerItem("spruce_leaves_0", () -> new BlockItem(SPRUCE_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_1_ITEM = registerItem("spruce_leaves_1", () -> new BlockItem(SPRUCE_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_1A_ITEM = registerItem("spruce_leaves_1a", () -> new BlockItem(SPRUCE_LEAVES_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2_ITEM = registerItem("spruce_leaves_2", () -> new BlockItem(SPRUCE_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2A_ITEM = registerItem("spruce_leaves_2a", () -> new BlockItem(SPRUCE_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2B_ITEM = registerItem("spruce_leaves_2b", () -> new BlockItem(SPRUCE_LEAVES_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_3_ITEM = registerItem("spruce_leaves_3", () -> new BlockItem(SPRUCE_LEAVES_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_3A_ITEM = registerItem("spruce_leaves_3a", () -> new BlockItem(SPRUCE_LEAVES_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SAPLING_0_ITEM = registerItem("spruce_sapling_0", () -> new BlockItem(SPRUCE_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SAPLING_1_ITEM = registerItem("spruce_sapling_1", () -> new BlockItem(SPRUCE_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_ARMORER_ITEM = registerItem("spruce_sign_armorer", () -> new BlockItem(SPRUCE_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BAKERY_ITEM = registerItem("spruce_sign_bakery", () -> new BlockItem(SPRUCE_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BAR_ITEM = registerItem("spruce_sign_bar", () -> new BlockItem(SPRUCE_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BLACKSMITH_ITEM = registerItem("spruce_sign_blacksmith", () -> new BlockItem(SPRUCE_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BUTCHER_ITEM = registerItem("spruce_sign_butcher", () -> new BlockItem(SPRUCE_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_CLERIC_ITEM = registerItem("spruce_sign_cleric", () -> new BlockItem(SPRUCE_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_COFFEE_ITEM = registerItem("spruce_sign_coffee", () -> new BlockItem(SPRUCE_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_ENCHANT_ITEM = registerItem("spruce_sign_enchant", () -> new BlockItem(SPRUCE_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FARMER_ITEM = registerItem("spruce_sign_farmer", () -> new BlockItem(SPRUCE_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FISHERMAN_ITEM = registerItem("spruce_sign_fisherman", () -> new BlockItem(SPRUCE_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FLETCHER_ITEM = registerItem("spruce_sign_fletcher", () -> new BlockItem(SPRUCE_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_INN_ITEM = registerItem("spruce_sign_inn", () -> new BlockItem(SPRUCE_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_LIBRARY_ITEM = registerItem("spruce_sign_library", () -> new BlockItem(SPRUCE_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_MAP_ITEM = registerItem("spruce_sign_map", () -> new BlockItem(SPRUCE_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_OPEN_ITEM = registerItem("spruce_sign_open", () -> new BlockItem(SPRUCE_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_POTION_ITEM = registerItem("spruce_sign_potion", () -> new BlockItem(SPRUCE_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_SHEPHERD_ITEM = registerItem("spruce_sign_shepherd", () -> new BlockItem(SPRUCE_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_SHOP_ITEM = registerItem("spruce_sign_shop", () -> new BlockItem(SPRUCE_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_STONEMASON_ITEM = registerItem("spruce_sign_stonemason", () -> new BlockItem(SPRUCE_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TANNERY_ITEM = registerItem("spruce_sign_tannery", () -> new BlockItem(SPRUCE_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TAVERN_ITEM = registerItem("spruce_sign_tavern", () -> new BlockItem(SPRUCE_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TOOLSMITH_ITEM = registerItem("spruce_sign_toolsmith", () -> new BlockItem(SPRUCE_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_WEAPONSMITH_ITEM = registerItem("spruce_sign_weaponsmith", () -> new BlockItem(SPRUCE_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_WELCOME_ITEM = registerItem("spruce_sign_welcome", () -> new BlockItem(SPRUCE_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_XP_FARM_ITEM = registerItem("spruce_sign_xp_farm", () -> new BlockItem(SPRUCE_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_0_ITEM = registerItem("spruce_trapdoor_0", () -> new BlockItem(SPRUCE_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_1_ITEM = registerItem("spruce_trapdoor_1", () -> new BlockItem(SPRUCE_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_2_ITEM = registerItem("spruce_trapdoor_2", () -> new BlockItem(SPRUCE_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STEAK_0_ITEM = registerItem("steak_0", () -> new BlockItem(STEAK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STICK_0_ITEM = registerItem("stick_0", () -> new BlockItem(STICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STONE_0_ITEM = registerItem("stone_0", () -> new BlockItem(STONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_0_ITEM = registerItem("sugar_0", () -> new BlockItem(SUGAR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1_ITEM = registerItem("sugar_1", () -> new BlockItem(SUGAR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1A_ITEM = registerItem("sugar_1a", () -> new BlockItem(SUGAR_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1B_ITEM = registerItem("sugar_1b", () -> new BlockItem(SUGAR_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_2_ITEM = registerItem("sugar_2", () -> new BlockItem(SUGAR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_3_ITEM = registerItem("sugar_3", () -> new BlockItem(SUGAR_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_4_ITEM = registerItem("sugar_4", () -> new BlockItem(SUGAR_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_5_ITEM = registerItem("sugar_5", () -> new BlockItem(SUGAR_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_5A_ITEM = registerItem("sugar_5a", () -> new BlockItem(SUGAR_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_6_ITEM = registerItem("sugar_6", () -> new BlockItem(SUGAR_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_7_ITEM = registerItem("sugar_7", () -> new BlockItem(SUGAR_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUNFLOWER_0_ITEM = registerItem("sunflower_0", () -> new BlockItem(SUNFLOWER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_0_ITEM = registerItem("sweet_berries_0", () -> new BlockItem(SWEET_BERRIES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_1_ITEM = registerItem("sweet_berries_1", () -> new BlockItem(SWEET_BERRIES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_1_TOP_ITEM = registerItem("sweet_berries_1_top", () -> new BlockItem(SWEET_BERRIES_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_0_ITEM = registerItem("terracotta_0", () -> new BlockItem(TERRACOTTA_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_1_ITEM = registerItem("terracotta_1", () -> new BlockItem(TERRACOTTA_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_1A_ITEM = registerItem("terracotta_1a", () -> new BlockItem(TERRACOTTA_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2_ITEM = registerItem("terracotta_2", () -> new BlockItem(TERRACOTTA_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2A_ITEM = registerItem("terracotta_2a", () -> new BlockItem(TERRACOTTA_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2B_ITEM = registerItem("terracotta_2b", () -> new BlockItem(TERRACOTTA_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_3_ITEM = registerItem("terracotta_3", () -> new BlockItem(TERRACOTTA_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4_ITEM = registerItem("terracotta_4", () -> new BlockItem(TERRACOTTA_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4A_ITEM = registerItem("terracotta_4a", () -> new BlockItem(TERRACOTTA_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4B_ITEM = registerItem("terracotta_4b", () -> new BlockItem(TERRACOTTA_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0_ITEM = registerItem("torch_0", () -> new BlockItem(TORCH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0_WALL_ITEM = registerItem("torch_0_wall", () -> new BlockItem(TORCH_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0A_ITEM = registerItem("torch_0a", () -> new BlockItem(TORCH_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0A_WALL_ITEM = registerItem("torch_0a_wall", () -> new BlockItem(TORCH_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_1_ITEM = registerItem("torch_1", () -> new BlockItem(TORCH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_1_WALL_ITEM = registerItem("torch_1_wall", () -> new BlockItem(TORCH_1_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_2_ITEM = registerItem("torch_2", () -> new BlockItem(TORCH_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_2_WALL_ITEM = registerItem("torch_2_wall", () -> new BlockItem(TORCH_2_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3_ITEM = registerItem("torch_3", () -> new BlockItem(TORCH_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3_WALL_ITEM = registerItem("torch_3_wall", () -> new BlockItem(TORCH_3_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3A_ITEM = registerItem("torch_3a", () -> new BlockItem(TORCH_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3A_WALL_ITEM = registerItem("torch_3a_wall", () -> new BlockItem(TORCH_3A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3B_ITEM = registerItem("torch_3b", () -> new BlockItem(TORCH_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3B_WALL_ITEM = registerItem("torch_3b_wall", () -> new BlockItem(TORCH_3B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4_ITEM = registerItem("torch_4", () -> new BlockItem(TORCH_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4_WALL_ITEM = registerItem("torch_4_wall", () -> new BlockItem(TORCH_4_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4A_ITEM = registerItem("torch_4a", () -> new BlockItem(TORCH_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4A_WALL_ITEM = registerItem("torch_4a_wall", () -> new BlockItem(TORCH_4A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4B_ITEM = registerItem("torch_4b", () -> new BlockItem(TORCH_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4B_WALL_ITEM = registerItem("torch_4b_wall", () -> new BlockItem(TORCH_4B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5_ITEM = registerItem("torch_5", () -> new BlockItem(TORCH_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5_WALL_ITEM = registerItem("torch_5_wall", () -> new BlockItem(TORCH_5_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5A_ITEM = registerItem("torch_5a", () -> new BlockItem(TORCH_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5A_WALL_ITEM = registerItem("torch_5a_wall", () -> new BlockItem(TORCH_5A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_6_ITEM = registerItem("torch_6", () -> new BlockItem(TORCH_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_6_WALL_ITEM = registerItem("torch_6_wall", () -> new BlockItem(TORCH_6_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_7_ITEM = registerItem("torch_7", () -> new BlockItem(TORCH_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_7_WALL_ITEM = registerItem("torch_7_wall", () -> new BlockItem(TORCH_7_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_8_ITEM = registerItem("torch_8", () -> new BlockItem(TORCH_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_8_WALL_ITEM = registerItem("torch_8_wall", () -> new BlockItem(TORCH_8_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_9_ITEM = registerItem("torch_9", () -> new BlockItem(TORCH_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_9_WALL_ITEM = registerItem("torch_9_wall", () -> new BlockItem(TORCH_9_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TOTEM_OF_UNDYING_0_ITEM = registerItem("totem_of_undying_0", () -> new BlockItem(TOTEM_OF_UNDYING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TOTEM_OF_UNDYING_1_ITEM = registerItem("totem_of_undying_1", () -> new BlockItem(TOTEM_OF_UNDYING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TROPICAL_FISH_0_ITEM = registerItem("tropical_fish_0", () -> new BlockItem(TROPICAL_FISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TROPICAL_FISH_1_ITEM = registerItem("tropical_fish_1", () -> new BlockItem(TROPICAL_FISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_0_ITEM = registerItem("vine_0", () -> new BlockItem(VINE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_1_ITEM = registerItem("vine_1", () -> new BlockItem(VINE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_2_ITEM = registerItem("vine_2", () -> new BlockItem(VINE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_3_ITEM = registerItem("vine_3", () -> new BlockItem(VINE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_4_ITEM = registerItem("vine_4", () -> new BlockItem(VINE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_5_ITEM = registerItem("vine_5", () -> new BlockItem(VINE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_0_ITEM = registerItem("water_bottle_0", () -> new BlockItem(WATER_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1_ITEM = registerItem("water_bottle_1", () -> new BlockItem(WATER_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1A_ITEM = registerItem("water_bottle_1a", () -> new BlockItem(WATER_BOTTLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1B_ITEM = registerItem("water_bottle_1b", () -> new BlockItem(WATER_BOTTLE_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_2_ITEM = registerItem("water_bottle_2", () -> new BlockItem(WATER_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_3_ITEM = registerItem("water_bottle_3", () -> new BlockItem(WATER_BOTTLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_3A_ITEM = registerItem("water_bottle_3a", () -> new BlockItem(WATER_BOTTLE_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_4_ITEM = registerItem("water_bottle_4", () -> new BlockItem(WATER_BOTTLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_5_ITEM = registerItem("water_bottle_5", () -> new BlockItem(WATER_BOTTLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_6_ITEM = registerItem("water_bottle_6", () -> new BlockItem(WATER_BOTTLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7_ITEM = registerItem("water_bottle_7", () -> new BlockItem(WATER_BOTTLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7A_ITEM = registerItem("water_bottle_7a", () -> new BlockItem(WATER_BOTTLE_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7B_ITEM = registerItem("water_bottle_7b", () -> new BlockItem(WATER_BOTTLE_7B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_0_ITEM = registerItem("water_bucket_0", () -> new BlockItem(WATER_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_1_ITEM = registerItem("water_bucket_1", () -> new BlockItem(WATER_BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_1A_ITEM = registerItem("water_bucket_1a", () -> new BlockItem(WATER_BUCKET_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_2_ITEM = registerItem("water_bucket_2", () -> new BlockItem(WATER_BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_3_ITEM = registerItem("water_bucket_3", () -> new BlockItem(WATER_BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_4_ITEM = registerItem("water_bucket_4", () -> new BlockItem(WATER_BUCKET_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_0_ITEM = registerItem("wheat_0", () -> new BlockItem(WHEAT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_1_ITEM = registerItem("wheat_1", () -> new BlockItem(WHEAT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_SEEDS_0_ITEM = registerItem("wheat_seeds_0", () -> new BlockItem(WHEAT_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_0_ITEM = registerItem("white_banner_0", () -> new BlockItem(WHITE_BANNER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_1_ITEM = registerItem("white_banner_1", () -> new BlockItem(WHITE_BANNER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_2_ITEM = registerItem("white_banner_2", () -> new BlockItem(WHITE_BANNER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_3_ITEM = registerItem("white_banner_3", () -> new BlockItem(WHITE_BANNER_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_4_ITEM = registerItem("white_banner_4", () -> new BlockItem(WHITE_BANNER_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_0_ITEM = registerItem("white_carpet_0", () -> new BlockItem(WHITE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_1_ITEM = registerItem("white_carpet_1", () -> new BlockItem(WHITE_CARPET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2_ITEM = registerItem("white_carpet_2", () -> new BlockItem(WHITE_CARPET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2A_ITEM = registerItem("white_carpet_2a", () -> new BlockItem(WHITE_CARPET_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2B_ITEM = registerItem("white_carpet_2b", () -> new BlockItem(WHITE_CARPET_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3_ITEM = registerItem("white_carpet_3", () -> new BlockItem(WHITE_CARPET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3A_ITEM = registerItem("white_carpet_3a", () -> new BlockItem(WHITE_CARPET_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3B_ITEM = registerItem("white_carpet_3b", () -> new BlockItem(WHITE_CARPET_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0_ITEM = registerItem("white_tulip_0", () -> new BlockItem(WHITE_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0_WALL_ITEM = registerItem("white_tulip_0_wall", () -> new BlockItem(WHITE_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0A_ITEM = registerItem("white_tulip_0a", () -> new BlockItem(WHITE_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0A_WALL_ITEM = registerItem("white_tulip_0a_wall", () -> new BlockItem(WHITE_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_WOOL_0_ITEM = registerItem("white_wool_0", () -> new BlockItem(WHITE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_WOOL_0A_ITEM = registerItem("white_wool_0a", () -> new BlockItem(WHITE_WOOL_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WITHER_ROSE_0_ITEM = registerItem("wither_rose_0", () -> new BlockItem(WITHER_ROSE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_CARPET_0_ITEM = registerItem("yellow_carpet_0", () -> new BlockItem(YELLOW_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_CARPET_0A_ITEM = registerItem("yellow_carpet_0a", () -> new BlockItem(YELLOW_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_WOOL_0_ITEM = registerItem("yellow_wool_0", () -> new BlockItem(YELLOW_WOOL_0.get(), new Item.Properties()));
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = registerTab("blocks", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.mizunocraft"))
            .icon(() -> OAK_LEAVES_2_ITEM.get().getDefaultInstance())
            .build());
    public MizunoCraft(IEventBus bus, net.neoforged.fml.ModContainer container) {
        container.registerConfig(net.neoforged.fml.config.ModConfig.Type.SERVER, DecorWorkbenchConfig.SPEC);
        DecorWorkbenchRegistration.register(bus);
        bus.addListener((net.neoforged.fml.event.config.ModConfigEvent.Loading e) -> {
            if (e.getConfig().getSpec() == DecorWorkbenchConfig.SPEC) LOGGER.info("Decor thresholds: small <= {}px, medium <= {}px; foliage multiplier {}", DecorWorkbenchConfig.SMALL.get(), DecorWorkbenchConfig.MEDIUM.get(), DecorWorkbenchConfig.FOLIAGE_MULTIPLIER.get());
        });
        registerImportedPacks();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        CREATIVE_TABS.register(bus);
        SeatEvents.register(bus);
        ContentFrameRegistration.register(bus);
        ContentFrameEvents.register();
        bus.addListener(MizunoCraft::logRegistrationSummary);
        bus.addListener(this::buildCreativeTabContents);
    }

    private static void logRegistrationSummary(FMLCommonSetupEvent event) {
        int states = 0;
        for (var holder : BLOCKS.getEntries()) states += holder.get().getStateDefinition().getPossibleStates().size();
        LOGGER.info("MizunoCraft {} registration: {} blocks, {} states, {} ms",
                VERSION, BLOCKS.getEntries().size(), states,
                (System.nanoTime() - REGISTRATION_START) / 1_000_000);
    }

    private static final String[] IMPORTED_IDS = {
            // BEGIN GENERATED IMPORTED IDS
            "ghoulcraft_furniture_jungle_fence_a12",
            "garden_breeze_lantern_white_wall",
            "ghoulcraft_furniture_darkoak_fence_a14",
            "hananacraft_oak_planks_drawer4",
            "garden_breeze_brown_mushroom_1",
            "hananacraft_spruce_planks_woodenpath3",
            "ghoulcraft_furniture_tallshelf_acacia",
            "ghoulcraft_furniture_fireplace_white_plain",
            "hananacraft_drawer1",
            "ghoulcraft_garden_shutter_yellow",
            "hananacraft_spruce_planks_woodenpath1",
            "ghoulcraft_garden_pot_stacked1",
            "garden_breeze_wisteria_6_lilac",
            "garden_breeze_vase4_hydrangea_lilac",
            "ghoulcraft_furniture_barstool4darkoak",
            "hananacraft_acacia_planks_stonebrickcounter",
            "garden_breeze_expo_pansy",
            "garden_breeze_outdoor_chair_pillow_oak",
            "garden_breeze_birch_planter_oxeye",
            "ghoulcraft_furniture_chair3oak",
            "ghoulcraft_furniture_tallcabinet_lspruce",
            "ghoulcraft_garden_fertilizer",
            "hananacraft_dark_oak_planks_woodenpath1",
            "garden_breeze_darkoak_windowbox_lilac",
            "garden_breeze_brick_windowbox_azure",
            "hananacraft_woodenpath3",
            "hananacraft_acacia_planks_gdrawer1",
            "ghoulcraft_furniture_bohopillow_pink",
            "hananacraft_floorshelf",
            "garden_breeze_hanging_plant2_wall",
            "hananacraft_stone_1_pathedge1",
            "garden_breeze_birch_windowbox_cornflower",
            "garden_breeze_vase2_daffodil",
            "hananacraft_red_wool_2_tablecloth",
            "hananacraft_birch_planks_4_floorshelf",
            "hananacraft_oak_planks_2_floorshelf",
            "hananacraft_acacia_planks_4_wallshelf",
            "garden_breeze_metal_chair_white",
            "ghoulcraft_furniture_canopy_birch_lime",
            "hananacraft_mossy_stone_bricks_5_stonepath",
            "ghoulcraft_furniture_spruce_fence_a02",
            "ghoulcraft_furniture_canopy_junge_purple",
            "hananacraft_oak_planks_drawer3",
            "hananacraft_doublewallshelf1",
            "hananacraft_jungle_planks_drawer3",
            "ghoulcraft_furniture_canopy_oak_black",
            "ghoulcraft_furniture_easel_dark",
            "ghoulcraft_furniture_tallcabinet_roak",
            "ghoulcraft_garden_lattice_jungle_flower",
            "garden_breeze_metal_chair_green",
            "hananacraft_oak_planks_drawer9",
            "ghoulcraft_furniture_tablecloth_lime",
            "hananacraft_oak_planks_stairs2",
            "ghoulcraft_furniture_bunkmatch_dark",
            "hananacraft_purple_carpet_1_stairs",
            "ghoulcraft_garden_redgrape_barrel",
            "garden_breeze_basket_hydrangea_pink",
            "ghoulcraft_furniture_canopy_oak_lgray",
            "hananacraft_woodenpath2",
            "hananacraft_oak_planks_4_wallshelf",
            "ghoulcraft_furniture_canopy_dark_orange",
            "hananacraft_birch_planks_drawer7",
            "garden_breeze_brown_mushroom_2",
            "ghoulcraft_garden_shutter_gray",
            "ghoulcraft_garden_chest_picnic",
            "garden_breeze_wheelbarrow_acacia",
            "ghoulcraft_furniture_canopy_birch_orange",
            "ghoulcraft_garden_yellowstripe_awning",
            "garden_breeze_brick_planter_lilac",
            "hananacraft_birch_planks_1_wwallshelf",
            "hananacraft_birch_planks_drawer8",
            "ghoulcraft_furniture_canopy_acacia_orange",
            "ghoulcraft_furniture_grandclock",
            "ghoulcraft_furniture_barstool1acacia",
            "hananacraft_birch_planks_2_floorshelf",
            "ghoulcraft_furniture_birch_fence_a14",
            "hananacraft_acacia_planks_stool3",
            "hananacraft_black_carpet_1_stairs",
            "ghoulcraft_furniture_canopy_spruce_magenta",
            "hananacraft_iron_ingot_1_recordplayer",
            "ghoulcraft_furniture_canopy_acacia_white",
            "ghoulcraft_furniture_tallcabinet_lacacia",
            "hananacraft_jungle_planks_drawer6",
            "ghoulcraft_furniture_loungechair1blue",
            "garden_breeze_led_lights_fence",
            "garden_breeze_outdoor_chair_pillow_orange",
            "garden_breeze_hanging_hydrangealilac_wall",
            "garden_breeze_birch_windowbox_ptulip",
            "hananacraft_painting_bluealtbf",
            "ghoulcraft_furniture_canopy_birch_gray",
            "hananacraft_stone_bricks_1_stonepath",
            "ghoulcraft_garden_scarecrow",
            "hananacraft_string_clothesline_floatingblue",
            "ghoulcraft_furniture_bed_iron_green",
            "hananacraft_darkoak_planks_1_bwallshelf",
            "ghoulcraft_furniture_spruce_fence_a14",
            "garden_breeze_green_vine_5",
            "hananacraft_acacia_planks_drawer5",
            "ghoulcraft_furniture_bunkmatch_oak",
            "hananacraft_oak_leaves_1_wisteria",
            "ghoulcraft_furniture_tablecloth_brown",
            "garden_breeze_hanging_hydrangeablue_top",
            "ghoulcraft_garden_lattice_acacia_flower",
            "hananacraft_green_wool_2_tablecloth",
            "garden_breeze_bike_pink_hydrangea_lilac",
            "garden_breeze_pink_vine_2",
            "garden_breeze_bike_yellow_hydrangea_white",
            "hananacraft_birch_planks_stairs2",
            "ghoulcraft_furniture_bed_iron_magenta",
            "ghoulcraft_furniture_tallcabinet_loak",
            "garden_breeze_darkoak_planter_lilac",
            "hananacraft_darkoak_planks_bdrawer5",
            "ghoulcraft_furniture_spruce_fence_a03",
            "ghoulcraft_furniture_canopy_acacia_cyan",
            "hananacraft_drawer3",
            "ghoulcraft_furniture_tablecloth_purple",
            "garden_breeze_brick_planter_sunflower",
            "garden_breeze_darkoak_windowbox_otulip",
            "hananacraft_birch_planks_1_floorshelf",
            "ghoulcraft_garden_shutter_orange",
            "garden_breeze_basket_rose_pink",
            "ghoulcraft_garden_winbasket_orchid",
            "ghoulcraft_garden_greenhouse_jungle",
            "ghoulcraft_furniture_bed_iron1",
            "hananacraft_glass_bottle_1_drinkdispenser",
            "garden_breeze_outdoor_table_acacia",
            "ghoulcraft_furniture_dark_oak_fence_a10",
            "ghoulcraft_garden_toolrack2",
            "ghoulcraft_furniture_canopy_acacia_blue",
            "hananacraft_oak_planks_stool1",
            "garden_breeze_brick_windowbox_poppy",
            "ghoulcraft_furniture_jungle_fence_a09",
            "ghoulcraft_furniture_birch_fence_a12",
            "ghoulcraft_garden_bee",
            "ghoulcraft_garden_grapes_purple",
            "garden_breeze_vase3_hydrangea_pink",
            "hananacraft_stonepath5",
            "ghoulcraft_garden_red_awning",
            "garden_breeze_bike_blue_hydrangea_pink",
            "hananacraft_oak_planks_drawer8",
            "ghoulcraft_furniture_canopy_oak_red",
            "hananacraft_cobblestone_1_pathedge1",
            "ghoulcraft_furniture_canopy_birch_blue",
            "ghoulcraft_garden_strawberrybush",
            "ghoulcraft_furniture_canopy_birch_yellow",
            "ghoulcraft_furniture_canopy_spruce_gray",
            "hananacraft_smooth_stone_3_stonepath",
            "garden_breeze_wisteria_9_lilac",
            "garden_breeze_hanging_plant2_top",
            "ghoulcraft_furniture_acacia_fence_a12",
            "garden_breeze_vase1_hydrangea_lilac",
            "hananacraft_acacia_planks_3_gfloorshelf",
            "garden_breeze_vase3_sunflower",
            "hananacraft_brown_wool_2_tablecloth",
            "hananacraft_brown_wool_2_rug",
            "ghoulcraft_furniture_oak_fence_a12",
            "hananacraft_green_wool_3_rug",
            "ghoulcraft_furniture_canopy_dark_pink",
            "garden_breeze_brick_planter_poppy",
            "garden_breeze_wisteria_3_white",
            "garden_breeze_vase1_rose_red",
            "garden_breeze_vase2_wheat",
            "garden_breeze_garden_bell_2",
            "garden_breeze_brick_planter_wtulip",
            "garden_breeze_vase4_wheat",
            "ghoulcraft_garden_shutter_jungle",
            "hananacraft_pink_carpet_1_stairs",
            "garden_breeze_darkoak_windowbox_orchid",
            "hananacraft_bricks_1_pathedge1",
            "ghoulcraft_furniture_easel_birch",
            "garden_breeze_outdoor_table_spruce",
            "garden_breeze_wisteria_1_white",
            "garden_breeze_birch_windowbox_otulip",
            "garden_breeze_darkoak_planter_rtulip",
            "hananacraft_birch_planks_1_wallshelf",
            "hananacraft_iron_ingot_1_phone",
            "hananacraft_flower_pot_1_plant",
            "hananacraft_acacia_planks_stool1",
            "hananacraft_glass_bottle_perfume",
            "garden_breeze_big_shovel",
            "garden_breeze_vase3_hydrangea_lilac",
            "ghoulcraft_furniture_chair4white",
            "hananacraft_birch_planks_wstool1",
            "garden_breeze_outdoor_chair_pillow_darkoak",
            "hananacraft_dead_bush_cny",
            "garden_breeze_boots_green",
            "ghoulcraft_furniture_dark_oak_fence_a05",
            "garden_breeze_darkoak_planter_lily",
            "hananacraft_jungle_planks_stool2",
            "garden_breeze_vase3_hydrangea_blue",
            "ghoulcraft_furniture_bohopillow_purple",
            "ghoulcraft_garden_sprouts3",
            "garden_breeze_birch_planter_otulip",
            "ghoulcraft_furniture_bohopillow_red",
            "hananacraft_iron_ingot_2_phone",
            "hananacraft_lantern_5",
            "garden_breeze_darkoak_planter_orchid",
            "garden_breeze_vase4_lavender",
            "hananacraft_glass_bottle_9_plant",
            "hananacraft_oak_planks_drawer7",
            "garden_breeze_brown_mushroom_3",
            "garden_breeze_hanging_daffodil_top",
            "hananacraft_birch_planks_tiledcounter",
            "garden_breeze_expo_hydrangea_blue",
            "hananacraft_jungle_planks_3_wallshelf",
            "hananacraft_jungle_planks_drawer1",
            "ghoulcraft_furniture_dark_oak_fence_a11",
            "hananacraft_darkoak_planks_drawer4",
            "hananacraft_drawer7",
            "ghoulcraft_furniture_drawers_acacia",
            "ghoulcraft_furniture_canopy_dark_brown",
            "ghoulcraft_furniture_canopy_jungle_purple",
            "garden_breeze_darkoak_windowbox_rose",
            "hananacraft_iron_ingot_2_silvertap",
            "ghoulcraft_furniture_canopy_spruce_cyan",
            "hananacraft_acacia_planks_1_gwallshelf",
            "garden_breeze_basket_daffodil",
            "garden_breeze_hanging_lavender_top",
            "ghoulcraft_garden_succulent3",
            "ghoulcraft_furniture_barstool3spruce",
            "ghoulcraft_garden_winbasket_lily",
            "garden_breeze_boots_green_muddy",
            "garden_breeze_seed_box",
            "ghoulcraft_garden_bluestripe_awning",
            "ghoulcraft_furniture_canopy_birch_red",
            "ghoulcraft_furniture_canopy_birch_purple",
            "hananacraft_birch_planks_wdrawer1",
            "hananacraft_darkoak_planks_bstonecounter",
            "ghoulcraft_furniture_canopy_spruce_lgray",
            "ghoulcraft_furniture_chair4acacia",
            "ghoulcraft_furniture_bed_iron6",
            "garden_breeze_brick_planter_otulip",
            "ghoulcraft_furniture_canopy_spruce_blue",
            "garden_breeze_green_vine_4",
            "hananacraft_spruce_planks_1_wallshelf",
            "garden_breeze_brick_planter_rtulip",
            "ghoulcraft_furniture_tallcabinet_rdark",
            "ghoulcraft_garden_purplestripe_awning",
            "hananacraft_acacia_planks_stool2",
            "hananacraft_darkoak_planks_bdrawer7",
            "garden_breeze_darkoak_windowbox_poppy",
            "garden_breeze_outdoor_table_oak",
            "ghoulcraft_furniture_birch_fence_a08",
            "ghoulcraft_furniture_acacia_fence_a06",
            "ghoulcraft_furniture_gamerchair_green",
            "ghoulcraft_furniture_canopy_dark_lgray",
            "ghoulcraft_furniture_bed_iron_blue",
            "ghoulcraft_furniture_chair1oak",
            "hananacraft_light_gray_wool_2_tablecloth",
            "ghoulcraft_garden_black_awning",
            "hananacraft_stone_bricks_1_pathedge1",
            "hananacraft_string_clothesline_dress",
            "garden_breeze_brick_planter_lily",
            "ghoulcraft_furniture_bed_iron_lblue",
            "hananacraft_barrel_1_picnicbox",
            "ghoulcraft_furniture_fireplace_dark_plain",
            "ghoulcraft_furniture_bed_iron_orange",
            "ghoulcraft_furniture_birch_fence_a13",
            "garden_breeze_stone_windowbox_wither",
            "garden_breeze_bike_lilac_hydrangea_pink",
            "hananacraft_darkoak_planks_bdrawer9",
            "ghoulcraft_furniture_easel_acacia",
            "hananacraft_golden_apple_orangebasket",
            "ghoulcraft_furniture_canopy_oak_white",
            "garden_breeze_vase4_daffodil",
            "garden_breeze_wisteria_5_lilac",
            "ghoulcraft_furniture_beachchair1lblue",
            "garden_breeze_bike_pink_hydrangea_white",
            "hananacraft_iron_block_2_oldradio",
            "hananacraft_jungle_planks_2_wallshelf",
            "ghoulcraft_furniture_chair3darkoak",
            "garden_breeze_darkoak_windowbox_lily",
            "hananacraft_green_wool_4_rug",
            "garden_breeze_darkoak_planter_wither",
            "garden_breeze_wisteria_2_lilac",
            "ghoulcraft_furniture_jungle_fence_a11",
            "hananacraft_jungle_planks_2_floorshelf",
            "garden_breeze_window_flower_6",
            "garden_breeze_lantern_white_floor",
            "ghoulcraft_furniture_canopy_birch_pink",
            "garden_breeze_metal_bench_black",
            "hananacraft_oak_leaves_2_wisteria",
            "hananacraft_doublefloorshelf2",
            "ghoulcraft_furniture_canopy_dark_white",
            "hananacraft_oak_planks_tiledcounter",
            "ghoulcraft_garden_winbasket_allium",
            "hananacraft_darkoak_planks_bdrawer3",
            "ghoulcraft_garden_limestripe_awning",
            "hananacraft_doublefloorshelf1",
            "hananacraft_oak_planks_woodenpath2",
            "garden_breeze_brown_vine_5",
            "garden_breeze_hanging_daisy_wall",
            "hananacraft_birch_planks_wstonecounter",
            "ghoulcraft_garden_wateringcanmetal",
            "hananacraft_flower_pot_3_plant",
            "hananacraft_iron_ingot_2_scissors",
            "garden_breeze_stone_windowbox_lilac",
            "garden_breeze_vase4_daisy",
            "garden_breeze_hanging_hydrangeawhite_top",
            "hananacraft_birch_planks_wstool3",
            "hananacraft_spruce_planks_drawer8",
            "ghoulcraft_furniture_bohopillow_wicker",
            "hananacraft_birch_planks_stool1",
            "ghoulcraft_garden_basket_beetroot",
            "hananacraft_jungle_planks_drawer4",
            "garden_breeze_wheelbarrow_oak",
            "hananacraft_darkoak_planks_4_bfloorshelf",
            "ghoulcraft_furniture_barstool2acacia",
            "ghoulcraft_furniture_canopy_junge_lime",
            "hananacraft_flower_pot_2_plant",
            "ghoulcraft_furniture_paint",
            "ghoulcraft_furniture_birch_fence_a09",
            "garden_breeze_birch_planter_poppy",
            "ghoulcraft_furniture_dresser_dark",
            "ghoulcraft_furniture_canopy_acacia_gray",
            "hananacraft_red_wool_2_rug",
            "hananacraft_glass_2_display",
            "garden_breeze_metal_table_green",
            "ghoulcraft_furniture_easel_spruce",
            "ghoulcraft_furniture_ikeashelf_spruce",
            "garden_breeze_darkoak_planter_rose",
            "hananacraft_acacia_planks_cabinet1",
            "garden_breeze_birch_planter_rtulip",
            "hananacraft_birch_planks_3_floorshelf",
            "garden_breeze_darkoak_windowbox_oxeye",
            "hananacraft_spruce_planks_cabinet3",
            "hananacraft_acacia_planks_gdrawer6",
            "hananacraft_birch_planks_2_wallshelf",
            "garden_breeze_green_vine_6",
            "hananacraft_mushstool",
            "garden_breeze_outdoor_chair_pillow_pink",
            "ghoulcraft_furniture_gamerchair_white",
            "ghoulcraft_furniture_dresser_acacia",
            "ghoulcraft_furniture_canopy_dark_lime",
            "ghoulcraft_garden_honey_jar",
            "ghoulcraft_garden_picnicblanket_pink",
            "garden_breeze_brick_planter_rose",
            "garden_breeze_outdoor_chair_pillow_spruce",
            "ghoulcraft_garden_hose1",
            "garden_breeze_bike_mint_hydrangea_white",
            "hananacraft_iron_block_2_oldtv",
            "hananacraft_birch_planks_3_wwallshelf",
            "garden_breeze_wisteria_11_lilac",
            "ghoulcraft_furniture_canopy_dark_lblue",
            "garden_breeze_vase1_hydrangea_white",
            "hananacraft_iron_ingot_3_phone",
            "ghoulcraft_garden_shutter_cyan",
            "hananacraft_brown_wool_4_tablecloth",
            "hananacraft_brown_wool_stool5",
            "garden_breeze_pink_vine_5",
            "ghoulcraft_furniture_jungle_fence_a08",
            "ghoulcraft_furniture_dark_oak_fence_a03",
            "hananacraft_stone_1_stonepath",
            "garden_breeze_darkoak_planter_allium",
            "hananacraft_spruce_planks_drawer4",
            "garden_breeze_darkoak_windowbox_dandelion",
            "ghoulcraft_garden_redstripe_awning",
            "ghoulcraft_furniture_canopy_dark_black",
            "garden_breeze_brick_windowbox_sunflower",
            "hananacraft_red_wool_4_tablecloth",
            "ghoulcraft_furniture_chair1acacia",
            "hananacraft_darkoak_planks_3_floorshelf",
            "ghoulcraft_furniture_canopy_dark_purple",
            "ghoulcraft_furniture_chair3spruce",
            "hananacraft_oak_planks_1_floorshelf",
            "ghoulcraft_furniture_bunkbed_dark",
            "garden_breeze_wooden_border_2",
            "ghoulcraft_furniture_canopy_jungle_green",
            "ghoulcraft_furniture_canopy_spruce_red",
            "garden_breeze_bike_blue_hydrangea_blue",
            "hananacraft_darkoak_planks_3_bfloorshelf",
            "garden_breeze_outdoor_chair_pillow_yellow",
            "ghoulcraft_garden_palmtree",
            "ghoulcraft_garden_cattail",
            "ghoulcraft_furniture_canopy_spruce_black",
            "ghoulcraft_garden_winbasket_wtulip",
            "hananacraft_acacia_planks_gstonebrickcounter",
            "garden_breeze_birch_planter_azure",
            "garden_breeze_vase3_hydrangea_white",
            "ghoulcraft_furniture_canopy_jungle_lblue",
            "garden_breeze_outdoor_table_blue",
            "hananacraft_barrel_4",
            "hananacraft_glass_bottle_perfumesmall",
            "ghoulcraft_garden_winbasket_azure",
            "garden_breeze_red_vine_8",
            "hananacraft_stonepath4",
            "garden_breeze_vase1_lavender",
            "ghoulcraft_furniture_ikeashelf_dark",
            "ghoulcraft_garden_cyanstripe_awning",
            "ghoulcraft_garden_ficus",
            "ghoulcraft_garden_lattice_birch_empty",
            "ghoulcraft_furniture_spruce_fence_a12",
            "ghoulcraft_furniture_oak_fence_a06",
            "hananacraft_jungle_planks_drawer2",
            "ghoulcraft_garden_basket_apple",
            "garden_breeze_vase1_sunflower",
            "ghoulcraft_garden_trowel_dirt",
            "garden_breeze_brick_planter_orchid",
            "hananacraft_mossy_stone_bricks_4_stonepath",
            "garden_breeze_stone_windowbox_cornflower",
            "hananacraft_darkoak_planks_drawer3",
            "garden_breeze_expo_daisy",
            "garden_breeze_pink_vine_4",
            "hananacraft_stone_4_stonepath",
            "garden_breeze_bike_yellow_hydrangea_blue",
            "ghoulcraft_garden_lattice_spruce_empty",
            "hananacraft_green_wool_4_tablecloth",
            "ghoulcraft_furniture_canopy_oak_orange",
            "ghoulcraft_furniture_barstool1oak",
            "ghoulcraft_furniture_loungechair1white",
            "ghoulcraft_furniture_easel_jungle",
            "ghoulcraft_furniture_canopy_birch_black",
            "hananacraft_birch_planks_wstool2",
            "ghoulcraft_garden_pinksucc_shortfat",
            "ghoulcraft_furniture_barstool4acacia",
            "ghoulcraft_furniture_canopy_acacia_brown",
            "ghoulcraft_furniture_canopy_jungle_white",
            "garden_breeze_columpio_bench_acacia",
            "garden_breeze_bench_planks",
            "garden_breeze_stone_windowbox_wtulip",
            "garden_breeze_darkoak_planter_poppy",
            "hananacraft_stonepath3",
            "hananacraft_spruce_planks_stairs1",
            "garden_breeze_stone_windowbox_peony",
            "garden_breeze_red_mushroom_1",
            "garden_breeze_bike_lilac_hydrangea_blue",
            "hananacraft_oak_planks_woodenpath3",
            "hananacraft_darkoak_planks_drawer0",
            "hananacraft_lantern_7",
            "garden_breeze_stone_windowbox_otulip",
            "hananacraft_darkoak_planks_drawer2",
            "hananacraft_spruce_planks_3_wallshelf",
            "garden_breeze_hanging_plant1_top",
            "ghoulcraft_furniture_barstool3oak",
            "ghoulcraft_furniture_canopy_acacia_red",
            "hananacraft_dark_oak_planks_woodenpath3",
            "hananacraft_red_wool_3_tablecloth",
            "garden_breeze_bike_pink_hydrangea_pink",
            "ghoulcraft_garden_winbasket_wither",
            "ghoulcraft_furniture_jungle_fence_a07",
            "ghoulcraft_furniture_chair4spruce",
            "ghoulcraft_garden_trowel",
            "ghoulcraft_furniture_tablecloth_red",
            "garden_breeze_basket_daisy",
            "garden_breeze_wisteria_4_white",
            "ghoulcraft_garden_lattice_dark_flower",
            "hananacraft_darkoak_planks_2_bfloorshelf",
            "garden_breeze_wisteria_6_white",
            "hananacraft_acacia_planks_1_table",
            "hananacraft_spruce_planks_4_floorshelf",
            "ghoulcraft_garden_lgray_awning",
            "ghoulcraft_furniture_bunkbed_jungle",
            "garden_breeze_birch_planter_allium",
            "garden_breeze_vase2_rose_pink",
            "ghoulcraft_garden_shutter_pink",
            "hananacraft_oak_planks_drawer2",
            "hananacraft_stone_2_stonepath",
            "garden_breeze_vase2_lavender",
            "ghoulcraft_garden_jalapeno",
            "hananacraft_darkoak_planks_1_wallshelf",
            "hananacraft_jungle_planks_stonecounter",
            "garden_breeze_birch_windowbox_lilac",
            "hananacraft_wallshelf",
            "ghoulcraft_furniture_dark_oak_fence_a07",
            "hananacraft_stone_bricks_4_stonepath",
            "hananacraft_feather_1_penholder",
            "hananacraft_birch_planks_wdrawer6",
            "hananacraft_orange_carpet_1_stairs",
            "hananacraft_iron_ingot_3_steeltap",
            "garden_breeze_basket_sunflower",
            "hananacraft_jungle_planks_stonebrickcounter",
            "hananacraft_darkoak_planks_drawer9",
            "hananacraft_birch_planks_wdrawer4",
            "ghoulcraft_furniture_chair3acacia",
            "hananacraft_birch_planks_stairs1",
            "hananacraft_gray_carpet_1_stairs",
            "hananacraft_flower_pot_1_pot",
            "hananacraft_oak_planks_drawer1",
            "hananacraft_acacia_planks_drawer0",
            "ghoulcraft_furniture_tablecloth_cyan",
            "hananacraft_darkoak_planks_bdrawer6",
            "garden_breeze_bird_house_1",
            "ghoulcraft_furniture_clothesline3",
            "garden_breeze_vase4_hydrangea_pink",
            "ghoulcraft_furniture_canopy_oak_yellow",
            "ghoulcraft_garden_lattice_oak_flower",
            "hananacraft_barrel_3",
            "ghoulcraft_garden_grapes_green",
            "hananacraft_birch_planks_stonecounter",
            "garden_breeze_pink_vine_8",
            "ghoulcraft_garden_winbasket_lilac",
            "hananacraft_birch_planks_1_wfloorshelf",
            "hananacraft_drawer2",
            "ghoulcraft_furniture_darkoak_fence_a12",
            "ghoulcraft_garden_greenhouse_spruce",
            "garden_breeze_vase1_hydrangea_pink",
            "hananacraft_lantern_4",
            "hananacraft_oak_planks_stool2",
            "hananacraft_jungle_planks_stool3",
            "garden_breeze_outdoor_table_lilac",
            "garden_breeze_bike_yellow_hydrangea_lilac",
            "hananacraft_darkoak_planks_tiledcounter",
            "ghoulcraft_furniture_logbed_birch",
            "hananacraft_darkoak_planks_stonebrickcounter",
            "garden_breeze_stone_windowbox_oxeye",
            "hananacraft_red_wool_3_rug",
            "garden_breeze_garden_bell_1",
            "ghoulcraft_garden_lettuce",
            "hananacraft_oak_planks_cabinet3",
            "garden_breeze_pink_vine_1",
            "hananacraft_blue_wool_2_tablecloth",
            "ghoulcraft_furniture_logbed_jungle",
            "garden_breeze_lantern_white_top",
            "ghoulcraft_furniture_canopy_dark_green",
            "ghoulcraft_garden_pepper_red",
            "garden_breeze_wisteria_4_lilac",
            "garden_breeze_green_vine_3",
            "hananacraft_darkoak_planks_4_wallshelf",
            "ghoulcraft_furniture_canopy_oak_gray",
            "ghoulcraft_furniture_tablecloth_lightblue",
            "ghoulcraft_furniture_logbed_dark",
            "garden_breeze_bike_mint_hydrangea_blue",
            "ghoulcraft_furniture_spruce_fence_a05",
            "ghoulcraft_furniture_canopy_jungle_brown",
            "hananacraft_paper_1_polaroid",
            "ghoulcraft_furniture_canopy_acacia_yellow",
            "ghoulcraft_furniture_tablecloth_pink",
            "garden_breeze_birch_planter_cornflower",
            "garden_breeze_outdoor_table_aqua",
            "ghoulcraft_furniture_canopy_oak_purple",
            "hananacraft_acacia_planks_3_floorshelf",
            "garden_breeze_vase3_rose_pink",
            "hananacraft_green_wool_3_tablecloth",
            "garden_breeze_darkoak_windowbox_sunflower",
            "garden_breeze_hanging_pansy_top",
            "hananacraft_stool6",
            "ghoulcraft_garden_winbasket_poppy",
            "garden_breeze_basket_rose_red",
            "ghoulcraft_garden_winbasket_cornflower",
            "hananacraft_acacia_planks_drawer2",
            "ghoulcraft_furniture_dark_oak_fence_a09",
            "hananacraft_iron_block_1_oldtv",
            "ghoulcraft_garden_shutter_blue",
            "ghoulcraft_furniture_tablecloth_magenta",
            "garden_breeze_bike_mint_hydrangea_pink",
            "ghoulcraft_furniture_bed_iron3",
            "garden_breeze_wisteria_11_white",
            "hananacraft_spruce_planks_drawer0",
            "ghoulcraft_furniture_bunkbed_acacia",
            "hananacraft_iron_ingot_pcamera",
            "hananacraft_green_wool_stool5",
            "hananacraft_darkoak_planks_drawer7",
            "hananacraft_birch_planks_wdrawer0",
            "ghoulcraft_furniture_canopy_jungle_red",
            "garden_breeze_doormat_1",
            "ghoulcraft_furniture_bunkbed_spruce",
            "garden_breeze_stone_windowbox_ptulip",
            "garden_breeze_bike_yellow_hydrangea_pink",
            "hananacraft_iron_ingot_1_silvertap",
            "ghoulcraft_garden_pepper_yellow",
            "ghoulcraft_furniture_drawers_birch",
            "hananacraft_white_wool_3_white",
            "garden_breeze_hanging_poppy_top",
            "hananacraft_birch_planks_4_wallshelf",
            "garden_breeze_hanging_plant1_wall",
            "ghoulcraft_furniture_barstool2birch",
            "hananacraft_acacia_planks_1_floorshelf",
            "hananacraft_red_mushroom_mushstool",
            "hananacraft_jungle_planks_4_wallshelf",
            "garden_breeze_expo_hydrangea_pink",
            "ghoulcraft_garden_winbasket_daisy",
            "garden_breeze_brick_windowbox_orchid",
            "ghoulcraft_furniture_canopy_dark_gray",
            "ghoulcraft_furniture_canopy_spruce_white",
            "hananacraft_magenta_carpet_1_stairs",
            "ghoulcraft_furniture_barstool3acacia",
            "ghoulcraft_garden_blackstripe_awning",
            "hananacraft_birch_planks_wdrawer2",
            "hananacraft_drawer6",
            "ghoulcraft_furniture_bunkbed_birch",
            "garden_breeze_brick_windowbox_peony",
            "garden_breeze_bird_house_2",
            "hananacraft_spruce_planks_1_table",
            "garden_breeze_birch_planter_orchid",
            "ghoulcraft_furniture_beachchair1blue",
            "hananacraft_jungle_planks_1_floorshelf",
            "garden_breeze_vase3_pansy",
            "ghoulcraft_furniture_chair3birch",
            "garden_breeze_wisteria_9_white",
            "ghoulcraft_furniture_chair2spruce",
            "garden_breeze_bird_house_5",
            "hananacraft_birch_planks_drawer5",
            "ghoulcraft_furniture_drawers_jungle",
            "hananacraft_flower_pot_6_plant",
            "ghoulcraft_garden_lime_awning",
            "garden_breeze_stone_windowbox_poppy",
            "hananacraft_acacia_planks_gstool1",
            "hananacraft_spruce_planks_stool1",
            "hananacraft_jungle_planks_drawer0",
            "garden_breeze_birch_windowbox_sunflower",
            "ghoulcraft_furniture_canopy_jungle_yellow",
            "ghoulcraft_furniture_canopy_birch_magenta",
            "garden_breeze_vase3_lavender",
            "hananacraft_orange_wool_2_tablecloth",
            "hananacraft_acacia_planks_woodenpath3",
            "hananacraft_birch_planks_woodenpath2",
            "ghoulcraft_furniture_barstool2darkoak",
            "ghoulcraft_garden_greengrape_barrel",
            "garden_breeze_stone_windowbox_sunflower",
            "hananacraft_jungle_planks_3_floorshelf",
            "ghoulcraft_furniture_bed_iron7",
            "ghoulcraft_furniture_uprightpiano_wood",
            "hananacraft_quartz_block_counter1",
            "garden_breeze_columpio_arbol_dark_oak",
            "garden_breeze_red_vine_5",
            "garden_breeze_wisteria_3_lilac",
            "garden_breeze_wisteria_8_white",
            "hananacraft_brown_wool_4_rug",
            "hananacraft_white_wool_2_white",
            "garden_breeze_brown_vine_1",
            "garden_breeze_metal_bench_green",
            "garden_breeze_expo_rose_red",
            "hananacraft_leather_boots_3_shoes",
            "garden_breeze_vase3_daffodil",
            "ghoulcraft_furniture_uprightpiano_black",
            "ghoulcraft_garden_shutter_red",
            "ghoulcraft_furniture_chair4darkoak",
            "hananacraft_stool2",
            "garden_breeze_vase2_hydrangea_lilac",
            "garden_breeze_columpio_arbol_oak",
            "hananacraft_mossy_stone_bricks_1_stonepath",
            "ghoulcraft_furniture_tallshelf_jungle",
            "garden_breeze_stone_windowbox_azure",
            "hananacraft_pink_wool_2_tablecloth",
            "hananacraft_painting_pinkaltbf",
            "ghoulcraft_garden_shutter_dark",
            "garden_breeze_brick_windowbox_otulip",
            "hananacraft_birch_planks_stool3",
            "ghoulcraft_furniture_chair2acacia",
            "hananacraft_oak_leaves_3_wisteria",
            "garden_breeze_birch_planter_sunflower",
            "ghoulcraft_furniture_spruce_fence_a06",
            "hananacraft_acacia_planks_drawer1",
            "hananacraft_spruce_planks_2_floorshelf",
            "garden_breeze_birch_windowbox_azure",
            "garden_breeze_brick_planter_cornflower",
            "hananacraft_cobblestone_5_stonepath",
            "ghoulcraft_furniture_canopy_spruce_orange",
            "hananacraft_gray_wool_2_tablecloth",
            "garden_breeze_bike_lilac_hydrangea_lilac",
            "ghoulcraft_furniture_tablecloth_yellow",
            "hananacraft_cobblestone_4_stonepath",
            "hananacraft_drawer4",
            "ghoulcraft_furniture_birch_fence_a10",
            "garden_breeze_red_mushroom_2",
            "ghoulcraft_furniture_bohopillow_blue",
            "hananacraft_acacia_planks_drawer6",
            "ghoulcraft_furniture_canopy_jungle_lime",
            "hananacraft_oak_leaves_4_floweringleaves",
            "hananacraft_jungle_planks_stool1",
            "hananacraft_grass_hherbs",
            "hananacraft_birch_planks_drawer9",
            "ghoulcraft_garden_white_awning",
            "garden_breeze_red_vine_2",
            "ghoulcraft_furniture_acacia_fence_a14",
            "hananacraft_oak_planks_1_bench",
            "hananacraft_oak_planks_3_floorshelf",
            "ghoulcraft_furniture_jungle_fence_a06",
            "ghoulcraft_furniture_bed_iron_brown",
            "ghoulcraft_furniture_canopy_jungle_black",
            "ghoulcraft_garden_magentastripe_awning",
            "ghoulcraft_garden_apiary_big",
            "hananacraft_light_gray_carpet_1_stairs",
            "garden_breeze_brick_windowbox_rose",
            "ghoulcraft_furniture_faerielights",
            "ghoulcraft_garden_wheelbarrow_blue",
            "garden_breeze_hanging_daisy_top",
            "ghoulcraft_garden_greenhouse_oak",
            "ghoulcraft_garden_pinksucc_double",
            "hananacraft_spruce_planks_cabinet1",
            "hananacraft_yellow_wool_2_tablecloth",
            "hananacraft_birch_planks_wstonebrickcounter",
            "garden_breeze_expo_daffodil",
            "ghoulcraft_furniture_canopy_spruce_lime",
            "hananacraft_flower_pot_4_plant",
            "hananacraft_iron_ingot_1_goldtap",
            "hananacraft_birch_planks_3_wallshelf",
            "garden_breeze_stone_windowbox_dandelion",
            "ghoulcraft_garden_shutter_green",
            "garden_breeze_vase4_hydrangea_white",
            "ghoulcraft_garden_pot_stacked2",
            "hananacraft_stonepath2",
            "garden_breeze_vase2_hydrangea_blue",
            "ghoulcraft_garden_onion",
            "ghoulcraft_furniture_barstool4birch",
            "garden_breeze_brick_planter_wither",
            "garden_breeze_birch_windowbox_wtulip",
            "hananacraft_wallshelf2",
            "ghoulcraft_furniture_drawers_spruce",
            "ghoulcraft_furniture_oak_fence_a02",
            "ghoulcraft_garden_pepper_green",
            "ghoulcraft_furniture_jungle_fence_a10",
            "garden_breeze_bird_house_4",
            "hananacraft_acacia_planks_drawer8",
            "garden_breeze_expo_poppy",
            "hananacraft_mossy_cobblestone_1_stonepath",
            "hananacraft_blue_carpet_1_stairs",
            "garden_breeze_outdoor_chair_pillow_lilac",
            "hananacraft_acacia_planks_drawer3",
            "ghoulcraft_garden_sprouts2",
            "ghoulcraft_garden_shutter_purple",
            "garden_breeze_brick_planter_ptulip",
            "garden_breeze_bike_pink_hydrangea_blue",
            "hananacraft_oak_planks_stonebrickcounter",
            "hananacraft_drawer5",
            "ghoulcraft_garden_apiary",
            "ghoulcraft_furniture_barstool3jungle",
            "hananacraft_darkoak_planks_3_bwallshelf",
            "hananacraft_iron_ingot_2_steeltap",
            "ghoulcraft_furniture_dark_oak_fence_a08",
            "hananacraft_oak_leaves_4_wisteria",
            "garden_breeze_birch_planter_wtulip",
            "ghoulcraft_furniture_oak_fence_a08",
            "hananacraft_mossy_cobblestone_2_stonepath",
            "hananacraft_pathedge1",
            "garden_breeze_red_vine_6",
            "ghoulcraft_furniture_barstool4spruce",
            "hananacraft_spruce_planks_3_floorshelf",
            "ghoulcraft_furniture_chair1birch",
            "garden_breeze_darkoak_windowbox_allium",
            "hananacraft_yellow_carpet_1_stairs",
            "garden_breeze_brick_planter_azure",
            "hananacraft_red_wool_5_tablecloth",
            "hananacraft_spruce_planks_drawer5",
            "hananacraft_acacia_planks_4_gfloorshelf",
            "hananacraft_mossy_cobblestone_1_pathedge1",
            "ghoulcraft_furniture_canopy_oak_lblue",
            "garden_breeze_bench_log",
            "hananacraft_darkoak_planks_drawer5",
            "hananacraft_smooth_stone_1_stonepath",
            "hananacraft_light_blue_carpet_1_stairs",
            "garden_breeze_vase2_hydrangea_pink",
            "hananacraft_birch_planks_3_wfloorshelf",
            "ghoulcraft_garden_rabbithutch",
            "garden_breeze_brick_windowbox_allium",
            "garden_breeze_vase4_pansy",
            "ghoulcraft_furniture_birch_fence_a11",
            "garden_breeze_stone_windowbox_orchid",
            "ghoulcraft_garden_lattice_acacia_empty",
            "ghoulcraft_garden_purple_awning",
            "ghoulcraft_furniture_bunkmatch_spruce",
            "hananacraft_green_wool_2_rug",
            "ghoulcraft_garden_basket_carrot",
            "garden_breeze_wisteria_13_lilac",
            "hananacraft_acacia_planks_cabinet3",
            "ghoulcraft_furniture_tablecloth_white",
            "hananacraft_jungle_planks_drawer8",
            "ghoulcraft_furniture_tablecloth_orange",
            "garden_breeze_green_vine_7",
            "hananacraft_birch_planks_wtiledcounter",
            "ghoulcraft_furniture_canopy_spruce_lblue",
            "garden_breeze_birch_planter_lily",
            "garden_breeze_wisteria_7_white",
            "garden_breeze_hanging_hydrangeapink_top",
            "hananacraft_acacia_planks_stairs1",
            "ghoulcraft_furniture_canopy_birch_white",
            "ghoulcraft_furniture_canopy_dark_yellow",
            "ghoulcraft_furniture_spruce_fence_a07",
            "ghoulcraft_garden_tomato",
            "hananacraft_darkoak_planks_bstonebrickcounter",
            "ghoulcraft_furniture_tablecloth_black",
            "hananacraft_glass_3_display",
            "ghoulcraft_garden_winbasket_rtulip",
            "garden_breeze_columpio_arbol_acacia",
            "hananacraft_string_clothesline_floatingsheet",
            "hananacraft_darkoak_planks_4_floorshelf",
            "ghoulcraft_furniture_bed_iron_cyan",
            "ghoulcraft_furniture_bunkbed_oak",
            "hananacraft_spruce_planks_stool3",
            "ghoulcraft_furniture_bohopillow_green",
            "ghoulcraft_furniture_tablecloth_blue",
            "ghoulcraft_furniture_jungle_fence_a13",
            "hananacraft_darkoak_planks_btiledcounter",
            "hananacraft_spruce_planks_drawer7",
            "garden_breeze_outdoor_table_pink",
            "ghoulcraft_furniture_dresser_oak",
            "hananacraft_stone_1_table",
            "ghoulcraft_garden_purplegrape_barrel",
            "hananacraft_iron_ingot_1_steeltap",
            "ghoulcraft_garden_brown_awning",
            "garden_breeze_birch_windowbox_dandelion",
            "ghoulcraft_furniture_canopy_acacia_purple",
            "ghoulcraft_furniture_dresser_jungle",
            "ghoulcraft_garden_brownstripe_awning",
            "hananacraft_mossy_stone_bricks_2_stonepath",
            "hananacraft_smooth_stone_5_stonepath",
            "hananacraft_white_carpet_1_stairs",
            "ghoulcraft_furniture_canopy_acacia_green",
            "hananacraft_brown_wool_5_tablecloth",
            "garden_breeze_led_lights_block",
            "ghoulcraft_garden_eggplant",
            "hananacraft_barrel_2_emptybasket",
            "ghoulcraft_furniture_crib_pink",
            "hananacraft_stool4",
            "ghoulcraft_garden_shutter_lblue",
            "hananacraft_acacia_planks_2_gfloorshelf",
            "ghoulcraft_furniture_canopy_oak_blue",
            "ghoulcraft_furniture_canopy_acacia_lgray",
            "ghoulcraft_garden_magenta_awning",
            "ghoulcraft_furniture_beachchair1lime",
            "ghoulcraft_garden_wheelbarrow_red",
            "hananacraft_birch_planks_drawer0",
            "ghoulcraft_furniture_barstool1birch",
            "ghoulcraft_furniture_barstool1jungle",
            "ghoulcraft_garden_greenstripe_awning",
            "garden_breeze_pink_vine_6",
            "ghoulcraft_furniture_canopy_spruce_yellow",
            "garden_breeze_outdoor_chair_pillow_birch",
            "garden_breeze_wheelbarrow_darkoak",
            "hananacraft_cabinet2",
            "hananacraft_oak_planks_woodenpath1",
            "ghoulcraft_garden_blueberrybush",
            "garden_breeze_expo_lavender",
            "hananacraft_string_clothesline_blue",
            "garden_breeze_brick_windowbox_dandelion",
            "hananacraft_counter",
            "hananacraft_acacia_planks_gdrawer2",
            "hananacraft_birch_planks_wdrawer7",
            "garden_breeze_brown_vine_8",
            "garden_breeze_brick_windowbox_wtulip",
            "ghoulcraft_furniture_canopy_oak_brown",
            "garden_breeze_wisteria_13_white",
            "ghoulcraft_furniture_canopy_oak_magenta",
            "hananacraft_darkoak_planks_bstool3",
            "garden_breeze_hanging_poppy_wall",
            "ghoulcraft_furniture_bed_iron5",
            "ghoulcraft_garden_gray_awning",
            "hananacraft_magenta_wool_2_tablecloth",
            "ghoulcraft_furniture_uprightpiano_white",
            "ghoulcraft_furniture_bunkmatch_birch",
            "hananacraft_birch_planks_wdrawer3",
            "garden_breeze_darkoak_windowbox_rtulip",
            "garden_breeze_columpio_bench_oak",
            "garden_breeze_vase3_poppy",
            "ghoulcraft_furniture_acacia_fence_a07",
            "ghoulcraft_furniture_bunkmatch_acacia",
            "hananacraft_darkoak_planks_drawer6",
            "garden_breeze_vase4_hydrangea_blue",
            "garden_breeze_stone_windowbox_rtulip",
            "ghoulcraft_furniture_canopy_dark_blue",
            "hananacraft_stone_bricks_3_stonepath",
            "garden_breeze_brick_windowbox_cornflower",
            "garden_breeze_expo_hydrangea_white",
            "ghoulcraft_furniture_chair2darkoak",
            "hananacraft_acacia_planks_gstool3",
            "garden_breeze_columpio_arbol_birch",
            "ghoulcraft_garden_winbasket_dand",
            "ghoulcraft_furniture_spruce_fence_a11",
            "ghoulcraft_garden_shutter_magenta",
            "ghoulcraft_garden_graystripe_awning",
            "ghoulcraft_furniture_tablecloth_gray",
            "garden_breeze_darkoak_planter_peony",
            "garden_breeze_outdoor_table_darkoak",
            "ghoulcraft_furniture_easel_oak",
            "garden_breeze_bench_stone",
            "garden_breeze_birch_planter_rose",
            "hananacraft_acacia_planks_woodenpath2",
            "hananacraft_green_wool_5_tablecloth",
            "ghoulcraft_furniture_bed_iron_white",
            "ghoulcraft_furniture_birch_fence_a03",
            "garden_breeze_basket_lavender",
            "garden_breeze_expo_hydrangea_lilac",
            "garden_breeze_expo_sunflower",
            "ghoulcraft_furniture_chair1jungle",
            "ghoulcraft_garden_lattice_dark_empty",
            "hananacraft_oak_leaves_2_floweringleaves",
            "garden_breeze_green_vine_2",
            "hananacraft_birch_planks_4_wfloorshelf",
            "ghoulcraft_furniture_spruce_fence_a10",
            "hananacraft_oak_leaves_1_floweringleaves",
            "hananacraft_acacia_planks_stonecounter",
            "garden_breeze_darkoak_planter_dandelion",
            "garden_breeze_pink_vine_3",
            "garden_breeze_window_flower_2",
            "garden_breeze_red_vine_7",
            "garden_breeze_metal_table_white",
            "ghoulcraft_garden_picnicblanket_red",
            "ghoulcraft_furniture_chair4birch",
            "garden_breeze_brick_planter_dandelion",
            "garden_breeze_expo_rose_pink",
            "ghoulcraft_furniture_tallcabinet_racacia",
            "garden_breeze_outdoor_chair_pillow_aqua",
            "hananacraft_acacia_planks_drawer4",
            "hananacraft_cobblestone_1_stonepath",
            "hananacraft_iron_ingot_2_recordplayer",
            "hananacraft_acacia_planks_gtiledcounter",
            "hananacraft_oak_planks_1_table",
            "hananacraft_acacia_planks_tiledcounter",
            "ghoulcraft_furniture_barstool3darkoak",
            "ghoulcraft_garden_winbasket_otulip",
            "hananacraft_purple_wool_2_tablecloth",
            "ghoulcraft_garden_lblue_awning",
            "hananacraft_spruce_planks_drawer1",
            "ghoulcraft_garden_pink_awning",
            "hananacraft_mossy_stone_bricks_3_stonepath",
            "ghoulcraft_furniture_drawers_oak",
            "ghoulcraft_furniture_canopy_birch_lgray",
            "hananacraft_spruce_planks_drawer2",
            "hananacraft_spruce_planks_4_wallshelf",
            "garden_breeze_basket_pansy",
            "garden_breeze_vase1_wheat",
            "hananacraft_darkoak_planks_drawer8",
            "ghoulcraft_furniture_canopy_jungle_orange",
            "ghoulcraft_furniture_beachchair1yellow",
            "hananacraft_stone_5_stonepath",
            "hananacraft_spruce_planks_stonebrickcounter",
            "ghoulcraft_furniture_oak_fence_a13",
            "hananacraft_stick_hanger1",
            "garden_breeze_vase2_hydrangea_white",
            "hananacraft_darkoak_planks_bdrawer0",
            "garden_breeze_vase2_rose_red",
            "ghoulcraft_furniture_tablecloth_green",
            "ghoulcraft_garden_lbluestripe_awning",
            "ghoulcraft_garden_hose2",
            "garden_breeze_darkoak_planter_azure",
            "garden_breeze_wisteria_8_lilac",
            "ghoulcraft_furniture_jungle_fence_a14",
            "garden_breeze_columpio_bench_spruce",
            "hananacraft_leather_boots_2_shoes",
            "ghoulcraft_furniture_crib_yellow",
            "garden_breeze_metal_bench_white",
            "hananacraft_acacia_planks_stairs2",
            "ghoulcraft_furniture_tallshelf_spruce",
            "garden_breeze_brick_windowbox_lilac",
            "ghoulcraft_garden_cornfield",
            "hananacraft_red_wool_4_rug",
            "hananacraft_birch_planks_wdrawer5",
            "hananacraft_stone_3_stonepath",
            "garden_breeze_basket_wheat",
            "garden_breeze_brick_windowbox_ptulip",
            "garden_breeze_vase2_poppy",
            "hananacraft_woodenpath1",
            "garden_breeze_window_flower_7",
            "hananacraft_acacia_planks_drawer7",
            "hananacraft_darkoak_planks_2_wallshelf",
            "garden_breeze_wisteria_2_white",
            "ghoulcraft_furniture_tablecloth_lgray",
            "garden_breeze_wisteria_12_white",
            "garden_breeze_wisteria_10_lilac",
            "ghoulcraft_furniture_logbed_oak",
            "ghoulcraft_furniture_oak_fence_a09",
            "ghoulcraft_furniture_oak_fence_a03",
            "garden_breeze_birch_windowbox_allium",
            "hananacraft_acacia_planks_4_gwallshelf",
            "hananacraft_stick_1_makeup",
            "hananacraft_floorshelf2",
            "ghoulcraft_furniture_tallcabinet_ldark",
            "hananacraft_white_wool_2_tablecloth",
            "hananacraft_darkoak_planks_stonecounter",
            "hananacraft_spruce_planks_tiledcounter",
            "hananacraft_spruce_planks_stairs2",
            "hananacraft_acacia_planks_woodenpath1",
            "hananacraft_stone_bricks_5_stonepath",
            "garden_breeze_darkoak_planter_sunflower",
            "hananacraft_spruce_planks_2_wallshelf",
            "hananacraft_darkoak_planks_2_bwallshelf",
            "ghoulcraft_furniture_canopy_spruce_pink",
            "hananacraft_stonepath1",
            "hananacraft_drawer9",
            "hananacraft_birch_planks_drawer6",
            "hananacraft_oak_planks_4_floorshelf",
            "hananacraft_spruce_planks_drawer6",
            "garden_breeze_brown_vine_7",
            "garden_breeze_brick_windowbox_oxeye",
            "hananacraft_birch_planks_wdrawer8",
            "hananacraft_birch_planks_1_table",
            "hananacraft_jungle_planks_4_floorshelf",
            "hananacraft_birch_planks_cabinet2",
            "ghoulcraft_furniture_bed_iron2",
            "ghoulcraft_furniture_clothesline2",
            "ghoulcraft_furniture_acacia_fence_a09",
            "ghoulcraft_furniture_logbed_spruce",
            "ghoulcraft_furniture_tallshelf_birch",
            "garden_breeze_vase2_daisy",
            "ghoulcraft_garden_chili",
            "hananacraft_birch_planks_2_wfloorshelf",
            "ghoulcraft_garden_orangestripe_awning",
            "garden_breeze_hanging_hydrangeawhite_wall",
            "hananacraft_iron_block_1_oldradio",
            "ghoulcraft_furniture_canopy_oak_pink",
            "ghoulcraft_furniture_acacia_fence_a13",
            "garden_breeze_brick_planter_peony",
            "ghoulcraft_furniture_drawers_dark",
            "garden_breeze_expo_wheat",
            "garden_breeze_wisteria_10_white",
            "ghoulcraft_furniture_chair1darkoak",
            "ghoulcraft_furniture_hammock_white",
            "ghoulcraft_furniture_oak_fence_a05",
            "ghoulcraft_garden_winbasket_rose",
            "garden_breeze_birch_windowbox_lily",
            "garden_breeze_darkoak_windowbox_azure",
            "ghoulcraft_garden_lattice_white_empty",
            "hananacraft_acacia_planks_gdrawer5",
            "ghoulcraft_furniture_acacia_fence_a05",
            "ghoulcraft_furniture_canopy_jungle_lgray",
            "ghoulcraft_furniture_birch_fence_a04",
            "hananacraft_jungle_planks_drawer5",
            "garden_breeze_darkoak_windowbox_wither",
            "garden_breeze_wheelbarrow_spruce",
            "hananacraft_birch_planks_woodenpath3",
            "hananacraft_darkoak_planks_stool1",
            "hananacraft_birch_planks_wdrawer9",
            "ghoulcraft_furniture_crib_lgray",
            "ghoulcraft_furniture_canopy_jungle_blue",
            "garden_breeze_window_flower_8",
            "ghoulcraft_furniture_chair2jungle",
            "ghoulcraft_garden_winbasket_peony",
            "garden_breeze_green_vine_1",
            "hananacraft_birch_planks_drawer1",
            "hananacraft_spruce_planks_drawer3",
            "garden_breeze_hanging_daffodil_wall",
            "garden_breeze_birch_planter_dandelion",
            "garden_breeze_vase3_wheat",
            "garden_breeze_pile_of_dirt",
            "hananacraft_oak_planks_1_wallshelf",
            "garden_breeze_boots_red",
            "garden_breeze_bird_house_3",
            "garden_breeze_darkoak_planter_ptulip",
            "garden_breeze_columpio_bench_dark_oak",
            "garden_breeze_birch_windowbox_poppy",
            "garden_breeze_wisteria_5_white",
            "ghoulcraft_furniture_chair4oak",
            "garden_breeze_stone_windowbox_allium",
            "garden_breeze_stone_windowbox_rose",
            "garden_breeze_vase1_daffodil",
            "hananacraft_light_blue_wool_2_tablecloth",
            "ghoulcraft_garden_shutter_oak",
            "garden_breeze_outdoor_table_birch",
            "ghoulcraft_garden_yellow_awning",
            "ghoulcraft_furniture_directorchair_black",
            "hananacraft_iron_ingot_3_goldtap",
            "ghoulcraft_furniture_dark_oak_fence_a02",
            "hananacraft_birch_planks_woodenpath1",
            "ghoulcraft_furniture_canopy_dark_red",
            "ghoulcraft_furniture_barstool1spruce",
            "hananacraft_flower_pot_7_plant",
            "hananacraft_drawer0",
            "hananacraft_brown_wool_stool4",
            "hananacraft_oak_leaves_6_floweringleaves",
            "hananacraft_oak_planks_cabinet2",
            "ghoulcraft_furniture_hammock_blue",
            "hananacraft_darkoak_planks_bstool1",
            "ghoulcraft_furniture_canopy_oak_green",
            "hananacraft_acacia_planks_gstonecounter",
            "ghoulcraft_garden_shutter_brown",
            "garden_breeze_pink_vine_7",
            "garden_breeze_metal_table_black",
            "hananacraft_cobblestone_3_stonepath",
            "garden_breeze_outdoor_table_orange",
            "ghoulcraft_garden_coop",
            "garden_breeze_hanging_hydrangeablue_wall",
            "ghoulcraft_furniture_jungle_fence_a03",
            "ghoulcraft_garden_succulent2",
            "ghoulcraft_garden_greenhouse_birch",
            "ghoulcraft_garden_orange_awning",
            "hananacraft_spruce_planks_woodenpath2",
            "ghoulcraft_garden_grapes_red",
            "ghoulcraft_garden_basket_empty",
            "ghoulcraft_furniture_fp_brown_plain",
            "hananacraft_acacia_planks_4_floorshelf",
            "garden_breeze_bike_lilac_hydrangea_white",
            "hananacraft_flower_pot_8_plant",
            "hananacraft_glass_1_display",
            "ghoulcraft_furniture_acacia_fence_a10",
            "ghoulcraft_garden_toolrack1",
            "hananacraft_iron_ingot_1_tableclock",
            "garden_breeze_birch_planter_wither",
            "garden_breeze_stone_windowbox_lily",
            "garden_breeze_brick_windowbox_wither",
            "garden_breeze_birch_planter_ptulip",
            "ghoulcraft_furniture_canopy_acacia_lblue",
            "hananacraft_stone_bricks_2_stonepath",
            "hananacraft_oak_leaves_5_floweringleaves",
            "ghoulcraft_furniture_ikeashelf_oak",
            "hananacraft_brown_carpet_1_stairs",
            "garden_breeze_vase2_pansy",
            "hananacraft_barrel_1_emptybasket",
            "ghoulcraft_furniture_canopy_dark_magenta",
            "garden_breeze_brick_windowbox_rtulip",
            "garden_breeze_darkoak_windowbox_wtulip",
            "hananacraft_iron_ingot_2_goldtap",
            "garden_breeze_hanging_pansy_wall",
            "hananacraft_birch_planks_stonebrickcounter",
            "ghoulcraft_furniture_canopy_jungle_gray",
            "hananacraft_darkoak_planks_bdrawer2",
            "garden_breeze_window_flower_1",
            "hananacraft_black_wool_2_tablecloth",
            "ghoulcraft_furniture_canopy_spruce_purple",
            "hananacraft_iron_ingot_2_tableclock",
            "garden_breeze_window_flower_3",
            "hananacraft_red_nether_bricks_1_pathedge1",
            "hananacraft_acacia_planks_3_gwallshelf",
            "ghoulcraft_furniture_gamerchair_blue",
            "hananacraft_acacia_planks_3_wallshelf",
            "garden_breeze_birch_planter_peony",
            "garden_breeze_hanging_hydrangealilac_top",
            "ghoulcraft_garden_pot_spilled",
            "ghoulcraft_furniture_tallcabinet_rspruce",
            "garden_breeze_vase3_daisy",
            "ghoulcraft_garden_greenhouse_dark",
            "hananacraft_lantern_6",
            "garden_breeze_vase2_sunflower",
            "hananacraft_mossy_cobblestone_5_stonepath",
            "garden_breeze_columpio_arbol_spruce",
            "hananacraft_drawer8",
            "hananacraft_darkoak_planks_1_floorshelf",
            "ghoulcraft_furniture_canopy_acacia_black",
            "hananacraft_oak_planks_cabinet1",
            "hananacraft_stairs1",
            "garden_breeze_vase1_rose_pink",
            "hananacraft_string_clothesline_sheet",
            "hananacraft_smooth_stone_2_stonepath",
            "hananacraft_acacia_planks_gstool2",
            "ghoulcraft_furniture_canopy_jungle_pink",
            "ghoulcraft_garden_greenhouse_quartz",
            "ghoulcraft_garden_lgraystripe_awning",
            "ghoulcraft_furniture_dresser_birch",
            "hananacraft_acacia_planks_gdrawer4",
            "hananacraft_darkoak_planks_1_bfloorshelf",
            "garden_breeze_basket_poppy",
            "garden_breeze_brick_planter_oxeye",
            "hananacraft_cyan_wool_2_tablecloth",
            "ghoulcraft_garden_lattice_oak_empty",
            "hananacraft_mossy_cobblestone_3_stonepath",
            "ghoulcraft_furniture_ikeashelf_birch",
            "hananacraft_mossy_stone_bricks_1_pathedge1",
            "hananacraft_darkoak_planks_4_bwallshelf",
            "hananacraft_darkoak_planks_bstool2",
            "garden_breeze_red_vine_3",
            "hananacraft_birch_planks_drawer2",
            "garden_breeze_bike_blue_hydrangea_white",
            "hananacraft_doublewallshelf2",
            "ghoulcraft_furniture_barstool3birch",
            "garden_breeze_brown_vine_2",
            "ghoulcraft_furniture_barstool4oak",
            "garden_breeze_birch_windowbox_wither",
            "hananacraft_spruce_planks_stonecounter",
            "hananacraft_acacia_planks_cabinet2",
            "garden_breeze_basket_hydrangea_blue",
            "garden_breeze_doormat_2",
            "ghoulcraft_furniture_chair3jungle",
            "hananacraft_jungle_planks_tiledcounter",
            "hananacraft_cyan_carpet_1_stairs",
            "ghoulcraft_garden_shutter_spruce",
            "hananacraft_darkoak_planks_bdrawer8",
            "ghoulcraft_furniture_canopy_jungle_cyan",
            "hananacraft_acacia_planks_1_wallshelf",
            "ghoulcraft_furniture_tallshelf_dark",
            "ghoulcraft_furniture_canopy_birch_cyan",
            "ghoulcraft_furniture_dark_oak_fence_a04",
            "garden_breeze_wisteria_7_lilac",
            "ghoulcraft_furniture_tallcabinet_rbirch",
            "garden_breeze_outdoor_table_yellow",
            "ghoulcraft_furniture_barstool1darkoak",
            "garden_breeze_vase3_rose_red",
            "hananacraft_green_wool_stool4",
            "ghoulcraft_furniture_acacia_fence_a04",
            "ghoulcraft_garden_lattice_jungle_empty",
            "hananacraft_acacia_planks_gdrawer7",
            "hananacraft_smooth_stone_1_table",
            "hananacraft_acacia_planks_1_gfloorshelf",
            "ghoulcraft_furniture_bed_iron_gray",
            "hananacraft_oak_planks_stairs1",
            "hananacraft_oak_planks_2_wallshelf",
            "ghoulcraft_furniture_canopy_spruce_brown",
            "hananacraft_brown_wool_3_rug",
            "ghoulcraft_furniture_directorchair_red",
            "ghoulcraft_furniture_barstool2spruce",
            "ghoulcraft_furniture_canopy_acacia_pink",
            "garden_breeze_brick_planter_allium",
            "garden_breeze_vase1_pansy",
            "hananacraft_acacia_planks_gdrawer9",
            "hananacraft_acacia_planks_drawer9",
            "ghoulcraft_furniture_canopy_birch_green",
            "hananacraft_oak_planks_drawer0",
            "ghoulcraft_furniture_bed_iron4",
            "ghoulcraft_furniture_acacia_fence_a08",
            "ghoulcraft_furniture_clothesline1",
            "ghoulcraft_garden_greenhouse_acacia",
            "hananacraft_acacia_planks_2_gwallshelf",
            "garden_breeze_darkoak_windowbox_peony",
            "hananacraft_paper_2_polaroid",
            "hananacraft_oak_leaves_3_floweringleaves",
            "ghoulcraft_furniture_tallcabinet_lbirch",
            "ghoulcraft_furniture_gamerchair_red",
            "garden_breeze_vase4_poppy",
            "ghoulcraft_furniture_acacia_fence_a11",
            "ghoulcraft_garden_shutter_lgray",
            "garden_breeze_wheelbarrow_birch",
            "hananacraft_stick_hanger2",
            "hananacraft_flower_pot_5_plant",
            "ghoulcraft_furniture_chair4jungle",
            "hananacraft_painting_bluebf",
            "ghoulcraft_furniture_barstool2oak",
            "garden_breeze_columpio_bench_birch",
            "ghoulcraft_garden_lattice_spruce_flower",
            "garden_breeze_brown_vine_4",
            "ghoulcraft_furniture_canopy_spruce_green",
            "ghoulcraft_garden_succulent1",
            "ghoulcraft_garden_shutter_acacia",
            "hananacraft_acacia_planks_2_wallshelf",
            "ghoulcraft_furniture_chair2birch",
            "hananacraft_iron_block_3_oldtv",
            "ghoulcraft_garden_shutter_black",
            "garden_breeze_wooden_border_1",
            "hananacraft_spruce_planks_1_floorshelf",
            "hananacraft_oak_planks_drawer6",
            "hananacraft_smooth_stone_stool6",
            "ghoulcraft_furniture_canopy_jungle_magenta",
            "ghoulcraft_furniture_crib_lblue",
            "hananacraft_stool1",
            "garden_breeze_red_vine_4",
            "ghoulcraft_furniture_tablecloth_lightgray",
            "ghoulcraft_furniture_birch_fence_a05",
            "hananacraft_oak_planks_2_bench",
            "garden_breeze_bike_mint_hydrangea_lilac",
            "ghoulcraft_furniture_canopy_oak_lime",
            "ghoulcraft_furniture_oak_fence_a04",
            "hananacraft_white_wool_2_gray",
            "ghoulcraft_furniture_barstool4jungle",
            "ghoulcraft_furniture_dark_oak_fence_a06",
            "hananacraft_iron_ingot_3_recordplayer",
            "hananacraft_jungle_planks_drawer7",
            "garden_breeze_darkoak_planter_oxeye",
            "hananacraft_spruce_planks_drawer9",
            "ghoulcraft_furniture_bunkmatch_jungle",
            "garden_breeze_led_lights_log",
            "hananacraft_birch_planks_4_wwallshelf",
            "garden_breeze_darkoak_windowbox_ptulip",
            "garden_breeze_brick_windowbox_lily",
            "ghoulcraft_furniture_utah_teapot",
            "ghoulcraft_furniture_logbed_acacia",
            "garden_breeze_bike_blue_hydrangea_lilac",
            "garden_breeze_darkoak_planter_otulip",
            "garden_breeze_wisteria_1_lilac",
            "hananacraft_spruce_planks_stool2",
            "hananacraft_stool5",
            "hananacraft_birch_planks_cabinet3",
            "ghoulcraft_furniture_birdcage",
            "ghoulcraft_furniture_tallshelf_oak",
            "ghoulcraft_furniture_bed_iron_lgray",
            "hananacraft_darkoak_planks_3_wallshelf",
            "garden_breeze_window_flower_5",
            "hananacraft_red_carpet_1_stairs",
            "ghoulcraft_garden_basket_potato",
            "ghoulcraft_garden_sprouts1",
            "hananacraft_birch_planks_drawer3",
            "garden_breeze_outdoor_chair_pillow_acacia",
            "hananacraft_lime_carpet_1_stairs",
            "ghoulcraft_garden_winbasket_ptulip",
            "ghoulcraft_garden_lattice_white_flower",
            "hananacraft_cabinet3",
            "ghoulcraft_furniture_canopy_birch_brown",
            "garden_breeze_metal_chair_black",
            "ghoulcraft_furniture_beachchair1pink",
            "hananacraft_jungle_planks_drawer9",
            "garden_breeze_darkoak_planter_wtulip",
            "hananacraft_acacia_planks_2_floorshelf",
            "hananacraft_birch_planks_drawer4",
            "ghoulcraft_garden_shutter_lime",
            "ghoulcraft_furniture_chair2oak",
            "ghoulcraft_furniture_clothesline4",
            "hananacraft_darkoak_planks_stool2",
            "garden_breeze_vase1_poppy",
            "garden_breeze_boots_red_muddy",
            "ghoulcraft_furniture_tallcabinet_ljungle",
            "hananacraft_darkoak_planks_2_floorshelf",
            "ghoulcraft_furniture_dresser_spruce",
            "ghoulcraft_furniture_darkoak_fence_a13",
            "ghoulcraft_furniture_oak_fence_a07",
            "hananacraft_brown_wool_3_tablecloth",
            "hananacraft_darkoak_planks_drawer1",
            "hananacraft_iron_ingot_1_scissors",
            "hananacraft_lime_wool_2_tablecloth",
            "ghoulcraft_furniture_oak_fence_a14",
            "ghoulcraft_furniture_spruce_fence_a13",
            "hananacraft_dark_oak_planks_woodenpath2",
            "garden_breeze_red_vine_1",
            "hananacraft_birch_planks_stool2",
            "hananacraft_spruce_planks_cabinet2",
            "hananacraft_painting_pinkbf",
            "garden_breeze_basket_hydrangea_lilac",
            "hananacraft_cobblestone_2_stonepath",
            "hananacraft_smooth_stone_4_stonepath",
            "garden_breeze_vase4_rose_red",
            "hananacraft_green_carpet_1_stairs",
            "garden_breeze_birch_windowbox_oxeye",
            "hananacraft_acacia_planks_gdrawer0",
            "hananacraft_feather_1_tbholder",
            "ghoulcraft_furniture_jungle_fence_a02",
            "ghoulcraft_furniture_ironfoot",
            "garden_breeze_vase4_rose_pink",
            "ghoulcraft_furniture_canopy_birch_lblue",
            "ghoulcraft_garden_shutter_white",
            "ghoulcraft_furniture_canopy_acacia_lime",
            "hananacraft_mossy_cobblestone_4_stonepath",
            "hananacraft_jungle_planks_1_wallshelf",
            "garden_breeze_darkoak_windowbox_cornflower",
            "hananacraft_birch_planks_cabinet1",
            "hananacraft_acacia_planks_gdrawer3",
            "garden_breeze_darkoak_planter_cornflower",
            "garden_breeze_outdoor_chair_pillow_blue",
            "garden_breeze_brown_vine_6",
            "hananacraft_cabinet1",
            "garden_breeze_birch_windowbox_peony",
            "ghoulcraft_garden_shutter_birch",
            "garden_breeze_hanging_hydrangeapink_wall",
            "hananacraft_oak_planks_3_wallshelf",
            "garden_breeze_birch_windowbox_rose",
            "garden_breeze_vase4_sunflower",
            "hananacraft_leather_boots_1_shoes",
            "garden_breeze_vase1_hydrangea_blue",
            "garden_breeze_hanging_lavender_wall",
            "hananacraft_darkoak_planks_stool3",
            "ghoulcraft_garden_lawnmower",
            "garden_breeze_green_vine_8",
            "hananacraft_oak_planks_stool3",
            "ghoulcraft_garden_lattice_birch_flower",
            "ghoulcraft_garden_strawhat",
            "ghoulcraft_furniture_birch_fence_a02",
            "ghoulcraft_furniture_canopy_acacia_magenta",
            "garden_breeze_brown_vine_3",
            "garden_breeze_vase1_daisy",
            "ghoulcraft_garden_cyan_awning",
            "ghoulcraft_garden_green_awning",
            "hananacraft_oak_planks_stonecounter",
            "hananacraft_darkoak_planks_bdrawer4",
            "hananacraft_birch_planks_2_wwallshelf",
            "hananacraft_white_wool_3_gray",
            "ghoulcraft_furniture_chair1spruce",
            "hananacraft_string_clothesline_floatingdress",
            "ghoulcraft_furniture_barstool2jungle",
            "garden_breeze_birch_windowbox_orchid",
            "hananacraft_oak_planks_drawer5",
            "garden_breeze_wisteria_12_lilac",
            "ghoulcraft_furniture_directorchair_blue",
            "ghoulcraft_furniture_canopy_oak_cyan",
            "ghoulcraft_garden_blue_awning",
            "garden_breeze_birch_windowbox_rtulip",
            "ghoulcraft_furniture_spruce_fence_a04",
            "hananacraft_stool3",
            "hananacraft_acacia_planks_gdrawer8",
            "ghoulcraft_furniture_tallcabinet_rjungle",
            "garden_breeze_window_flower_4",
            "garden_breeze_basket_hydrangea_white",
            "hananacraft_iron_ingot_3_silvertap",
            "garden_breeze_birch_planter_lilac",
            "hananacraft_darkoak_planks_bdrawer1",
            "ghoulcraft_garden_pinkstripe_awning",
            "ghoulcraft_furniture_plantstand1",
            "ghoulcraft_furniture_plantstand_acacia",
            "ghoulcraft_furniture_plantstand_birch",
            "ghoulcraft_furniture_plantstand_dark",
            "ghoulcraft_furniture_plantstand_jungle",
            "ghoulcraft_furniture_plantstand_spruce",
            // END GENERATED IMPORTED IDS
    };

    private void registerImportedPacks() {
        for (String id : IMPORTED_IDS) {
            DeferredBlock<Block> block = registerBlock(id, () -> AttachmentGeometryIds.contains(id)
                    ? new AttachmentGeometryBlock(id, BlockBehaviour.Properties.of().noOcclusion()
                            .isSuffocating((state, level, pos) -> false)
                            .isViewBlocking((state, level, pos) -> false))
                    : VineDrawerIds.contains(id)
                    ? new VineDrawerBlock(id, SHARED_BLOCK_PROPS)
                    : (FoliageIds.contains(id) || WallMountIds.contains(id))
                    ? new AttachmentModelShapeBlock(id, SHARED_BLOCK_PROPS)
                    : (ContentFrameIds.contains(id) || ContentFrameIds.bed(id))
                        ? new ContentFrameBlock(id, SHARED_BLOCK_PROPS)
                    : id.matches(".*(lantern|lamp|lights|fireplace|torch|candle).*")
                        ? new LitModelShapeBlock(id, litProperties())
                    : SmallDecorIds.isSmall(id)
                        ? new SmallModelShapeBlock(id, SHARED_BLOCK_PROPS)
                        : new ModelShapeBlock(id, SHARED_BLOCK_PROPS));
            registerItem(id, () -> ContentFrameIds.bed(id)
                    ? new BedFrameItem(block.get(), SHARED_ITEM_PROPS)
                    : new BlockItem(block.get(), SHARED_ITEM_PROPS));
        }
        registerCategoryTab("furniture", () -> BARREL_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("plants", () -> OAK_LEAVES_2_ITEM.get().getDefaultInstance());
        registerCategoryTab("textiles", () -> WHITE_WOOL_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("frames", () -> BED_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("kitchen_food", () -> APPLE_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("lighting", () -> TORCH_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("decor", () -> PAINTING_DECOR_33_ITEM.get().getDefaultInstance());
        registerCategoryTab("workbench_tools", () -> DECOR_WORKBENCH_ITEM.get().getDefaultInstance());
        registerCategoryTab("stone_metal", () -> CRAFTING_TABLE_0_ITEM.get().getDefaultInstance());
        registerCategoryTab("misc", () -> ROTATION_KEY.get().getDefaultInstance());
    }

    private void registerCategoryTab(String category, java.util.function.Supplier<ItemStack> icon) {
        registerTab(category, () -> CreativeModeTab.builder()
                .title(Component.translatable("itemGroup.mizunocraft." + category))
                .icon(icon).build());
    }

    private static BlockBehaviour.Properties litProperties() {
        return BlockBehaviour.Properties.of().noOcclusion()
                .isSuffocating((state, level, pos) -> false)
                .isViewBlocking((state, level, pos) -> false);
    }

    private void registerImportedTab(String pack, String title) {
        registerTab(pack, () -> CreativeModeTab.builder()
                .title(Component.literal(title))
                .icon(() -> Items.STICK.getDefaultInstance())
                .build());
    }

    private void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        String tab = event.getTabKey().location().getPath();
        if (!event.getTabKey().location().getNamespace().equals(MODID)) return;
        if (!tab.equals("blocks") && !CATEGORY_TABS.contains(tab)) return;
        for (var entry : ITEMS.getEntries()) {
            String id = entry.getId().getPath();
            if (tab.equals("blocks") ? !CATEGORY_TABS.contains(categoryFor(id)) : tab.equals(categoryFor(id))) {
                event.accept(entry.get());
            }
        }
    }

    private static final java.util.Set<String> CATEGORY_TABS = java.util.Set.of(
            "furniture", "plants", "textiles", "frames", "kitchen_food", "lighting", "decor", "workbench_tools", "stone_metal", "misc");
    private static String categoryFor(String id) {
        if (id.equals("decor_workbench") || id.equals("rotation_key")) return "workbench_tools";
        if (id.matches(".*(vine|plant|flower|leaf|leaves|mushroom|sapling|fern|grass|wisteria|lilac|rose|tulip|orchid|daisy|poppy|lavender|hydrangea|cactus|bamboo).*")) return "plants";
        if (id.matches(".*(wool|carpet|rug|pillow|cushion|curtain|cloth|banner|blanket|futon|leather|shirt|dress|hat).*")) return "textiles";
        if (id.matches(".*(bed|canopy|frame|drawer|cabinet|chair|bench|stool|sofa|table|shelf|barrel|crate|chest|fence|counter|desk|piano).*")) return "furniture";
        if (id.matches(".*(torch|lantern|candle|lamp|light|fireplace).*")) return "lighting";
        if (id.matches(".*(apple|bread|cake|stew|soup|food|potato|carrot|berry|fish|meat|pie|cookie|wheat|cheese).*")) return "kitchen_food";
        if (id.matches(".*(iron|gold|copper|stone|brick|anvil|metal|skillet).*")) return "stone_metal";
        if (id.matches(".*(painting|sign|book|frame|clock|vase|pot|basket|display|decor).*")) return "decor";
        return "misc";
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String id, Supplier<T> factory) {
        return BLOCKS.register(id, () -> BLOCK_TIMER.make(factory));
    }

    private static <T extends Item> DeferredItem<T> registerItem(String id, Supplier<T> factory) {
        return ITEMS.register(id, () -> ITEM_TIMER.make(factory));
    }

    private static DeferredHolder<CreativeModeTab, CreativeModeTab> registerTab(
            String id, Supplier<CreativeModeTab> factory) {
        return CREATIVE_TABS.register(id, () -> TAB_TIMER.make(factory));
    }

    private static final class RegistryTimer {
        private final String label;
        private final int expected;
        private final AtomicInteger count = new AtomicInteger();
        private final AtomicLong start = new AtomicLong();

        private RegistryTimer(String label, int expected) {
            this.label = label;
            this.expected = expected;
        }

        private <T> T make(Supplier<T> factory) {
            if (start.compareAndSet(0, System.nanoTime())) {
                LOGGER.info("Registry initialization {}: BEGIN ({} entries)", label, expected);
            }
            T value = factory.get();
            int completed = count.incrementAndGet();
            if (completed == expected) {
                LOGGER.info("Registry initialization {}: END ({} entries, {} ms)",
                        label, completed, (System.nanoTime() - start.get()) / 1_000_000);
            }
            return value;
        }
    }

    /** Leaves keep vanilla's cutout and decay behavior while using the exact CIT textures. */
    public static class LeafBlock extends LeavesBlock {
        public LeafBlock(BlockBehaviour.Properties properties) { super(properties.noCollission().noOcclusion().isSuffocating((s,g,p)->false).isViewBlocking((s,g,p)->false)); }
        @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
            // Decorative leaves can also be placed against walls and ceilings.
            return super.getStateForPlacement(ctx);
        }
    }
    public static class FoliageBlock extends Block {
        public FoliageBlock(BlockBehaviour.Properties properties) { super(properties.noCollission().noOcclusion().sound(SoundType.GRASS)); }
        @Override public BlockState getStateForPlacement(BlockPlaceContext ctx) {
            return defaultBlockState();
        }
    }
}
