package com.personal.mizunocraft;

import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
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
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(MizunoCraft.MODID)
public final class MizunoCraft {
    public static final String MODID = "mizunocraft";
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final Item.Properties SHARED_ITEM_PROPS = new Item.Properties();
    public static final BlockBehaviour.Properties SHARED_BLOCK_PROPS = BlockBehaviour.Properties.of().noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos) -> false);
    public static final DeferredItem<RotationKeyItem> ROTATION_KEY = ITEMS.register("rotation_key", () -> new RotationKeyItem(new Item.Properties()));
    public static final DeferredBlock<Block> ACACIA_FENCE_0 = BLOCKS.register("acacia_fence_0", () -> new ModelShapeBlock("acacia_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_FENCE_1 = BLOCKS.register("acacia_fence_1", () -> new ModelShapeBlock("acacia_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_ARMORER = BLOCKS.register("acacia_sign_armorer", () -> new ModelShapeBlock("acacia_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BAKERY = BLOCKS.register("acacia_sign_bakery", () -> new ModelShapeBlock("acacia_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BAR = BLOCKS.register("acacia_sign_bar", () -> new ModelShapeBlock("acacia_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BLACKSMITH = BLOCKS.register("acacia_sign_blacksmith", () -> new ModelShapeBlock("acacia_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_BUTCHER = BLOCKS.register("acacia_sign_butcher", () -> new ModelShapeBlock("acacia_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_CLERIC = BLOCKS.register("acacia_sign_cleric", () -> new ModelShapeBlock("acacia_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_COFFEE = BLOCKS.register("acacia_sign_coffee", () -> new ModelShapeBlock("acacia_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_ENCHANT = BLOCKS.register("acacia_sign_enchant", () -> new ModelShapeBlock("acacia_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FARMER = BLOCKS.register("acacia_sign_farmer", () -> new ModelShapeBlock("acacia_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FISHERMAN = BLOCKS.register("acacia_sign_fisherman", () -> new ModelShapeBlock("acacia_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_FLETCHER = BLOCKS.register("acacia_sign_fletcher", () -> new ModelShapeBlock("acacia_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_INN = BLOCKS.register("acacia_sign_inn", () -> new ModelShapeBlock("acacia_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_LIBRARY = BLOCKS.register("acacia_sign_library", () -> new ModelShapeBlock("acacia_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_MAP = BLOCKS.register("acacia_sign_map", () -> new ModelShapeBlock("acacia_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_OPEN = BLOCKS.register("acacia_sign_open", () -> new ModelShapeBlock("acacia_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_POTION = BLOCKS.register("acacia_sign_potion", () -> new ModelShapeBlock("acacia_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_SHEPHERD = BLOCKS.register("acacia_sign_shepherd", () -> new ModelShapeBlock("acacia_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_SHOP = BLOCKS.register("acacia_sign_shop", () -> new ModelShapeBlock("acacia_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_STONEMASON = BLOCKS.register("acacia_sign_stonemason", () -> new ModelShapeBlock("acacia_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TANNERY = BLOCKS.register("acacia_sign_tannery", () -> new ModelShapeBlock("acacia_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TAVERN = BLOCKS.register("acacia_sign_tavern", () -> new ModelShapeBlock("acacia_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_TOOLSMITH = BLOCKS.register("acacia_sign_toolsmith", () -> new ModelShapeBlock("acacia_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_WEAPONSMITH = BLOCKS.register("acacia_sign_weaponsmith", () -> new ModelShapeBlock("acacia_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_WELCOME = BLOCKS.register("acacia_sign_welcome", () -> new ModelShapeBlock("acacia_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_SIGN_XP_FARM = BLOCKS.register("acacia_sign_xp_farm", () -> new ModelShapeBlock("acacia_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ACACIA_TRAPDOOR_0 = BLOCKS.register("acacia_trapdoor_0", () -> new ModelShapeBlock("acacia_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ALLIUM_0 = BLOCKS.register("allium_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> APPLE_0 = BLOCKS.register("apple_0", () -> new ModelShapeBlock("apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0 = BLOCKS.register("azure_bluet_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0_TOP = BLOCKS.register("azure_bluet_0_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> AZURE_BLUET_0_WALL = BLOCKS.register("azure_bluet_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BAKED_POTATO_0 = BLOCKS.register("baked_potato_0", () -> new ModelShapeBlock("baked_potato_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BAMBOO_0 = BLOCKS.register("bamboo_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0 = BLOCKS.register("barrel_0", () -> new ModelShapeBlock("barrel_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0A = BLOCKS.register("barrel_0a", () -> new ModelShapeBlock("barrel_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0B = BLOCKS.register("barrel_0b", () -> new ModelShapeBlock("barrel_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0C = BLOCKS.register("barrel_0c", () -> new ModelShapeBlock("barrel_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_0D = BLOCKS.register("barrel_0d", () -> new ModelShapeBlock("barrel_0d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1 = BLOCKS.register("barrel_1", () -> new ModelShapeBlock("barrel_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1A = BLOCKS.register("barrel_1a", () -> new ModelShapeBlock("barrel_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1B = BLOCKS.register("barrel_1b", () -> new ModelShapeBlock("barrel_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1C = BLOCKS.register("barrel_1c", () -> new ModelShapeBlock("barrel_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_1D = BLOCKS.register("barrel_1d", () -> new ModelShapeBlock("barrel_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BARREL_2 = BLOCKS.register("barrel_2", () -> new ModelShapeBlock("barrel_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_0 = BLOCKS.register("bed_0", () -> new ModelShapeBlock("bed_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_1 = BLOCKS.register("bed_1", () -> new ModelShapeBlock("bed_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_2 = BLOCKS.register("bed_2", () -> new ModelShapeBlock("bed_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_3 = BLOCKS.register("bed_3", () -> new ModelShapeBlock("bed_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_4 = BLOCKS.register("bed_4", () -> new ModelShapeBlock("bed_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BED_5 = BLOCKS.register("bed_5", () -> new ModelShapeBlock("bed_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noCollission().noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_0 = BLOCKS.register("beetroot_0", () -> new ModelShapeBlock("beetroot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_1 = BLOCKS.register("beetroot_1", () -> new ModelShapeBlock("beetroot_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_1_TOP = BLOCKS.register("beetroot_1_top", () -> new ModelShapeBlock("beetroot_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_2 = BLOCKS.register("beetroot_2", () -> new ModelShapeBlock("beetroot_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_SEEDS_0 = BLOCKS.register("beetroot_seeds_0", () -> new ModelShapeBlock("beetroot_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BEETROOT_SOUP_0 = BLOCKS.register("beetroot_soup_0", () -> new ModelShapeBlock("beetroot_soup_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_FENCE_0 = BLOCKS.register("birch_fence_0", () -> new ModelShapeBlock("birch_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_FENCE_1 = BLOCKS.register("birch_fence_1", () -> new ModelShapeBlock("birch_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_0 = BLOCKS.register("birch_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_1 = BLOCKS.register("birch_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_2 = BLOCKS.register("birch_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> BIRCH_LEAVES_2A = BLOCKS.register("birch_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_0 = BLOCKS.register("birch_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_1 = BLOCKS.register("birch_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_2 = BLOCKS.register("birch_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_3 = BLOCKS.register("birch_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_4 = BLOCKS.register("birch_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_5 = BLOCKS.register("birch_sapling_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_6 = BLOCKS.register("birch_sapling_6", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_7 = BLOCKS.register("birch_sapling_7", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SAPLING_8 = BLOCKS.register("birch_sapling_8", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> BIRCH_SIGN_ARMORER = BLOCKS.register("birch_sign_armorer", () -> new ModelShapeBlock("birch_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BAKERY = BLOCKS.register("birch_sign_bakery", () -> new ModelShapeBlock("birch_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BAR = BLOCKS.register("birch_sign_bar", () -> new ModelShapeBlock("birch_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BLACKSMITH = BLOCKS.register("birch_sign_blacksmith", () -> new ModelShapeBlock("birch_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_BUTCHER = BLOCKS.register("birch_sign_butcher", () -> new ModelShapeBlock("birch_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_CLERIC = BLOCKS.register("birch_sign_cleric", () -> new ModelShapeBlock("birch_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_COFFEE = BLOCKS.register("birch_sign_coffee", () -> new ModelShapeBlock("birch_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_ENCHANT = BLOCKS.register("birch_sign_enchant", () -> new ModelShapeBlock("birch_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FARMER = BLOCKS.register("birch_sign_farmer", () -> new ModelShapeBlock("birch_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FISHERMAN = BLOCKS.register("birch_sign_fisherman", () -> new ModelShapeBlock("birch_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_FLETCHER = BLOCKS.register("birch_sign_fletcher", () -> new ModelShapeBlock("birch_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_INN = BLOCKS.register("birch_sign_inn", () -> new ModelShapeBlock("birch_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_LIBRARY = BLOCKS.register("birch_sign_library", () -> new ModelShapeBlock("birch_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_MAP = BLOCKS.register("birch_sign_map", () -> new ModelShapeBlock("birch_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_OPEN = BLOCKS.register("birch_sign_open", () -> new ModelShapeBlock("birch_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_POTION = BLOCKS.register("birch_sign_potion", () -> new ModelShapeBlock("birch_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_SHEPHERD = BLOCKS.register("birch_sign_shepherd", () -> new ModelShapeBlock("birch_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_SHOP = BLOCKS.register("birch_sign_shop", () -> new ModelShapeBlock("birch_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_STONEMASON = BLOCKS.register("birch_sign_stonemason", () -> new ModelShapeBlock("birch_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TANNERY = BLOCKS.register("birch_sign_tannery", () -> new ModelShapeBlock("birch_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TAVERN = BLOCKS.register("birch_sign_tavern", () -> new ModelShapeBlock("birch_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_TOOLSMITH = BLOCKS.register("birch_sign_toolsmith", () -> new ModelShapeBlock("birch_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_WEAPONSMITH = BLOCKS.register("birch_sign_weaponsmith", () -> new ModelShapeBlock("birch_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_WELCOME = BLOCKS.register("birch_sign_welcome", () -> new ModelShapeBlock("birch_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_SIGN_XP_FARM = BLOCKS.register("birch_sign_xp_farm", () -> new ModelShapeBlock("birch_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_0 = BLOCKS.register("birch_trapdoor_0", () -> new ModelShapeBlock("birch_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_1 = BLOCKS.register("birch_trapdoor_1", () -> new ModelShapeBlock("birch_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BIRCH_TRAPDOOR_2 = BLOCKS.register("birch_trapdoor_2", () -> new ModelShapeBlock("birch_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_CARPET_0 = BLOCKS.register("black_carpet_0", () -> new ModelShapeBlock("black_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_CARPET_0A = BLOCKS.register("black_carpet_0a", () -> new ModelShapeBlock("black_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLACK_WOOL_0 = BLOCKS.register("black_wool_0", () -> new ModelShapeBlock("black_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLAZE_POWDER_0 = BLOCKS.register("blaze_powder_0", () -> new ModelShapeBlock("blaze_powder_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_CARPET_0 = BLOCKS.register("blue_carpet_0", () -> new ModelShapeBlock("blue_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_CARPET_0A = BLOCKS.register("blue_carpet_0a", () -> new ModelShapeBlock("blue_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0 = BLOCKS.register("blue_orchid_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0_TOP = BLOCKS.register("blue_orchid_0_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_0_WALL = BLOCKS.register("blue_orchid_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_ORCHID_1 = BLOCKS.register("blue_orchid_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BLUE_WOOL_0 = BLOCKS.register("blue_wool_0", () -> new ModelShapeBlock("blue_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_0 = BLOCKS.register("bone_0", () -> new ModelShapeBlock("bone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_1 = BLOCKS.register("bone_1", () -> new ModelShapeBlock("bone_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_1A = BLOCKS.register("bone_1a", () -> new ModelShapeBlock("bone_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BONE_2 = BLOCKS.register("bone_2", () -> new ModelShapeBlock("bone_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_0 = BLOCKS.register("book_0", () -> new ModelShapeBlock("book_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_0A = BLOCKS.register("book_0a", () -> new ModelShapeBlock("book_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_1 = BLOCKS.register("book_1", () -> new ModelShapeBlock("book_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_10 = BLOCKS.register("book_10", () -> new ModelShapeBlock("book_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_11 = BLOCKS.register("book_11", () -> new ModelShapeBlock("book_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_12 = BLOCKS.register("book_12", () -> new ModelShapeBlock("book_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_13 = BLOCKS.register("book_13", () -> new ModelShapeBlock("book_13", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_1A = BLOCKS.register("book_1a", () -> new ModelShapeBlock("book_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_2 = BLOCKS.register("book_2", () -> new ModelShapeBlock("book_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_2A = BLOCKS.register("book_2a", () -> new ModelShapeBlock("book_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_3 = BLOCKS.register("book_3", () -> new ModelShapeBlock("book_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_3A = BLOCKS.register("book_3a", () -> new ModelShapeBlock("book_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_4 = BLOCKS.register("book_4", () -> new ModelShapeBlock("book_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_4A = BLOCKS.register("book_4a", () -> new ModelShapeBlock("book_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_5 = BLOCKS.register("book_5", () -> new ModelShapeBlock("book_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_5A = BLOCKS.register("book_5a", () -> new ModelShapeBlock("book_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_6 = BLOCKS.register("book_6", () -> new ModelShapeBlock("book_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_6A = BLOCKS.register("book_6a", () -> new ModelShapeBlock("book_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_7 = BLOCKS.register("book_7", () -> new ModelShapeBlock("book_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_8 = BLOCKS.register("book_8", () -> new ModelShapeBlock("book_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_9 = BLOCKS.register("book_9", () -> new ModelShapeBlock("book_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_0 = BLOCKS.register("book_and_quill_0", () -> new ModelShapeBlock("book_and_quill_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_1 = BLOCKS.register("book_and_quill_1", () -> new ModelShapeBlock("book_and_quill_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_2 = BLOCKS.register("book_and_quill_2", () -> new ModelShapeBlock("book_and_quill_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_3 = BLOCKS.register("book_and_quill_3", () -> new ModelShapeBlock("book_and_quill_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOOK_AND_QUILL_4 = BLOCKS.register("book_and_quill_4", () -> new ModelShapeBlock("book_and_quill_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_0 = BLOCKS.register("bowl_0", () -> new ModelShapeBlock("bowl_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_1 = BLOCKS.register("bowl_1", () -> new ModelShapeBlock("bowl_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_2 = BLOCKS.register("bowl_2", () -> new ModelShapeBlock("bowl_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_2A = BLOCKS.register("bowl_2a", () -> new ModelShapeBlock("bowl_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_3 = BLOCKS.register("bowl_3", () -> new ModelShapeBlock("bowl_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_3A = BLOCKS.register("bowl_3a", () -> new ModelShapeBlock("bowl_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4 = BLOCKS.register("bowl_4", () -> new ModelShapeBlock("bowl_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4_WALL = BLOCKS.register("bowl_4_wall", () -> new ModelShapeBlock("bowl_4_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4A = BLOCKS.register("bowl_4a", () -> new ModelShapeBlock("bowl_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4A_WALL = BLOCKS.register("bowl_4a_wall", () -> new ModelShapeBlock("bowl_4a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4B = BLOCKS.register("bowl_4b", () -> new ModelShapeBlock("bowl_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_4B_WALL = BLOCKS.register("bowl_4b_wall", () -> new ModelShapeBlock("bowl_4b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5 = BLOCKS.register("bowl_5", () -> new ModelShapeBlock("bowl_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5A = BLOCKS.register("bowl_5a", () -> new ModelShapeBlock("bowl_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5B = BLOCKS.register("bowl_5b", () -> new ModelShapeBlock("bowl_5b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_5C = BLOCKS.register("bowl_5c", () -> new ModelShapeBlock("bowl_5c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_6 = BLOCKS.register("bowl_6", () -> new ModelShapeBlock("bowl_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BOWL_7 = BLOCKS.register("bowl_7", () -> new ModelShapeBlock("bowl_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_0 = BLOCKS.register("bread_0", () -> new ModelShapeBlock("bread_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_1 = BLOCKS.register("bread_1", () -> new ModelShapeBlock("bread_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_2 = BLOCKS.register("bread_2", () -> new ModelShapeBlock("bread_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_3 = BLOCKS.register("bread_3", () -> new ModelShapeBlock("bread_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_4 = BLOCKS.register("bread_4", () -> new ModelShapeBlock("bread_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_5 = BLOCKS.register("bread_5", () -> new ModelShapeBlock("bread_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_6 = BLOCKS.register("bread_6", () -> new ModelShapeBlock("bread_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BREAD_6A = BLOCKS.register("bread_6a", () -> new ModelShapeBlock("bread_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BRICK_0 = BLOCKS.register("brick_0", () -> new ModelShapeBlock("brick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_CARPET_0 = BLOCKS.register("brown_carpet_0", () -> new ModelShapeBlock("brown_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_CARPET_0A = BLOCKS.register("brown_carpet_0a", () -> new ModelShapeBlock("brown_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BROWN_WOOL_0 = BLOCKS.register("brown_wool_0", () -> new ModelShapeBlock("brown_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_0 = BLOCKS.register("bucket_0", () -> new ModelShapeBlock("bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_1 = BLOCKS.register("bucket_1", () -> new ModelShapeBlock("bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_2 = BLOCKS.register("bucket_2", () -> new ModelShapeBlock("bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_3 = BLOCKS.register("bucket_3", () -> new ModelShapeBlock("bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_COD_0 = BLOCKS.register("bucket_of_cod_0", () -> new ModelShapeBlock("bucket_of_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_PUFFERFISH_0 = BLOCKS.register("bucket_of_pufferfish_0", () -> new ModelShapeBlock("bucket_of_pufferfish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_SALMON_0 = BLOCKS.register("bucket_of_salmon_0", () -> new ModelShapeBlock("bucket_of_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_TROPICAL_FISH_0 = BLOCKS.register("bucket_of_tropical_fish_0", () -> new ModelShapeBlock("bucket_of_tropical_fish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> BUCKET_OF_TROPICAL_FISH_1 = BLOCKS.register("bucket_of_tropical_fish_1", () -> new ModelShapeBlock("bucket_of_tropical_fish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_0 = BLOCKS.register("cactus_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_1 = BLOCKS.register("cactus_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CACTUS_2 = BLOCKS.register("cactus_2", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0 = BLOCKS.register("cake_0", () -> new ModelShapeBlock("cake_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0A = BLOCKS.register("cake_0a", () -> new ModelShapeBlock("cake_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_0B = BLOCKS.register("cake_0b", () -> new ModelShapeBlock("cake_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_1 = BLOCKS.register("cake_1", () -> new ModelShapeBlock("cake_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAKE_2 = BLOCKS.register("cake_2", () -> new ModelShapeBlock("cake_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_0 = BLOCKS.register("carrot_0", () -> new ModelShapeBlock("carrot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_1 = BLOCKS.register("carrot_1", () -> new ModelShapeBlock("carrot_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_1_TOP = BLOCKS.register("carrot_1_top", () -> new ModelShapeBlock("carrot_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARROT_2 = BLOCKS.register("carrot_2", () -> new ModelShapeBlock("carrot_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_0 = BLOCKS.register("cartography_table_0", () -> new ModelShapeBlock("cartography_table_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_0A = BLOCKS.register("cartography_table_0a", () -> new ModelShapeBlock("cartography_table_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_1 = BLOCKS.register("cartography_table_1", () -> new ModelShapeBlock("cartography_table_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_1A = BLOCKS.register("cartography_table_1a", () -> new ModelShapeBlock("cartography_table_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CARTOGRAPHY_TABLE_2 = BLOCKS.register("cartography_table_2", () -> new ModelShapeBlock("cartography_table_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_0 = BLOCKS.register("cauldron_0", () -> new ModelShapeBlock("cauldron_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_0A = BLOCKS.register("cauldron_0a", () -> new ModelShapeBlock("cauldron_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_1 = BLOCKS.register("cauldron_1", () -> new ModelShapeBlock("cauldron_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_1A = BLOCKS.register("cauldron_1a", () -> new ModelShapeBlock("cauldron_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_2 = BLOCKS.register("cauldron_2", () -> new ModelShapeBlock("cauldron_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_3 = BLOCKS.register("cauldron_3", () -> new ModelShapeBlock("cauldron_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4 = BLOCKS.register("cauldron_4", () -> new ModelShapeBlock("cauldron_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4A = BLOCKS.register("cauldron_4a", () -> new ModelShapeBlock("cauldron_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4B = BLOCKS.register("cauldron_4b", () -> new ModelShapeBlock("cauldron_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4C = BLOCKS.register("cauldron_4c", () -> new ModelShapeBlock("cauldron_4c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_4D = BLOCKS.register("cauldron_4d", () -> new ModelShapeBlock("cauldron_4d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_5 = BLOCKS.register("cauldron_5", () -> new ModelShapeBlock("cauldron_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CAULDRON_6 = BLOCKS.register("cauldron_6", () -> new ModelShapeBlock("cauldron_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_0 = BLOCKS.register("chest_0", () -> new ModelShapeBlock("chest_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_1 = BLOCKS.register("chest_1", () -> new ModelShapeBlock("chest_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_2 = BLOCKS.register("chest_2", () -> new ModelShapeBlock("chest_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_2A = BLOCKS.register("chest_2a", () -> new ModelShapeBlock("chest_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_3 = BLOCKS.register("chest_3", () -> new ModelShapeBlock("chest_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CHEST_4 = BLOCKS.register("chest_4", () -> new ModelShapeBlock("chest_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0 = BLOCKS.register("clock_0", () -> new ModelShapeBlock("clock_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0A = BLOCKS.register("clock_0a", () -> new ModelShapeBlock("clock_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0B = BLOCKS.register("clock_0b", () -> new ModelShapeBlock("clock_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_0C = BLOCKS.register("clock_0c", () -> new ModelShapeBlock("clock_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1 = BLOCKS.register("clock_1", () -> new ModelShapeBlock("clock_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1A = BLOCKS.register("clock_1a", () -> new ModelShapeBlock("clock_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1B = BLOCKS.register("clock_1b", () -> new ModelShapeBlock("clock_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CLOCK_1C = BLOCKS.register("clock_1c", () -> new ModelShapeBlock("clock_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COCOA_BEANS_0 = BLOCKS.register("cocoa_beans_0", () -> new ModelShapeBlock("cocoa_beans_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_CHICKEN_0 = BLOCKS.register("cooked_chicken_0", () -> new ModelShapeBlock("cooked_chicken_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_COD_0 = BLOCKS.register("cooked_cod_0", () -> new ModelShapeBlock("cooked_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_MUTTON_0 = BLOCKS.register("cooked_mutton_0", () -> new ModelShapeBlock("cooked_mutton_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_PORKCHOP_0 = BLOCKS.register("cooked_porkchop_0", () -> new ModelShapeBlock("cooked_porkchop_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_RABBIT_0 = BLOCKS.register("cooked_rabbit_0", () -> new ModelShapeBlock("cooked_rabbit_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKED_SALMON_0 = BLOCKS.register("cooked_salmon_0", () -> new ModelShapeBlock("cooked_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_0 = BLOCKS.register("cookie_0", () -> new ModelShapeBlock("cookie_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_1 = BLOCKS.register("cookie_1", () -> new ModelShapeBlock("cookie_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_2 = BLOCKS.register("cookie_2", () -> new ModelShapeBlock("cookie_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> COOKIE_3 = BLOCKS.register("cookie_3", () -> new ModelShapeBlock("cookie_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CORNFLOWER_0 = BLOCKS.register("cornflower_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CORNFLOWER_0_TOP = BLOCKS.register("cornflower_0_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CORNFLOWER_0_WALL = BLOCKS.register("cornflower_0_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_0 = BLOCKS.register("crafting_table_0", () -> new ModelShapeBlock("crafting_table_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_0A = BLOCKS.register("crafting_table_0a", () -> new ModelShapeBlock("crafting_table_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_1 = BLOCKS.register("crafting_table_1", () -> new ModelShapeBlock("crafting_table_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_1A = BLOCKS.register("crafting_table_1a", () -> new ModelShapeBlock("crafting_table_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_2 = BLOCKS.register("crafting_table_2", () -> new ModelShapeBlock("crafting_table_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_2A = BLOCKS.register("crafting_table_2a", () -> new ModelShapeBlock("crafting_table_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_3 = BLOCKS.register("crafting_table_3", () -> new ModelShapeBlock("crafting_table_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_3A = BLOCKS.register("crafting_table_3a", () -> new ModelShapeBlock("crafting_table_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_4 = BLOCKS.register("crafting_table_4", () -> new ModelShapeBlock("crafting_table_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_4A = BLOCKS.register("crafting_table_4a", () -> new ModelShapeBlock("crafting_table_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_5 = BLOCKS.register("crafting_table_5", () -> new ModelShapeBlock("crafting_table_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_5A = BLOCKS.register("crafting_table_5a", () -> new ModelShapeBlock("crafting_table_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_6 = BLOCKS.register("crafting_table_6", () -> new ModelShapeBlock("crafting_table_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_6A = BLOCKS.register("crafting_table_6a", () -> new ModelShapeBlock("crafting_table_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_7 = BLOCKS.register("crafting_table_7", () -> new ModelShapeBlock("crafting_table_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CRAFTING_TABLE_7A = BLOCKS.register("crafting_table_7a", () -> new ModelShapeBlock("crafting_table_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_0 = BLOCKS.register("creeper_head_0", () -> new ModelShapeBlock("creeper_head_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_1 = BLOCKS.register("creeper_head_1", () -> new ModelShapeBlock("creeper_head_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CREEPER_HEAD_2 = BLOCKS.register("creeper_head_2", () -> new ModelShapeBlock("creeper_head_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_CARPET_0 = BLOCKS.register("cyan_carpet_0", () -> new ModelShapeBlock("cyan_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_CARPET_0A = BLOCKS.register("cyan_carpet_0a", () -> new ModelShapeBlock("cyan_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> CYAN_WOOL_0 = BLOCKS.register("cyan_wool_0", () -> new ModelShapeBlock("cyan_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0 = BLOCKS.register("dandelion_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0_TOP = BLOCKS.register("dandelion_0_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_0_WALL = BLOCKS.register("dandelion_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_1 = BLOCKS.register("dandelion_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DANDELION_2 = BLOCKS.register("dandelion_2", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_FENCE_0 = BLOCKS.register("dark_oak_fence_0", () -> new ModelShapeBlock("dark_oak_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_FENCE_1 = BLOCKS.register("dark_oak_fence_1", () -> new ModelShapeBlock("dark_oak_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_ARMORER = BLOCKS.register("dark_oak_sign_armorer", () -> new ModelShapeBlock("dark_oak_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BAKERY = BLOCKS.register("dark_oak_sign_bakery", () -> new ModelShapeBlock("dark_oak_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BAR = BLOCKS.register("dark_oak_sign_bar", () -> new ModelShapeBlock("dark_oak_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BLACKSMITH = BLOCKS.register("dark_oak_sign_blacksmith", () -> new ModelShapeBlock("dark_oak_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_BUTCHER = BLOCKS.register("dark_oak_sign_butcher", () -> new ModelShapeBlock("dark_oak_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_CLERIC = BLOCKS.register("dark_oak_sign_cleric", () -> new ModelShapeBlock("dark_oak_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_COFFEE = BLOCKS.register("dark_oak_sign_coffee", () -> new ModelShapeBlock("dark_oak_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_ENCHANT = BLOCKS.register("dark_oak_sign_enchant", () -> new ModelShapeBlock("dark_oak_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FARMER = BLOCKS.register("dark_oak_sign_farmer", () -> new ModelShapeBlock("dark_oak_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FISHERMAN = BLOCKS.register("dark_oak_sign_fisherman", () -> new ModelShapeBlock("dark_oak_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_FLETCHER = BLOCKS.register("dark_oak_sign_fletcher", () -> new ModelShapeBlock("dark_oak_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_INN = BLOCKS.register("dark_oak_sign_inn", () -> new ModelShapeBlock("dark_oak_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_LIBRARY = BLOCKS.register("dark_oak_sign_library", () -> new ModelShapeBlock("dark_oak_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_MAP = BLOCKS.register("dark_oak_sign_map", () -> new ModelShapeBlock("dark_oak_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_OPEN = BLOCKS.register("dark_oak_sign_open", () -> new ModelShapeBlock("dark_oak_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_POTION = BLOCKS.register("dark_oak_sign_potion", () -> new ModelShapeBlock("dark_oak_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_SHEPHERD = BLOCKS.register("dark_oak_sign_shepherd", () -> new ModelShapeBlock("dark_oak_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_SHOP = BLOCKS.register("dark_oak_sign_shop", () -> new ModelShapeBlock("dark_oak_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_STONEMASON = BLOCKS.register("dark_oak_sign_stonemason", () -> new ModelShapeBlock("dark_oak_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TANNERY = BLOCKS.register("dark_oak_sign_tannery", () -> new ModelShapeBlock("dark_oak_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TAVERN = BLOCKS.register("dark_oak_sign_tavern", () -> new ModelShapeBlock("dark_oak_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_TOOLSMITH = BLOCKS.register("dark_oak_sign_toolsmith", () -> new ModelShapeBlock("dark_oak_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_WEAPONSMITH = BLOCKS.register("dark_oak_sign_weaponsmith", () -> new ModelShapeBlock("dark_oak_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_WELCOME = BLOCKS.register("dark_oak_sign_welcome", () -> new ModelShapeBlock("dark_oak_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> DARK_OAK_SIGN_XP_FARM = BLOCKS.register("dark_oak_sign_xp_farm", () -> new ModelShapeBlock("dark_oak_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> EGG_1 = BLOCKS.register("egg_1", () -> new ModelShapeBlock("egg_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_0 = BLOCKS.register("enchanted_book_0", () -> new ModelShapeBlock("enchanted_book_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_1 = BLOCKS.register("enchanted_book_1", () -> new ModelShapeBlock("enchanted_book_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_BOOK_2 = BLOCKS.register("enchanted_book_2", () -> new ModelShapeBlock("enchanted_book_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ENCHANTED_GOLDEN_APPLE_0 = BLOCKS.register("enchanted_golden_apple_0", () -> new ModelShapeBlock("enchanted_golden_apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> FERN_0 = BLOCKS.register("fern_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_0_TOP = BLOCKS.register("fern_0_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_0_WALL = BLOCKS.register("fern_0_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_1 = BLOCKS.register("fern_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_2 = BLOCKS.register("fern_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_3 = BLOCKS.register("fern_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FERN_4 = BLOCKS.register("fern_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0 = BLOCKS.register("flower_pot_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0A = BLOCKS.register("flower_pot_0a", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_0B = BLOCKS.register("flower_pot_0b", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> FLOWER_POT_1 = BLOCKS.register("flower_pot_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_0 = BLOCKS.register("glass_bottle_0", () -> new ModelShapeBlock("glass_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_1 = BLOCKS.register("glass_bottle_1", () -> new ModelShapeBlock("glass_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_10 = BLOCKS.register("glass_bottle_10", () -> new ModelShapeBlock("glass_bottle_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_11 = BLOCKS.register("glass_bottle_11", () -> new ModelShapeBlock("glass_bottle_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_12 = BLOCKS.register("glass_bottle_12", () -> new ModelShapeBlock("glass_bottle_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_1A = BLOCKS.register("glass_bottle_1a", () -> new ModelShapeBlock("glass_bottle_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_2 = BLOCKS.register("glass_bottle_2", () -> new ModelShapeBlock("glass_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_2A = BLOCKS.register("glass_bottle_2a", () -> new ModelShapeBlock("glass_bottle_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_3 = BLOCKS.register("glass_bottle_3", () -> new ModelShapeBlock("glass_bottle_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_4 = BLOCKS.register("glass_bottle_4", () -> new ModelShapeBlock("glass_bottle_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_5 = BLOCKS.register("glass_bottle_5", () -> new ModelShapeBlock("glass_bottle_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_6 = BLOCKS.register("glass_bottle_6", () -> new ModelShapeBlock("glass_bottle_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_7 = BLOCKS.register("glass_bottle_7", () -> new ModelShapeBlock("glass_bottle_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_8 = BLOCKS.register("glass_bottle_8", () -> new ModelShapeBlock("glass_bottle_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLASS_BOTTLE_9 = BLOCKS.register("glass_bottle_9", () -> new ModelShapeBlock("glass_bottle_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLISTERING_MELON_SLICE_0 = BLOCKS.register("glistering_melon_slice_0", () -> new ModelShapeBlock("glistering_melon_slice_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_0 = BLOCKS.register("glow_berries_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_1 = BLOCKS.register("glow_berries_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOW_BERRIES_1_TOP = BLOCKS.register("glow_berries_1_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOWSTONE_0 = BLOCKS.register("glowstone_0", () -> new ModelShapeBlock("glowstone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GLOWSTONE_DUST_0 = BLOCKS.register("glowstone_dust_0", () -> new ModelShapeBlock("glowstone_dust_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_BLOCK_0 = BLOCKS.register("gold_block_0", () -> new ModelShapeBlock("gold_block_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_BLOCK_1 = BLOCKS.register("gold_block_1", () -> new ModelShapeBlock("gold_block_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLD_INGOT_0 = BLOCKS.register("gold_ingot_0", () -> new ModelShapeBlock("gold_ingot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLDEN_APPLE_0 = BLOCKS.register("golden_apple_0", () -> new ModelShapeBlock("golden_apple_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GOLDEN_CARROT_0 = BLOCKS.register("golden_carrot_0", () -> new ModelShapeBlock("golden_carrot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRASS_0 = BLOCKS.register("grass_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_0_TOP = BLOCKS.register("grass_0_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_0_WALL = BLOCKS.register("grass_0_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_1 = BLOCKS.register("grass_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_2 = BLOCKS.register("grass_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_3 = BLOCKS.register("grass_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_4 = BLOCKS.register("grass_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_5 = BLOCKS.register("grass_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRASS_6 = BLOCKS.register("grass_6", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> GRAY_CARPET_0 = BLOCKS.register("gray_carpet_0", () -> new ModelShapeBlock("gray_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRAY_CARPET_0A = BLOCKS.register("gray_carpet_0a", () -> new ModelShapeBlock("gray_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GRAY_WOOL_0 = BLOCKS.register("gray_wool_0", () -> new ModelShapeBlock("gray_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_CARPET_0 = BLOCKS.register("green_carpet_0", () -> new ModelShapeBlock("green_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_CARPET_0A = BLOCKS.register("green_carpet_0a", () -> new ModelShapeBlock("green_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GREEN_WOOL_0 = BLOCKS.register("green_wool_0", () -> new ModelShapeBlock("green_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> GUNPOWDER_0 = BLOCKS.register("gunpowder_0", () -> new ModelShapeBlock("gunpowder_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HEAVY_WEIGHTED_PRESSURE_PLATE_0 = BLOCKS.register("heavy_weighted_pressure_plate_0", () -> new ModelShapeBlock("heavy_weighted_pressure_plate_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_0 = BLOCKS.register("honey_bottle_0", () -> new ModelShapeBlock("honey_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_1 = BLOCKS.register("honey_bottle_1", () -> new ModelShapeBlock("honey_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> HONEY_BOTTLE_2 = BLOCKS.register("honey_bottle_2", () -> new ModelShapeBlock("honey_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_BARS_0 = BLOCKS.register("iron_bars_0", () -> new ModelShapeBlock("iron_bars_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_BARS_1 = BLOCKS.register("iron_bars_1", () -> new ModelShapeBlock("iron_bars_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> IRON_INGOT_0 = BLOCKS.register("iron_ingot_0", () -> new ModelShapeBlock("iron_ingot_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_0 = BLOCKS.register("item_frame_0", () -> new ModelShapeBlock("item_frame_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_1 = BLOCKS.register("item_frame_1", () -> new ModelShapeBlock("item_frame_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ITEM_FRAME_1A = BLOCKS.register("item_frame_1a", () -> new ModelShapeBlock("item_frame_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_FENCE_0 = BLOCKS.register("jungle_fence_0", () -> new ModelShapeBlock("jungle_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_FENCE_1 = BLOCKS.register("jungle_fence_1", () -> new ModelShapeBlock("jungle_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> JUNGLE_LEAVES_0 = BLOCKS.register("jungle_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> JUNGLE_LEAVES_1 = BLOCKS.register("jungle_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_0 = BLOCKS.register("jungle_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_1 = BLOCKS.register("jungle_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_2 = BLOCKS.register("jungle_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_3 = BLOCKS.register("jungle_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SAPLING_4 = BLOCKS.register("jungle_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_ARMORER = BLOCKS.register("jungle_sign_armorer", () -> new ModelShapeBlock("jungle_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BAKERY = BLOCKS.register("jungle_sign_bakery", () -> new ModelShapeBlock("jungle_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BAR = BLOCKS.register("jungle_sign_bar", () -> new ModelShapeBlock("jungle_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BLACKSMITH = BLOCKS.register("jungle_sign_blacksmith", () -> new ModelShapeBlock("jungle_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_BUTCHER = BLOCKS.register("jungle_sign_butcher", () -> new ModelShapeBlock("jungle_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_CLERIC = BLOCKS.register("jungle_sign_cleric", () -> new ModelShapeBlock("jungle_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_COFFEE = BLOCKS.register("jungle_sign_coffee", () -> new ModelShapeBlock("jungle_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_ENCHANT = BLOCKS.register("jungle_sign_enchant", () -> new ModelShapeBlock("jungle_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FARMER = BLOCKS.register("jungle_sign_farmer", () -> new ModelShapeBlock("jungle_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FISHERMAN = BLOCKS.register("jungle_sign_fisherman", () -> new ModelShapeBlock("jungle_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_FLETCHER = BLOCKS.register("jungle_sign_fletcher", () -> new ModelShapeBlock("jungle_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_INN = BLOCKS.register("jungle_sign_inn", () -> new ModelShapeBlock("jungle_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_LIBRARY = BLOCKS.register("jungle_sign_library", () -> new ModelShapeBlock("jungle_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_MAP = BLOCKS.register("jungle_sign_map", () -> new ModelShapeBlock("jungle_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_OPEN = BLOCKS.register("jungle_sign_open", () -> new ModelShapeBlock("jungle_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_POTION = BLOCKS.register("jungle_sign_potion", () -> new ModelShapeBlock("jungle_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_SHEPHERD = BLOCKS.register("jungle_sign_shepherd", () -> new ModelShapeBlock("jungle_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_SHOP = BLOCKS.register("jungle_sign_shop", () -> new ModelShapeBlock("jungle_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_STONEMASON = BLOCKS.register("jungle_sign_stonemason", () -> new ModelShapeBlock("jungle_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TANNERY = BLOCKS.register("jungle_sign_tannery", () -> new ModelShapeBlock("jungle_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TAVERN = BLOCKS.register("jungle_sign_tavern", () -> new ModelShapeBlock("jungle_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_TOOLSMITH = BLOCKS.register("jungle_sign_toolsmith", () -> new ModelShapeBlock("jungle_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_WEAPONSMITH = BLOCKS.register("jungle_sign_weaponsmith", () -> new ModelShapeBlock("jungle_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_WELCOME = BLOCKS.register("jungle_sign_welcome", () -> new ModelShapeBlock("jungle_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> JUNGLE_SIGN_XP_FARM = BLOCKS.register("jungle_sign_xp_farm", () -> new ModelShapeBlock("jungle_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_0 = BLOCKS.register("lantern_0", () -> new ModelShapeBlock("lantern_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_0_TOP = BLOCKS.register("lantern_0_top", () -> new ModelShapeBlock("lantern_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1 = BLOCKS.register("lantern_1", () -> new ModelShapeBlock("lantern_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1A = BLOCKS.register("lantern_1a", () -> new ModelShapeBlock("lantern_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_1B = BLOCKS.register("lantern_1b", () -> new ModelShapeBlock("lantern_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2 = BLOCKS.register("lantern_2", () -> new ModelShapeBlock("lantern_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2A = BLOCKS.register("lantern_2a", () -> new ModelShapeBlock("lantern_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_2B = BLOCKS.register("lantern_2b", () -> new ModelShapeBlock("lantern_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3 = BLOCKS.register("lantern_3", () -> new ModelShapeBlock("lantern_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3A = BLOCKS.register("lantern_3a", () -> new ModelShapeBlock("lantern_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LANTERN_3B = BLOCKS.register("lantern_3b", () -> new ModelShapeBlock("lantern_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LAVA_BUCKET_0 = BLOCKS.register("lava_bucket_0", () -> new ModelShapeBlock("lava_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0 = BLOCKS.register("leather_0", () -> new ModelShapeBlock("leather_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0_WALL = BLOCKS.register("leather_0_wall", () -> new ModelShapeBlock("leather_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0A = BLOCKS.register("leather_0a", () -> new ModelShapeBlock("leather_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_0A_WALL = BLOCKS.register("leather_0a_wall", () -> new ModelShapeBlock("leather_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_1 = BLOCKS.register("leather_1", () -> new ModelShapeBlock("leather_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LEATHER_2 = BLOCKS.register("leather_2", () -> new ModelShapeBlock("leather_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_CARPET_0 = BLOCKS.register("light_blue_carpet_0", () -> new ModelShapeBlock("light_blue_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_CARPET_0A = BLOCKS.register("light_blue_carpet_0a", () -> new ModelShapeBlock("light_blue_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_BLUE_WOOL_0 = BLOCKS.register("light_blue_wool_0", () -> new ModelShapeBlock("light_blue_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_CARPET_0 = BLOCKS.register("light_gray_carpet_0", () -> new ModelShapeBlock("light_gray_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_CARPET_0A = BLOCKS.register("light_gray_carpet_0a", () -> new ModelShapeBlock("light_gray_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_GRAY_WOOL_0 = BLOCKS.register("light_gray_wool_0", () -> new ModelShapeBlock("light_gray_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIGHT_WEIGHTED_PRESSURE_PLATE_0 = BLOCKS.register("light_weighted_pressure_plate_0", () -> new ModelShapeBlock("light_weighted_pressure_plate_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LILAC_0 = BLOCKS.register("lilac_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LILY_OF_THE_VALLEY_0 = BLOCKS.register("lily_of_the_valley_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_CARPET_0 = BLOCKS.register("lime_carpet_0", () -> new ModelShapeBlock("lime_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_CARPET_0A = BLOCKS.register("lime_carpet_0a", () -> new ModelShapeBlock("lime_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LIME_WOOL_0 = BLOCKS.register("lime_wool_0", () -> new ModelShapeBlock("lime_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> LINGERING_POTION_0 = BLOCKS.register("lingering_potion_0", () -> new ModelShapeBlock("lingering_potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_CARPET_0 = BLOCKS.register("magenta_carpet_0", () -> new ModelShapeBlock("magenta_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_CARPET_0A = BLOCKS.register("magenta_carpet_0a", () -> new ModelShapeBlock("magenta_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MAGENTA_WOOL_0 = BLOCKS.register("magenta_wool_0", () -> new ModelShapeBlock("magenta_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MELON_SEEDS_0 = BLOCKS.register("melon_seeds_0", () -> new ModelShapeBlock("melon_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MELON_SLICE_0 = BLOCKS.register("melon_slice_0", () -> new ModelShapeBlock("melon_slice_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_0 = BLOCKS.register("milk_bucket_0", () -> new ModelShapeBlock("milk_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_1 = BLOCKS.register("milk_bucket_1", () -> new ModelShapeBlock("milk_bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_2 = BLOCKS.register("milk_bucket_2", () -> new ModelShapeBlock("milk_bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_3 = BLOCKS.register("milk_bucket_3", () -> new ModelShapeBlock("milk_bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4 = BLOCKS.register("milk_bucket_4", () -> new ModelShapeBlock("milk_bucket_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4A = BLOCKS.register("milk_bucket_4a", () -> new ModelShapeBlock("milk_bucket_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_4B = BLOCKS.register("milk_bucket_4b", () -> new ModelShapeBlock("milk_bucket_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_5 = BLOCKS.register("milk_bucket_5", () -> new ModelShapeBlock("milk_bucket_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_6 = BLOCKS.register("milk_bucket_6", () -> new ModelShapeBlock("milk_bucket_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MILK_BUCKET_7 = BLOCKS.register("milk_bucket_7", () -> new ModelShapeBlock("milk_bucket_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> MUSHROOM_STEW_0 = BLOCKS.register("mushroom_stew_0", () -> new ModelShapeBlock("mushroom_stew_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_BRICK_0 = BLOCKS.register("nether_brick_0", () -> new ModelShapeBlock("nether_brick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_BRICK_FENCE_0 = BLOCKS.register("nether_brick_fence_0", () -> new ModelShapeBlock("nether_brick_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_WART_0 = BLOCKS.register("nether_wart_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> NETHER_WART_1 = BLOCKS.register("nether_wart_1", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_FENCE_0 = BLOCKS.register("oak_fence_0", () -> new ModelShapeBlock("oak_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_FENCE_1 = BLOCKS.register("oak_fence_1", () -> new ModelShapeBlock("oak_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_0 = BLOCKS.register("oak_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_1 = BLOCKS.register("oak_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_2 = BLOCKS.register("oak_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> OAK_LEAVES_2A = BLOCKS.register("oak_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> OAK_LOG_0 = BLOCKS.register("oak_log_0", () -> new ModelShapeBlock("oak_log_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_LOG_1 = BLOCKS.register("oak_log_1", () -> new ModelShapeBlock("oak_log_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_LOG_2 = BLOCKS.register("oak_log_2", () -> new ModelShapeBlock("oak_log_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SAPLING_0 = BLOCKS.register("oak_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_0_TOP = BLOCKS.register("oak_sapling_0_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_0_WALL = BLOCKS.register("oak_sapling_0_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1 = BLOCKS.register("oak_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1_TOP = BLOCKS.register("oak_sapling_1_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_1_WALL = BLOCKS.register("oak_sapling_1_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2 = BLOCKS.register("oak_sapling_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2_TOP = BLOCKS.register("oak_sapling_2_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_2_WALL = BLOCKS.register("oak_sapling_2_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3 = BLOCKS.register("oak_sapling_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3_TOP = BLOCKS.register("oak_sapling_3_top", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_3_WALL = BLOCKS.register("oak_sapling_3_wall", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_4 = BLOCKS.register("oak_sapling_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_5 = BLOCKS.register("oak_sapling_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_6 = BLOCKS.register("oak_sapling_6", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_7 = BLOCKS.register("oak_sapling_7", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_8 = BLOCKS.register("oak_sapling_8", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SAPLING_9 = BLOCKS.register("oak_sapling_9", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> OAK_SIGN_0 = BLOCKS.register("oak_sign_0", () -> new ModelShapeBlock("oak_sign_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_1 = BLOCKS.register("oak_sign_1", () -> new ModelShapeBlock("oak_sign_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_2 = BLOCKS.register("oak_sign_2", () -> new ModelShapeBlock("oak_sign_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_ARMORER = BLOCKS.register("oak_sign_armorer", () -> new ModelShapeBlock("oak_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BAKERY = BLOCKS.register("oak_sign_bakery", () -> new ModelShapeBlock("oak_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BAR = BLOCKS.register("oak_sign_bar", () -> new ModelShapeBlock("oak_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BLACKSMITH = BLOCKS.register("oak_sign_blacksmith", () -> new ModelShapeBlock("oak_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_BUTCHER = BLOCKS.register("oak_sign_butcher", () -> new ModelShapeBlock("oak_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_CLERIC = BLOCKS.register("oak_sign_cleric", () -> new ModelShapeBlock("oak_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_COFFEE = BLOCKS.register("oak_sign_coffee", () -> new ModelShapeBlock("oak_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_ENCHANT = BLOCKS.register("oak_sign_enchant", () -> new ModelShapeBlock("oak_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FARMER = BLOCKS.register("oak_sign_farmer", () -> new ModelShapeBlock("oak_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FISHERMAN = BLOCKS.register("oak_sign_fisherman", () -> new ModelShapeBlock("oak_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_FLETCHER = BLOCKS.register("oak_sign_fletcher", () -> new ModelShapeBlock("oak_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_INN = BLOCKS.register("oak_sign_inn", () -> new ModelShapeBlock("oak_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_LIBRARY = BLOCKS.register("oak_sign_library", () -> new ModelShapeBlock("oak_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_MAP = BLOCKS.register("oak_sign_map", () -> new ModelShapeBlock("oak_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_OPEN = BLOCKS.register("oak_sign_open", () -> new ModelShapeBlock("oak_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_POTION = BLOCKS.register("oak_sign_potion", () -> new ModelShapeBlock("oak_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_SHEPHERD = BLOCKS.register("oak_sign_shepherd", () -> new ModelShapeBlock("oak_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_SHOP = BLOCKS.register("oak_sign_shop", () -> new ModelShapeBlock("oak_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_STONEMASON = BLOCKS.register("oak_sign_stonemason", () -> new ModelShapeBlock("oak_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TANNERY = BLOCKS.register("oak_sign_tannery", () -> new ModelShapeBlock("oak_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TAVERN = BLOCKS.register("oak_sign_tavern", () -> new ModelShapeBlock("oak_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_TOOLSMITH = BLOCKS.register("oak_sign_toolsmith", () -> new ModelShapeBlock("oak_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_WEAPONSMITH = BLOCKS.register("oak_sign_weaponsmith", () -> new ModelShapeBlock("oak_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_WELCOME = BLOCKS.register("oak_sign_welcome", () -> new ModelShapeBlock("oak_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_SIGN_XP_FARM = BLOCKS.register("oak_sign_xp_farm", () -> new ModelShapeBlock("oak_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_0 = BLOCKS.register("oak_trapdoor_0", () -> new ModelShapeBlock("oak_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_1 = BLOCKS.register("oak_trapdoor_1", () -> new ModelShapeBlock("oak_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OAK_TRAPDOOR_2 = BLOCKS.register("oak_trapdoor_2", () -> new ModelShapeBlock("oak_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_CARPET_0 = BLOCKS.register("orange_carpet_0", () -> new ModelShapeBlock("orange_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_CARPET_0A = BLOCKS.register("orange_carpet_0a", () -> new ModelShapeBlock("orange_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0 = BLOCKS.register("orange_tulip_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0_WALL = BLOCKS.register("orange_tulip_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0A = BLOCKS.register("orange_tulip_0a", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_TULIP_0A_WALL = BLOCKS.register("orange_tulip_0a_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ORANGE_WOOL_0 = BLOCKS.register("orange_wool_0", () -> new ModelShapeBlock("orange_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0 = BLOCKS.register("oxeye_daisy_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0_TOP = BLOCKS.register("oxeye_daisy_0_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> OXEYE_DAISY_0_WALL = BLOCKS.register("oxeye_daisy_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0 = BLOCKS.register("painting_0", () -> new ModelShapeBlock("painting_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0A = BLOCKS.register("painting_0a", () -> new ModelShapeBlock("painting_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0B = BLOCKS.register("painting_0b", () -> new ModelShapeBlock("painting_0b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0C = BLOCKS.register("painting_0c", () -> new ModelShapeBlock("painting_0c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_0D = BLOCKS.register("painting_0d", () -> new ModelShapeBlock("painting_0d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1 = BLOCKS.register("painting_1", () -> new ModelShapeBlock("painting_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1A = BLOCKS.register("painting_1a", () -> new ModelShapeBlock("painting_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1B = BLOCKS.register("painting_1b", () -> new ModelShapeBlock("painting_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1C = BLOCKS.register("painting_1c", () -> new ModelShapeBlock("painting_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_1D = BLOCKS.register("painting_1d", () -> new ModelShapeBlock("painting_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2 = BLOCKS.register("painting_2", () -> new ModelShapeBlock("painting_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2A = BLOCKS.register("painting_2a", () -> new ModelShapeBlock("painting_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2B = BLOCKS.register("painting_2b", () -> new ModelShapeBlock("painting_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2C = BLOCKS.register("painting_2c", () -> new ModelShapeBlock("painting_2c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2D = BLOCKS.register("painting_2d", () -> new ModelShapeBlock("painting_2d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2E = BLOCKS.register("painting_2e", () -> new ModelShapeBlock("painting_2e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_2F = BLOCKS.register("painting_2f", () -> new ModelShapeBlock("painting_2f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3 = BLOCKS.register("painting_3", () -> new ModelShapeBlock("painting_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3A = BLOCKS.register("painting_3a", () -> new ModelShapeBlock("painting_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3B = BLOCKS.register("painting_3b", () -> new ModelShapeBlock("painting_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_3C = BLOCKS.register("painting_3c", () -> new ModelShapeBlock("painting_3c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4 = BLOCKS.register("painting_4", () -> new ModelShapeBlock("painting_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4A = BLOCKS.register("painting_4a", () -> new ModelShapeBlock("painting_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4B = BLOCKS.register("painting_4b", () -> new ModelShapeBlock("painting_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4C = BLOCKS.register("painting_4c", () -> new ModelShapeBlock("painting_4c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4D = BLOCKS.register("painting_4d", () -> new ModelShapeBlock("painting_4d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4E = BLOCKS.register("painting_4e", () -> new ModelShapeBlock("painting_4e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4F = BLOCKS.register("painting_4f", () -> new ModelShapeBlock("painting_4f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4G = BLOCKS.register("painting_4g", () -> new ModelShapeBlock("painting_4g", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4H = BLOCKS.register("painting_4h", () -> new ModelShapeBlock("painting_4h", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4I = BLOCKS.register("painting_4i", () -> new ModelShapeBlock("painting_4i", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4J = BLOCKS.register("painting_4j", () -> new ModelShapeBlock("painting_4j", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_4K = BLOCKS.register("painting_4k", () -> new ModelShapeBlock("painting_4k", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5 = BLOCKS.register("painting_5", () -> new ModelShapeBlock("painting_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5A = BLOCKS.register("painting_5a", () -> new ModelShapeBlock("painting_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5B = BLOCKS.register("painting_5b", () -> new ModelShapeBlock("painting_5b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_5C = BLOCKS.register("painting_5c", () -> new ModelShapeBlock("painting_5c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6 = BLOCKS.register("painting_6", () -> new ModelShapeBlock("painting_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6A = BLOCKS.register("painting_6a", () -> new ModelShapeBlock("painting_6a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6B = BLOCKS.register("painting_6b", () -> new ModelShapeBlock("painting_6b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6C = BLOCKS.register("painting_6c", () -> new ModelShapeBlock("painting_6c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6D = BLOCKS.register("painting_6d", () -> new ModelShapeBlock("painting_6d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6E = BLOCKS.register("painting_6e", () -> new ModelShapeBlock("painting_6e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_6F = BLOCKS.register("painting_6f", () -> new ModelShapeBlock("painting_6f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_7 = BLOCKS.register("painting_7", () -> new ModelShapeBlock("painting_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_7A = BLOCKS.register("painting_7a", () -> new ModelShapeBlock("painting_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_8 = BLOCKS.register("painting_8", () -> new ModelShapeBlock("painting_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_0 = BLOCKS.register("painting_decor_0", () -> new ModelShapeBlock("painting_decor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_1 = BLOCKS.register("painting_decor_1", () -> new ModelShapeBlock("painting_decor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10 = BLOCKS.register("painting_decor_10", () -> new ModelShapeBlock("painting_decor_10", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10A = BLOCKS.register("painting_decor_10a", () -> new ModelShapeBlock("painting_decor_10a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_10B = BLOCKS.register("painting_decor_10b", () -> new ModelShapeBlock("painting_decor_10b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_11 = BLOCKS.register("painting_decor_11", () -> new ModelShapeBlock("painting_decor_11", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_11A = BLOCKS.register("painting_decor_11a", () -> new ModelShapeBlock("painting_decor_11a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_12 = BLOCKS.register("painting_decor_12", () -> new ModelShapeBlock("painting_decor_12", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_13 = BLOCKS.register("painting_decor_13", () -> new ModelShapeBlock("painting_decor_13", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14 = BLOCKS.register("painting_decor_14", () -> new ModelShapeBlock("painting_decor_14", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14_TOP = BLOCKS.register("painting_decor_14_top", () -> new ModelShapeBlock("painting_decor_14_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14A = BLOCKS.register("painting_decor_14a", () -> new ModelShapeBlock("painting_decor_14a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14A_TOP = BLOCKS.register("painting_decor_14a_top", () -> new ModelShapeBlock("painting_decor_14a_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14B = BLOCKS.register("painting_decor_14b", () -> new ModelShapeBlock("painting_decor_14b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14B_TOP = BLOCKS.register("painting_decor_14b_top", () -> new ModelShapeBlock("painting_decor_14b_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14C = BLOCKS.register("painting_decor_14c", () -> new ModelShapeBlock("painting_decor_14c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14C_TOP = BLOCKS.register("painting_decor_14c_top", () -> new ModelShapeBlock("painting_decor_14c_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14D = BLOCKS.register("painting_decor_14d", () -> new ModelShapeBlock("painting_decor_14d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14D_TOP = BLOCKS.register("painting_decor_14d_top", () -> new ModelShapeBlock("painting_decor_14d_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14E = BLOCKS.register("painting_decor_14e", () -> new ModelShapeBlock("painting_decor_14e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14E_TOP = BLOCKS.register("painting_decor_14e_top", () -> new ModelShapeBlock("painting_decor_14e_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14F = BLOCKS.register("painting_decor_14f", () -> new ModelShapeBlock("painting_decor_14f", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_14F_TOP = BLOCKS.register("painting_decor_14f_top", () -> new ModelShapeBlock("painting_decor_14f_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15 = BLOCKS.register("painting_decor_15", () -> new ModelShapeBlock("painting_decor_15", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15A = BLOCKS.register("painting_decor_15a", () -> new ModelShapeBlock("painting_decor_15a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15B = BLOCKS.register("painting_decor_15b", () -> new ModelShapeBlock("painting_decor_15b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_15C = BLOCKS.register("painting_decor_15c", () -> new ModelShapeBlock("painting_decor_15c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_16 = BLOCKS.register("painting_decor_16", () -> new ModelShapeBlock("painting_decor_16", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_16A = BLOCKS.register("painting_decor_16a", () -> new ModelShapeBlock("painting_decor_16a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_1A = BLOCKS.register("painting_decor_1a", () -> new ModelShapeBlock("painting_decor_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_2 = BLOCKS.register("painting_decor_2", () -> new ModelShapeBlock("painting_decor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_20 = BLOCKS.register("painting_decor_20", () -> new ModelShapeBlock("painting_decor_20", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_20A = BLOCKS.register("painting_decor_20a", () -> new ModelShapeBlock("painting_decor_20a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_3 = BLOCKS.register("painting_decor_3", () -> new ModelShapeBlock("painting_decor_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30 = BLOCKS.register("painting_decor_30", () -> new ModelShapeBlock("painting_decor_30", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30A = BLOCKS.register("painting_decor_30a", () -> new ModelShapeBlock("painting_decor_30a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_30B = BLOCKS.register("painting_decor_30b", () -> new ModelShapeBlock("painting_decor_30b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31 = BLOCKS.register("painting_decor_31", () -> new ModelShapeBlock("painting_decor_31", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31A = BLOCKS.register("painting_decor_31a", () -> new ModelShapeBlock("painting_decor_31a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_31B = BLOCKS.register("painting_decor_31b", () -> new ModelShapeBlock("painting_decor_31b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32 = BLOCKS.register("painting_decor_32", () -> new ModelShapeBlock("painting_decor_32", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32A = BLOCKS.register("painting_decor_32a", () -> new ModelShapeBlock("painting_decor_32a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_32B = BLOCKS.register("painting_decor_32b", () -> new ModelShapeBlock("painting_decor_32b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33 = BLOCKS.register("painting_decor_33", () -> new ModelShapeBlock("painting_decor_33", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33A = BLOCKS.register("painting_decor_33a", () -> new ModelShapeBlock("painting_decor_33a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_33B = BLOCKS.register("painting_decor_33b", () -> new ModelShapeBlock("painting_decor_33b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34 = BLOCKS.register("painting_decor_34", () -> new ModelShapeBlock("painting_decor_34", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34A = BLOCKS.register("painting_decor_34a", () -> new ModelShapeBlock("painting_decor_34a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_34B = BLOCKS.register("painting_decor_34b", () -> new ModelShapeBlock("painting_decor_34b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_3A = BLOCKS.register("painting_decor_3a", () -> new ModelShapeBlock("painting_decor_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_4 = BLOCKS.register("painting_decor_4", () -> new ModelShapeBlock("painting_decor_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_40 = BLOCKS.register("painting_decor_40", () -> new ModelShapeBlock("painting_decor_40", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_41 = BLOCKS.register("painting_decor_41", () -> new ModelShapeBlock("painting_decor_41", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_42 = BLOCKS.register("painting_decor_42", () -> new ModelShapeBlock("painting_decor_42", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_5 = BLOCKS.register("painting_decor_5", () -> new ModelShapeBlock("painting_decor_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50 = BLOCKS.register("painting_decor_50", () -> new ModelShapeBlock("painting_decor_50", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50A = BLOCKS.register("painting_decor_50a", () -> new ModelShapeBlock("painting_decor_50a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50B = BLOCKS.register("painting_decor_50b", () -> new ModelShapeBlock("painting_decor_50b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50C = BLOCKS.register("painting_decor_50c", () -> new ModelShapeBlock("painting_decor_50c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50D = BLOCKS.register("painting_decor_50d", () -> new ModelShapeBlock("painting_decor_50d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_50E = BLOCKS.register("painting_decor_50e", () -> new ModelShapeBlock("painting_decor_50e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51 = BLOCKS.register("painting_decor_51", () -> new ModelShapeBlock("painting_decor_51", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51A = BLOCKS.register("painting_decor_51a", () -> new ModelShapeBlock("painting_decor_51a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51B = BLOCKS.register("painting_decor_51b", () -> new ModelShapeBlock("painting_decor_51b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51C = BLOCKS.register("painting_decor_51c", () -> new ModelShapeBlock("painting_decor_51c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51D = BLOCKS.register("painting_decor_51d", () -> new ModelShapeBlock("painting_decor_51d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_51E = BLOCKS.register("painting_decor_51e", () -> new ModelShapeBlock("painting_decor_51e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52 = BLOCKS.register("painting_decor_52", () -> new ModelShapeBlock("painting_decor_52", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52A = BLOCKS.register("painting_decor_52a", () -> new ModelShapeBlock("painting_decor_52a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52B = BLOCKS.register("painting_decor_52b", () -> new ModelShapeBlock("painting_decor_52b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52C = BLOCKS.register("painting_decor_52c", () -> new ModelShapeBlock("painting_decor_52c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52D = BLOCKS.register("painting_decor_52d", () -> new ModelShapeBlock("painting_decor_52d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_52E = BLOCKS.register("painting_decor_52e", () -> new ModelShapeBlock("painting_decor_52e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_6 = BLOCKS.register("painting_decor_6", () -> new ModelShapeBlock("painting_decor_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_7 = BLOCKS.register("painting_decor_7", () -> new ModelShapeBlock("painting_decor_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_90 = BLOCKS.register("painting_decor_90", () -> new ModelShapeBlock("painting_decor_90", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAINTING_DECOR_91 = BLOCKS.register("painting_decor_91", () -> new ModelShapeBlock("painting_decor_91", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_0 = BLOCKS.register("paper_0", () -> new ModelShapeBlock("paper_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_1 = BLOCKS.register("paper_1", () -> new ModelShapeBlock("paper_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_2 = BLOCKS.register("paper_2", () -> new ModelShapeBlock("paper_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_3 = BLOCKS.register("paper_3", () -> new ModelShapeBlock("paper_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_4 = BLOCKS.register("paper_4", () -> new ModelShapeBlock("paper_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PAPER_5 = BLOCKS.register("paper_5", () -> new ModelShapeBlock("paper_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PEONY_0 = BLOCKS.register("peony_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_CARPET_0 = BLOCKS.register("pink_carpet_0", () -> new ModelShapeBlock("pink_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_CARPET_0A = BLOCKS.register("pink_carpet_0a", () -> new ModelShapeBlock("pink_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0 = BLOCKS.register("pink_tulip_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0_WALL = BLOCKS.register("pink_tulip_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0A = BLOCKS.register("pink_tulip_0a", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_TULIP_0A_WALL = BLOCKS.register("pink_tulip_0a_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PINK_WOOL_0 = BLOCKS.register("pink_wool_0", () -> new ModelShapeBlock("pink_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0 = BLOCKS.register("poppy_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0_TOP = BLOCKS.register("poppy_0_top", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POPPY_0_WALL = BLOCKS.register("poppy_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_0 = BLOCKS.register("potato_0", () -> new ModelShapeBlock("potato_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_1 = BLOCKS.register("potato_1", () -> new ModelShapeBlock("potato_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_1_TOP = BLOCKS.register("potato_1_top", () -> new ModelShapeBlock("potato_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTATO_2 = BLOCKS.register("potato_2", () -> new ModelShapeBlock("potato_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> POTION_0 = BLOCKS.register("potion_0", () -> new ModelShapeBlock("potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUFFERFISH_0 = BLOCKS.register("pufferfish_0", () -> new ModelShapeBlock("pufferfish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUFFERFISH_1 = BLOCKS.register("pufferfish_1", () -> new ModelShapeBlock("pufferfish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_0 = BLOCKS.register("pumpkin_0", () -> new ModelShapeBlock("pumpkin_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_1 = BLOCKS.register("pumpkin_1", () -> new ModelShapeBlock("pumpkin_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_PIE_0 = BLOCKS.register("pumpkin_pie_0", () -> new ModelShapeBlock("pumpkin_pie_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PUMPKIN_SEEDS_0 = BLOCKS.register("pumpkin_seeds_0", () -> new ModelShapeBlock("pumpkin_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_CARPET_0 = BLOCKS.register("purple_carpet_0", () -> new ModelShapeBlock("purple_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_CARPET_0A = BLOCKS.register("purple_carpet_0a", () -> new ModelShapeBlock("purple_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> PURPLE_WOOL_0 = BLOCKS.register("purple_wool_0", () -> new ModelShapeBlock("purple_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0 = BLOCKS.register("rabbit_hide_0", () -> new ModelShapeBlock("rabbit_hide_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0_WALL = BLOCKS.register("rabbit_hide_0_wall", () -> new ModelShapeBlock("rabbit_hide_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0A = BLOCKS.register("rabbit_hide_0a", () -> new ModelShapeBlock("rabbit_hide_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_0A_WALL = BLOCKS.register("rabbit_hide_0a_wall", () -> new ModelShapeBlock("rabbit_hide_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1 = BLOCKS.register("rabbit_hide_1", () -> new ModelShapeBlock("rabbit_hide_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1A = BLOCKS.register("rabbit_hide_1a", () -> new ModelShapeBlock("rabbit_hide_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1B = BLOCKS.register("rabbit_hide_1b", () -> new ModelShapeBlock("rabbit_hide_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1C = BLOCKS.register("rabbit_hide_1c", () -> new ModelShapeBlock("rabbit_hide_1c", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1D = BLOCKS.register("rabbit_hide_1d", () -> new ModelShapeBlock("rabbit_hide_1d", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_HIDE_1E = BLOCKS.register("rabbit_hide_1e", () -> new ModelShapeBlock("rabbit_hide_1e", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RABBIT_STEW_0 = BLOCKS.register("rabbit_stew_0", () -> new ModelShapeBlock("rabbit_stew_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_BEEF_0 = BLOCKS.register("raw_beef_0", () -> new ModelShapeBlock("raw_beef_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_BEEF_1 = BLOCKS.register("raw_beef_1", () -> new ModelShapeBlock("raw_beef_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_CHICKEN_0 = BLOCKS.register("raw_chicken_0", () -> new ModelShapeBlock("raw_chicken_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_CHICKEN_0_TOP = BLOCKS.register("raw_chicken_0_top", () -> new ModelShapeBlock("raw_chicken_0_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_0 = BLOCKS.register("raw_cod_0", () -> new ModelShapeBlock("raw_cod_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_1 = BLOCKS.register("raw_cod_1", () -> new ModelShapeBlock("raw_cod_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_COD_1A = BLOCKS.register("raw_cod_1a", () -> new ModelShapeBlock("raw_cod_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_MUTTON_0 = BLOCKS.register("raw_mutton_0", () -> new ModelShapeBlock("raw_mutton_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_0 = BLOCKS.register("raw_porkchop_0", () -> new ModelShapeBlock("raw_porkchop_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_1 = BLOCKS.register("raw_porkchop_1", () -> new ModelShapeBlock("raw_porkchop_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_2 = BLOCKS.register("raw_porkchop_2", () -> new ModelShapeBlock("raw_porkchop_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_3 = BLOCKS.register("raw_porkchop_3", () -> new ModelShapeBlock("raw_porkchop_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_PORKCHOP_4 = BLOCKS.register("raw_porkchop_4", () -> new ModelShapeBlock("raw_porkchop_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_RABBIT_0 = BLOCKS.register("raw_rabbit_0", () -> new ModelShapeBlock("raw_rabbit_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_0 = BLOCKS.register("raw_salmon_0", () -> new ModelShapeBlock("raw_salmon_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_1 = BLOCKS.register("raw_salmon_1", () -> new ModelShapeBlock("raw_salmon_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RAW_SALMON_2 = BLOCKS.register("raw_salmon_2", () -> new ModelShapeBlock("raw_salmon_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_CARPET_0 = BLOCKS.register("red_carpet_0", () -> new ModelShapeBlock("red_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_CARPET_0A = BLOCKS.register("red_carpet_0a", () -> new ModelShapeBlock("red_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0 = BLOCKS.register("red_tulip_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0_WALL = BLOCKS.register("red_tulip_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0A = BLOCKS.register("red_tulip_0a", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_TULIP_0A_WALL = BLOCKS.register("red_tulip_0a_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> RED_WOOL_0 = BLOCKS.register("red_wool_0", () -> new ModelShapeBlock("red_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> REDSTONE_0 = BLOCKS.register("redstone_0", () -> new ModelShapeBlock("redstone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> ROSE_BUSH_0 = BLOCKS.register("rose_bush_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SKELETON_SKULL_0 = BLOCKS.register("skeleton_skull_0", () -> new ModelShapeBlock("skeleton_skull_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_0 = BLOCKS.register("snow_block_0", () -> new ModelShapeBlock("snow_block_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_1 = BLOCKS.register("snow_block_1", () -> new ModelShapeBlock("snow_block_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOW_BLOCK_1A = BLOCKS.register("snow_block_1a", () -> new ModelShapeBlock("snow_block_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SNOWBALL_0 = BLOCKS.register("snowball_0", () -> new ModelShapeBlock("snowball_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPLASH_POTION_0 = BLOCKS.register("splash_potion_0", () -> new ModelShapeBlock("splash_potion_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_FENCE_0 = BLOCKS.register("spruce_fence_0", () -> new ModelShapeBlock("spruce_fence_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_FENCE_1 = BLOCKS.register("spruce_fence_1", () -> new ModelShapeBlock("spruce_fence_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_0 = BLOCKS.register("spruce_leaves_0", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_1 = BLOCKS.register("spruce_leaves_1", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_1A = BLOCKS.register("spruce_leaves_1a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2 = BLOCKS.register("spruce_leaves_2", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2A = BLOCKS.register("spruce_leaves_2a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_2B = BLOCKS.register("spruce_leaves_2b", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_3 = BLOCKS.register("spruce_leaves_3", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<LeafBlock> SPRUCE_LEAVES_3A = BLOCKS.register("spruce_leaves_3a", () -> new LeafBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES)));
    public static final DeferredBlock<Block> SPRUCE_SAPLING_0 = BLOCKS.register("spruce_sapling_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SPRUCE_SAPLING_1 = BLOCKS.register("spruce_sapling_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_ARMORER = BLOCKS.register("spruce_sign_armorer", () -> new ModelShapeBlock("spruce_sign_armorer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BAKERY = BLOCKS.register("spruce_sign_bakery", () -> new ModelShapeBlock("spruce_sign_bakery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BAR = BLOCKS.register("spruce_sign_bar", () -> new ModelShapeBlock("spruce_sign_bar", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BLACKSMITH = BLOCKS.register("spruce_sign_blacksmith", () -> new ModelShapeBlock("spruce_sign_blacksmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_BUTCHER = BLOCKS.register("spruce_sign_butcher", () -> new ModelShapeBlock("spruce_sign_butcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_CLERIC = BLOCKS.register("spruce_sign_cleric", () -> new ModelShapeBlock("spruce_sign_cleric", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_COFFEE = BLOCKS.register("spruce_sign_coffee", () -> new ModelShapeBlock("spruce_sign_coffee", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_ENCHANT = BLOCKS.register("spruce_sign_enchant", () -> new ModelShapeBlock("spruce_sign_enchant", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FARMER = BLOCKS.register("spruce_sign_farmer", () -> new ModelShapeBlock("spruce_sign_farmer", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FISHERMAN = BLOCKS.register("spruce_sign_fisherman", () -> new ModelShapeBlock("spruce_sign_fisherman", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_FLETCHER = BLOCKS.register("spruce_sign_fletcher", () -> new ModelShapeBlock("spruce_sign_fletcher", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_INN = BLOCKS.register("spruce_sign_inn", () -> new ModelShapeBlock("spruce_sign_inn", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_LIBRARY = BLOCKS.register("spruce_sign_library", () -> new ModelShapeBlock("spruce_sign_library", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_MAP = BLOCKS.register("spruce_sign_map", () -> new ModelShapeBlock("spruce_sign_map", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_OPEN = BLOCKS.register("spruce_sign_open", () -> new ModelShapeBlock("spruce_sign_open", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_POTION = BLOCKS.register("spruce_sign_potion", () -> new ModelShapeBlock("spruce_sign_potion", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_SHEPHERD = BLOCKS.register("spruce_sign_shepherd", () -> new ModelShapeBlock("spruce_sign_shepherd", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_SHOP = BLOCKS.register("spruce_sign_shop", () -> new ModelShapeBlock("spruce_sign_shop", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_STONEMASON = BLOCKS.register("spruce_sign_stonemason", () -> new ModelShapeBlock("spruce_sign_stonemason", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TANNERY = BLOCKS.register("spruce_sign_tannery", () -> new ModelShapeBlock("spruce_sign_tannery", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TAVERN = BLOCKS.register("spruce_sign_tavern", () -> new ModelShapeBlock("spruce_sign_tavern", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_TOOLSMITH = BLOCKS.register("spruce_sign_toolsmith", () -> new ModelShapeBlock("spruce_sign_toolsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_WEAPONSMITH = BLOCKS.register("spruce_sign_weaponsmith", () -> new ModelShapeBlock("spruce_sign_weaponsmith", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_WELCOME = BLOCKS.register("spruce_sign_welcome", () -> new ModelShapeBlock("spruce_sign_welcome", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_SIGN_XP_FARM = BLOCKS.register("spruce_sign_xp_farm", () -> new ModelShapeBlock("spruce_sign_xp_farm", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_0 = BLOCKS.register("spruce_trapdoor_0", () -> new ModelShapeBlock("spruce_trapdoor_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_1 = BLOCKS.register("spruce_trapdoor_1", () -> new ModelShapeBlock("spruce_trapdoor_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SPRUCE_TRAPDOOR_2 = BLOCKS.register("spruce_trapdoor_2", () -> new ModelShapeBlock("spruce_trapdoor_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STEAK_0 = BLOCKS.register("steak_0", () -> new ModelShapeBlock("steak_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STICK_0 = BLOCKS.register("stick_0", () -> new ModelShapeBlock("stick_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> STONE_0 = BLOCKS.register("stone_0", () -> new ModelShapeBlock("stone_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_0 = BLOCKS.register("sugar_0", () -> new ModelShapeBlock("sugar_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1 = BLOCKS.register("sugar_1", () -> new ModelShapeBlock("sugar_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1A = BLOCKS.register("sugar_1a", () -> new ModelShapeBlock("sugar_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_1B = BLOCKS.register("sugar_1b", () -> new ModelShapeBlock("sugar_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_2 = BLOCKS.register("sugar_2", () -> new ModelShapeBlock("sugar_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_3 = BLOCKS.register("sugar_3", () -> new ModelShapeBlock("sugar_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_4 = BLOCKS.register("sugar_4", () -> new ModelShapeBlock("sugar_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_5 = BLOCKS.register("sugar_5", () -> new ModelShapeBlock("sugar_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_5A = BLOCKS.register("sugar_5a", () -> new ModelShapeBlock("sugar_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_6 = BLOCKS.register("sugar_6", () -> new ModelShapeBlock("sugar_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUGAR_7 = BLOCKS.register("sugar_7", () -> new ModelShapeBlock("sugar_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SUNFLOWER_0 = BLOCKS.register("sunflower_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> SWEET_BERRIES_0 = BLOCKS.register("sweet_berries_0", () -> new ModelShapeBlock("sweet_berries_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SWEET_BERRIES_1 = BLOCKS.register("sweet_berries_1", () -> new ModelShapeBlock("sweet_berries_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> SWEET_BERRIES_1_TOP = BLOCKS.register("sweet_berries_1_top", () -> new ModelShapeBlock("sweet_berries_1_top", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_0 = BLOCKS.register("terracotta_0", () -> new ModelShapeBlock("terracotta_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_1 = BLOCKS.register("terracotta_1", () -> new ModelShapeBlock("terracotta_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_1A = BLOCKS.register("terracotta_1a", () -> new ModelShapeBlock("terracotta_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2 = BLOCKS.register("terracotta_2", () -> new ModelShapeBlock("terracotta_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2A = BLOCKS.register("terracotta_2a", () -> new ModelShapeBlock("terracotta_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_2B = BLOCKS.register("terracotta_2b", () -> new ModelShapeBlock("terracotta_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_3 = BLOCKS.register("terracotta_3", () -> new ModelShapeBlock("terracotta_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4 = BLOCKS.register("terracotta_4", () -> new ModelShapeBlock("terracotta_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4A = BLOCKS.register("terracotta_4a", () -> new ModelShapeBlock("terracotta_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TERRACOTTA_4B = BLOCKS.register("terracotta_4b", () -> new ModelShapeBlock("terracotta_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0 = BLOCKS.register("torch_0", () -> new ModelShapeBlock("torch_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0_WALL = BLOCKS.register("torch_0_wall", () -> new ModelShapeBlock("torch_0_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0A = BLOCKS.register("torch_0a", () -> new ModelShapeBlock("torch_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_0A_WALL = BLOCKS.register("torch_0a_wall", () -> new ModelShapeBlock("torch_0a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_1 = BLOCKS.register("torch_1", () -> new ModelShapeBlock("torch_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_1_WALL = BLOCKS.register("torch_1_wall", () -> new ModelShapeBlock("torch_1_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_2 = BLOCKS.register("torch_2", () -> new ModelShapeBlock("torch_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_2_WALL = BLOCKS.register("torch_2_wall", () -> new ModelShapeBlock("torch_2_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3 = BLOCKS.register("torch_3", () -> new ModelShapeBlock("torch_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3_WALL = BLOCKS.register("torch_3_wall", () -> new ModelShapeBlock("torch_3_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3A = BLOCKS.register("torch_3a", () -> new ModelShapeBlock("torch_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3A_WALL = BLOCKS.register("torch_3a_wall", () -> new ModelShapeBlock("torch_3a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3B = BLOCKS.register("torch_3b", () -> new ModelShapeBlock("torch_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_3B_WALL = BLOCKS.register("torch_3b_wall", () -> new ModelShapeBlock("torch_3b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4 = BLOCKS.register("torch_4", () -> new ModelShapeBlock("torch_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4_WALL = BLOCKS.register("torch_4_wall", () -> new ModelShapeBlock("torch_4_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4A = BLOCKS.register("torch_4a", () -> new ModelShapeBlock("torch_4a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4A_WALL = BLOCKS.register("torch_4a_wall", () -> new ModelShapeBlock("torch_4a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4B = BLOCKS.register("torch_4b", () -> new ModelShapeBlock("torch_4b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_4B_WALL = BLOCKS.register("torch_4b_wall", () -> new ModelShapeBlock("torch_4b_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5 = BLOCKS.register("torch_5", () -> new ModelShapeBlock("torch_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5_WALL = BLOCKS.register("torch_5_wall", () -> new ModelShapeBlock("torch_5_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5A = BLOCKS.register("torch_5a", () -> new ModelShapeBlock("torch_5a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_5A_WALL = BLOCKS.register("torch_5a_wall", () -> new ModelShapeBlock("torch_5a_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_6 = BLOCKS.register("torch_6", () -> new ModelShapeBlock("torch_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_6_WALL = BLOCKS.register("torch_6_wall", () -> new ModelShapeBlock("torch_6_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_7 = BLOCKS.register("torch_7", () -> new ModelShapeBlock("torch_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_7_WALL = BLOCKS.register("torch_7_wall", () -> new ModelShapeBlock("torch_7_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_8 = BLOCKS.register("torch_8", () -> new ModelShapeBlock("torch_8", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_8_WALL = BLOCKS.register("torch_8_wall", () -> new ModelShapeBlock("torch_8_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_9 = BLOCKS.register("torch_9", () -> new ModelShapeBlock("torch_9", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TORCH_9_WALL = BLOCKS.register("torch_9_wall", () -> new ModelShapeBlock("torch_9_wall", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TOTEM_OF_UNDYING_0 = BLOCKS.register("totem_of_undying_0", () -> new ModelShapeBlock("totem_of_undying_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TOTEM_OF_UNDYING_1 = BLOCKS.register("totem_of_undying_1", () -> new ModelShapeBlock("totem_of_undying_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TROPICAL_FISH_0 = BLOCKS.register("tropical_fish_0", () -> new ModelShapeBlock("tropical_fish_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> TROPICAL_FISH_1 = BLOCKS.register("tropical_fish_1", () -> new ModelShapeBlock("tropical_fish_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> VINE_0 = BLOCKS.register("vine_0", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_1 = BLOCKS.register("vine_1", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_2 = BLOCKS.register("vine_2", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_3 = BLOCKS.register("vine_3", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_4 = BLOCKS.register("vine_4", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> VINE_5 = BLOCKS.register("vine_5", () -> new FoliageBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK)));
    public static final DeferredBlock<Block> WATER_BOTTLE_0 = BLOCKS.register("water_bottle_0", () -> new ModelShapeBlock("water_bottle_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1 = BLOCKS.register("water_bottle_1", () -> new ModelShapeBlock("water_bottle_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1A = BLOCKS.register("water_bottle_1a", () -> new ModelShapeBlock("water_bottle_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_1B = BLOCKS.register("water_bottle_1b", () -> new ModelShapeBlock("water_bottle_1b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_2 = BLOCKS.register("water_bottle_2", () -> new ModelShapeBlock("water_bottle_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_3 = BLOCKS.register("water_bottle_3", () -> new ModelShapeBlock("water_bottle_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_3A = BLOCKS.register("water_bottle_3a", () -> new ModelShapeBlock("water_bottle_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_4 = BLOCKS.register("water_bottle_4", () -> new ModelShapeBlock("water_bottle_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_5 = BLOCKS.register("water_bottle_5", () -> new ModelShapeBlock("water_bottle_5", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_6 = BLOCKS.register("water_bottle_6", () -> new ModelShapeBlock("water_bottle_6", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7 = BLOCKS.register("water_bottle_7", () -> new ModelShapeBlock("water_bottle_7", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7A = BLOCKS.register("water_bottle_7a", () -> new ModelShapeBlock("water_bottle_7a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BOTTLE_7B = BLOCKS.register("water_bottle_7b", () -> new ModelShapeBlock("water_bottle_7b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_0 = BLOCKS.register("water_bucket_0", () -> new ModelShapeBlock("water_bucket_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_1 = BLOCKS.register("water_bucket_1", () -> new ModelShapeBlock("water_bucket_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_1A = BLOCKS.register("water_bucket_1a", () -> new ModelShapeBlock("water_bucket_1a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_2 = BLOCKS.register("water_bucket_2", () -> new ModelShapeBlock("water_bucket_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_3 = BLOCKS.register("water_bucket_3", () -> new ModelShapeBlock("water_bucket_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WATER_BUCKET_4 = BLOCKS.register("water_bucket_4", () -> new ModelShapeBlock("water_bucket_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_0 = BLOCKS.register("wheat_0", () -> new ModelShapeBlock("wheat_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_1 = BLOCKS.register("wheat_1", () -> new ModelShapeBlock("wheat_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHEAT_SEEDS_0 = BLOCKS.register("wheat_seeds_0", () -> new ModelShapeBlock("wheat_seeds_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_0 = BLOCKS.register("white_banner_0", () -> new ModelShapeBlock("white_banner_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_1 = BLOCKS.register("white_banner_1", () -> new ModelShapeBlock("white_banner_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_2 = BLOCKS.register("white_banner_2", () -> new ModelShapeBlock("white_banner_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_3 = BLOCKS.register("white_banner_3", () -> new ModelShapeBlock("white_banner_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_BANNER_4 = BLOCKS.register("white_banner_4", () -> new ModelShapeBlock("white_banner_4", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_0 = BLOCKS.register("white_carpet_0", () -> new ModelShapeBlock("white_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_1 = BLOCKS.register("white_carpet_1", () -> new ModelShapeBlock("white_carpet_1", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2 = BLOCKS.register("white_carpet_2", () -> new ModelShapeBlock("white_carpet_2", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2A = BLOCKS.register("white_carpet_2a", () -> new ModelShapeBlock("white_carpet_2a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_2B = BLOCKS.register("white_carpet_2b", () -> new ModelShapeBlock("white_carpet_2b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3 = BLOCKS.register("white_carpet_3", () -> new ModelShapeBlock("white_carpet_3", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3A = BLOCKS.register("white_carpet_3a", () -> new ModelShapeBlock("white_carpet_3a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_CARPET_3B = BLOCKS.register("white_carpet_3b", () -> new ModelShapeBlock("white_carpet_3b", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0 = BLOCKS.register("white_tulip_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0_WALL = BLOCKS.register("white_tulip_0_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0A = BLOCKS.register("white_tulip_0a", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_TULIP_0A_WALL = BLOCKS.register("white_tulip_0a_wall", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_WOOL_0 = BLOCKS.register("white_wool_0", () -> new ModelShapeBlock("white_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WHITE_WOOL_0A = BLOCKS.register("white_wool_0a", () -> new ModelShapeBlock("white_wool_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> WITHER_ROSE_0 = BLOCKS.register("wither_rose_0", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_CARPET_0 = BLOCKS.register("yellow_carpet_0", () -> new ModelShapeBlock("yellow_carpet_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_CARPET_0A = BLOCKS.register("yellow_carpet_0a", () -> new ModelShapeBlock("yellow_carpet_0a", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredBlock<Block> YELLOW_WOOL_0 = BLOCKS.register("yellow_wool_0", () -> new ModelShapeBlock("yellow_wool_0", BlockBehaviour.Properties.ofFullCopy(Blocks.GRASS_BLOCK).noOcclusion().isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false)));
    public static final DeferredItem<BlockItem> ACACIA_FENCE_0_ITEM = ITEMS.register("acacia_fence_0", () -> new BlockItem(ACACIA_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_FENCE_1_ITEM = ITEMS.register("acacia_fence_1", () -> new BlockItem(ACACIA_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_ARMORER_ITEM = ITEMS.register("acacia_sign_armorer", () -> new BlockItem(ACACIA_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BAKERY_ITEM = ITEMS.register("acacia_sign_bakery", () -> new BlockItem(ACACIA_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BAR_ITEM = ITEMS.register("acacia_sign_bar", () -> new BlockItem(ACACIA_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BLACKSMITH_ITEM = ITEMS.register("acacia_sign_blacksmith", () -> new BlockItem(ACACIA_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_BUTCHER_ITEM = ITEMS.register("acacia_sign_butcher", () -> new BlockItem(ACACIA_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_CLERIC_ITEM = ITEMS.register("acacia_sign_cleric", () -> new BlockItem(ACACIA_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_COFFEE_ITEM = ITEMS.register("acacia_sign_coffee", () -> new BlockItem(ACACIA_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_ENCHANT_ITEM = ITEMS.register("acacia_sign_enchant", () -> new BlockItem(ACACIA_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FARMER_ITEM = ITEMS.register("acacia_sign_farmer", () -> new BlockItem(ACACIA_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FISHERMAN_ITEM = ITEMS.register("acacia_sign_fisherman", () -> new BlockItem(ACACIA_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_FLETCHER_ITEM = ITEMS.register("acacia_sign_fletcher", () -> new BlockItem(ACACIA_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_INN_ITEM = ITEMS.register("acacia_sign_inn", () -> new BlockItem(ACACIA_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_LIBRARY_ITEM = ITEMS.register("acacia_sign_library", () -> new BlockItem(ACACIA_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_MAP_ITEM = ITEMS.register("acacia_sign_map", () -> new BlockItem(ACACIA_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_OPEN_ITEM = ITEMS.register("acacia_sign_open", () -> new BlockItem(ACACIA_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_POTION_ITEM = ITEMS.register("acacia_sign_potion", () -> new BlockItem(ACACIA_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_SHEPHERD_ITEM = ITEMS.register("acacia_sign_shepherd", () -> new BlockItem(ACACIA_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_SHOP_ITEM = ITEMS.register("acacia_sign_shop", () -> new BlockItem(ACACIA_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_STONEMASON_ITEM = ITEMS.register("acacia_sign_stonemason", () -> new BlockItem(ACACIA_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TANNERY_ITEM = ITEMS.register("acacia_sign_tannery", () -> new BlockItem(ACACIA_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TAVERN_ITEM = ITEMS.register("acacia_sign_tavern", () -> new BlockItem(ACACIA_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_TOOLSMITH_ITEM = ITEMS.register("acacia_sign_toolsmith", () -> new BlockItem(ACACIA_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_WEAPONSMITH_ITEM = ITEMS.register("acacia_sign_weaponsmith", () -> new BlockItem(ACACIA_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_WELCOME_ITEM = ITEMS.register("acacia_sign_welcome", () -> new BlockItem(ACACIA_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_SIGN_XP_FARM_ITEM = ITEMS.register("acacia_sign_xp_farm", () -> new BlockItem(ACACIA_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ACACIA_TRAPDOOR_0_ITEM = ITEMS.register("acacia_trapdoor_0", () -> new BlockItem(ACACIA_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ALLIUM_0_ITEM = ITEMS.register("allium_0", () -> new BlockItem(ALLIUM_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> APPLE_0_ITEM = ITEMS.register("apple_0", () -> new BlockItem(APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_ITEM = ITEMS.register("azure_bluet_0", () -> new BlockItem(AZURE_BLUET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_TOP_ITEM = ITEMS.register("azure_bluet_0_top", () -> new BlockItem(AZURE_BLUET_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> AZURE_BLUET_0_WALL_ITEM = ITEMS.register("azure_bluet_0_wall", () -> new BlockItem(AZURE_BLUET_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BAKED_POTATO_0_ITEM = ITEMS.register("baked_potato_0", () -> new BlockItem(BAKED_POTATO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BAMBOO_0_ITEM = ITEMS.register("bamboo_0", () -> new BlockItem(BAMBOO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0_ITEM = ITEMS.register("barrel_0", () -> new BlockItem(BARREL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0A_ITEM = ITEMS.register("barrel_0a", () -> new BlockItem(BARREL_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0B_ITEM = ITEMS.register("barrel_0b", () -> new BlockItem(BARREL_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0C_ITEM = ITEMS.register("barrel_0c", () -> new BlockItem(BARREL_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_0D_ITEM = ITEMS.register("barrel_0d", () -> new BlockItem(BARREL_0D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1_ITEM = ITEMS.register("barrel_1", () -> new BlockItem(BARREL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1A_ITEM = ITEMS.register("barrel_1a", () -> new BlockItem(BARREL_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1B_ITEM = ITEMS.register("barrel_1b", () -> new BlockItem(BARREL_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1C_ITEM = ITEMS.register("barrel_1c", () -> new BlockItem(BARREL_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_1D_ITEM = ITEMS.register("barrel_1d", () -> new BlockItem(BARREL_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BARREL_2_ITEM = ITEMS.register("barrel_2", () -> new BlockItem(BARREL_2.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_0_ITEM = ITEMS.register("bed_0", () -> new BedFrameItem(BED_0.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_1_ITEM = ITEMS.register("bed_1", () -> new BedFrameItem(BED_1.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_2_ITEM = ITEMS.register("bed_2", () -> new BedFrameItem(BED_2.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_3_ITEM = ITEMS.register("bed_3", () -> new BedFrameItem(BED_3.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_4_ITEM = ITEMS.register("bed_4", () -> new BedFrameItem(BED_4.get(), new Item.Properties()));
    public static final DeferredItem<BedFrameItem> BED_5_ITEM = ITEMS.register("bed_5", () -> new BedFrameItem(BED_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_0_ITEM = ITEMS.register("beetroot_0", () -> new BlockItem(BEETROOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_1_ITEM = ITEMS.register("beetroot_1", () -> new BlockItem(BEETROOT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_1_TOP_ITEM = ITEMS.register("beetroot_1_top", () -> new BlockItem(BEETROOT_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_2_ITEM = ITEMS.register("beetroot_2", () -> new BlockItem(BEETROOT_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_SEEDS_0_ITEM = ITEMS.register("beetroot_seeds_0", () -> new BlockItem(BEETROOT_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BEETROOT_SOUP_0_ITEM = ITEMS.register("beetroot_soup_0", () -> new BlockItem(BEETROOT_SOUP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_FENCE_0_ITEM = ITEMS.register("birch_fence_0", () -> new BlockItem(BIRCH_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_FENCE_1_ITEM = ITEMS.register("birch_fence_1", () -> new BlockItem(BIRCH_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_0_ITEM = ITEMS.register("birch_leaves_0", () -> new BlockItem(BIRCH_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_1_ITEM = ITEMS.register("birch_leaves_1", () -> new BlockItem(BIRCH_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_2_ITEM = ITEMS.register("birch_leaves_2", () -> new BlockItem(BIRCH_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_LEAVES_2A_ITEM = ITEMS.register("birch_leaves_2a", () -> new BlockItem(BIRCH_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_0_ITEM = ITEMS.register("birch_sapling_0", () -> new BlockItem(BIRCH_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_1_ITEM = ITEMS.register("birch_sapling_1", () -> new BlockItem(BIRCH_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_2_ITEM = ITEMS.register("birch_sapling_2", () -> new BlockItem(BIRCH_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_3_ITEM = ITEMS.register("birch_sapling_3", () -> new BlockItem(BIRCH_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_4_ITEM = ITEMS.register("birch_sapling_4", () -> new BlockItem(BIRCH_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_5_ITEM = ITEMS.register("birch_sapling_5", () -> new BlockItem(BIRCH_SAPLING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_6_ITEM = ITEMS.register("birch_sapling_6", () -> new BlockItem(BIRCH_SAPLING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_7_ITEM = ITEMS.register("birch_sapling_7", () -> new BlockItem(BIRCH_SAPLING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SAPLING_8_ITEM = ITEMS.register("birch_sapling_8", () -> new BlockItem(BIRCH_SAPLING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_ARMORER_ITEM = ITEMS.register("birch_sign_armorer", () -> new BlockItem(BIRCH_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BAKERY_ITEM = ITEMS.register("birch_sign_bakery", () -> new BlockItem(BIRCH_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BAR_ITEM = ITEMS.register("birch_sign_bar", () -> new BlockItem(BIRCH_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BLACKSMITH_ITEM = ITEMS.register("birch_sign_blacksmith", () -> new BlockItem(BIRCH_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_BUTCHER_ITEM = ITEMS.register("birch_sign_butcher", () -> new BlockItem(BIRCH_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_CLERIC_ITEM = ITEMS.register("birch_sign_cleric", () -> new BlockItem(BIRCH_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_COFFEE_ITEM = ITEMS.register("birch_sign_coffee", () -> new BlockItem(BIRCH_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_ENCHANT_ITEM = ITEMS.register("birch_sign_enchant", () -> new BlockItem(BIRCH_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FARMER_ITEM = ITEMS.register("birch_sign_farmer", () -> new BlockItem(BIRCH_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FISHERMAN_ITEM = ITEMS.register("birch_sign_fisherman", () -> new BlockItem(BIRCH_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_FLETCHER_ITEM = ITEMS.register("birch_sign_fletcher", () -> new BlockItem(BIRCH_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_INN_ITEM = ITEMS.register("birch_sign_inn", () -> new BlockItem(BIRCH_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_LIBRARY_ITEM = ITEMS.register("birch_sign_library", () -> new BlockItem(BIRCH_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_MAP_ITEM = ITEMS.register("birch_sign_map", () -> new BlockItem(BIRCH_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_OPEN_ITEM = ITEMS.register("birch_sign_open", () -> new BlockItem(BIRCH_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_POTION_ITEM = ITEMS.register("birch_sign_potion", () -> new BlockItem(BIRCH_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_SHEPHERD_ITEM = ITEMS.register("birch_sign_shepherd", () -> new BlockItem(BIRCH_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_SHOP_ITEM = ITEMS.register("birch_sign_shop", () -> new BlockItem(BIRCH_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_STONEMASON_ITEM = ITEMS.register("birch_sign_stonemason", () -> new BlockItem(BIRCH_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TANNERY_ITEM = ITEMS.register("birch_sign_tannery", () -> new BlockItem(BIRCH_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TAVERN_ITEM = ITEMS.register("birch_sign_tavern", () -> new BlockItem(BIRCH_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_TOOLSMITH_ITEM = ITEMS.register("birch_sign_toolsmith", () -> new BlockItem(BIRCH_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_WEAPONSMITH_ITEM = ITEMS.register("birch_sign_weaponsmith", () -> new BlockItem(BIRCH_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_WELCOME_ITEM = ITEMS.register("birch_sign_welcome", () -> new BlockItem(BIRCH_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_SIGN_XP_FARM_ITEM = ITEMS.register("birch_sign_xp_farm", () -> new BlockItem(BIRCH_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_0_ITEM = ITEMS.register("birch_trapdoor_0", () -> new BlockItem(BIRCH_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_1_ITEM = ITEMS.register("birch_trapdoor_1", () -> new BlockItem(BIRCH_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BIRCH_TRAPDOOR_2_ITEM = ITEMS.register("birch_trapdoor_2", () -> new BlockItem(BIRCH_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_CARPET_0_ITEM = ITEMS.register("black_carpet_0", () -> new BlockItem(BLACK_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_CARPET_0A_ITEM = ITEMS.register("black_carpet_0a", () -> new BlockItem(BLACK_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLACK_WOOL_0_ITEM = ITEMS.register("black_wool_0", () -> new BlockItem(BLACK_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLAZE_POWDER_0_ITEM = ITEMS.register("blaze_powder_0", () -> new BlockItem(BLAZE_POWDER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_CARPET_0_ITEM = ITEMS.register("blue_carpet_0", () -> new BlockItem(BLUE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_CARPET_0A_ITEM = ITEMS.register("blue_carpet_0a", () -> new BlockItem(BLUE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_ITEM = ITEMS.register("blue_orchid_0", () -> new BlockItem(BLUE_ORCHID_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_TOP_ITEM = ITEMS.register("blue_orchid_0_top", () -> new BlockItem(BLUE_ORCHID_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_0_WALL_ITEM = ITEMS.register("blue_orchid_0_wall", () -> new BlockItem(BLUE_ORCHID_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_ORCHID_1_ITEM = ITEMS.register("blue_orchid_1", () -> new BlockItem(BLUE_ORCHID_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BLUE_WOOL_0_ITEM = ITEMS.register("blue_wool_0", () -> new BlockItem(BLUE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_0_ITEM = ITEMS.register("bone_0", () -> new BlockItem(BONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_1_ITEM = ITEMS.register("bone_1", () -> new BlockItem(BONE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_1A_ITEM = ITEMS.register("bone_1a", () -> new BlockItem(BONE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BONE_2_ITEM = ITEMS.register("bone_2", () -> new BlockItem(BONE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_0_ITEM = ITEMS.register("book_0", () -> new BlockItem(BOOK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_0A_ITEM = ITEMS.register("book_0a", () -> new BlockItem(BOOK_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_1_ITEM = ITEMS.register("book_1", () -> new BlockItem(BOOK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_10_ITEM = ITEMS.register("book_10", () -> new BlockItem(BOOK_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_11_ITEM = ITEMS.register("book_11", () -> new BlockItem(BOOK_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_12_ITEM = ITEMS.register("book_12", () -> new BlockItem(BOOK_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_13_ITEM = ITEMS.register("book_13", () -> new BlockItem(BOOK_13.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_1A_ITEM = ITEMS.register("book_1a", () -> new BlockItem(BOOK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_2_ITEM = ITEMS.register("book_2", () -> new BlockItem(BOOK_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_2A_ITEM = ITEMS.register("book_2a", () -> new BlockItem(BOOK_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_3_ITEM = ITEMS.register("book_3", () -> new BlockItem(BOOK_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_3A_ITEM = ITEMS.register("book_3a", () -> new BlockItem(BOOK_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_4_ITEM = ITEMS.register("book_4", () -> new BlockItem(BOOK_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_4A_ITEM = ITEMS.register("book_4a", () -> new BlockItem(BOOK_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_5_ITEM = ITEMS.register("book_5", () -> new BlockItem(BOOK_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_5A_ITEM = ITEMS.register("book_5a", () -> new BlockItem(BOOK_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_6_ITEM = ITEMS.register("book_6", () -> new BlockItem(BOOK_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_6A_ITEM = ITEMS.register("book_6a", () -> new BlockItem(BOOK_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_7_ITEM = ITEMS.register("book_7", () -> new BlockItem(BOOK_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_8_ITEM = ITEMS.register("book_8", () -> new BlockItem(BOOK_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_9_ITEM = ITEMS.register("book_9", () -> new BlockItem(BOOK_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_0_ITEM = ITEMS.register("book_and_quill_0", () -> new BlockItem(BOOK_AND_QUILL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_1_ITEM = ITEMS.register("book_and_quill_1", () -> new BlockItem(BOOK_AND_QUILL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_2_ITEM = ITEMS.register("book_and_quill_2", () -> new BlockItem(BOOK_AND_QUILL_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_3_ITEM = ITEMS.register("book_and_quill_3", () -> new BlockItem(BOOK_AND_QUILL_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOOK_AND_QUILL_4_ITEM = ITEMS.register("book_and_quill_4", () -> new BlockItem(BOOK_AND_QUILL_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_0_ITEM = ITEMS.register("bowl_0", () -> new BlockItem(BOWL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_1_ITEM = ITEMS.register("bowl_1", () -> new BlockItem(BOWL_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_2_ITEM = ITEMS.register("bowl_2", () -> new BlockItem(BOWL_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_2A_ITEM = ITEMS.register("bowl_2a", () -> new BlockItem(BOWL_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_3_ITEM = ITEMS.register("bowl_3", () -> new BlockItem(BOWL_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_3A_ITEM = ITEMS.register("bowl_3a", () -> new BlockItem(BOWL_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4_ITEM = ITEMS.register("bowl_4", () -> new BlockItem(BOWL_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4_WALL_ITEM = ITEMS.register("bowl_4_wall", () -> new BlockItem(BOWL_4_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4A_ITEM = ITEMS.register("bowl_4a", () -> new BlockItem(BOWL_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4A_WALL_ITEM = ITEMS.register("bowl_4a_wall", () -> new BlockItem(BOWL_4A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4B_ITEM = ITEMS.register("bowl_4b", () -> new BlockItem(BOWL_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_4B_WALL_ITEM = ITEMS.register("bowl_4b_wall", () -> new BlockItem(BOWL_4B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5_ITEM = ITEMS.register("bowl_5", () -> new BlockItem(BOWL_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5A_ITEM = ITEMS.register("bowl_5a", () -> new BlockItem(BOWL_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5B_ITEM = ITEMS.register("bowl_5b", () -> new BlockItem(BOWL_5B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_5C_ITEM = ITEMS.register("bowl_5c", () -> new BlockItem(BOWL_5C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_6_ITEM = ITEMS.register("bowl_6", () -> new BlockItem(BOWL_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BOWL_7_ITEM = ITEMS.register("bowl_7", () -> new BlockItem(BOWL_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_0_ITEM = ITEMS.register("bread_0", () -> new BlockItem(BREAD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_1_ITEM = ITEMS.register("bread_1", () -> new BlockItem(BREAD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_2_ITEM = ITEMS.register("bread_2", () -> new BlockItem(BREAD_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_3_ITEM = ITEMS.register("bread_3", () -> new BlockItem(BREAD_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_4_ITEM = ITEMS.register("bread_4", () -> new BlockItem(BREAD_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_5_ITEM = ITEMS.register("bread_5", () -> new BlockItem(BREAD_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_6_ITEM = ITEMS.register("bread_6", () -> new BlockItem(BREAD_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BREAD_6A_ITEM = ITEMS.register("bread_6a", () -> new BlockItem(BREAD_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BRICK_0_ITEM = ITEMS.register("brick_0", () -> new BlockItem(BRICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_CARPET_0_ITEM = ITEMS.register("brown_carpet_0", () -> new BlockItem(BROWN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_CARPET_0A_ITEM = ITEMS.register("brown_carpet_0a", () -> new BlockItem(BROWN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BROWN_WOOL_0_ITEM = ITEMS.register("brown_wool_0", () -> new BlockItem(BROWN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_0_ITEM = ITEMS.register("bucket_0", () -> new BlockItem(BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_1_ITEM = ITEMS.register("bucket_1", () -> new BlockItem(BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_2_ITEM = ITEMS.register("bucket_2", () -> new BlockItem(BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_3_ITEM = ITEMS.register("bucket_3", () -> new BlockItem(BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_COD_0_ITEM = ITEMS.register("bucket_of_cod_0", () -> new BlockItem(BUCKET_OF_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_PUFFERFISH_0_ITEM = ITEMS.register("bucket_of_pufferfish_0", () -> new BlockItem(BUCKET_OF_PUFFERFISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_SALMON_0_ITEM = ITEMS.register("bucket_of_salmon_0", () -> new BlockItem(BUCKET_OF_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_TROPICAL_FISH_0_ITEM = ITEMS.register("bucket_of_tropical_fish_0", () -> new BlockItem(BUCKET_OF_TROPICAL_FISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BUCKET_OF_TROPICAL_FISH_1_ITEM = ITEMS.register("bucket_of_tropical_fish_1", () -> new BlockItem(BUCKET_OF_TROPICAL_FISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_0_ITEM = ITEMS.register("cactus_0", () -> new BlockItem(CACTUS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_1_ITEM = ITEMS.register("cactus_1", () -> new BlockItem(CACTUS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CACTUS_2_ITEM = ITEMS.register("cactus_2", () -> new BlockItem(CACTUS_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0_ITEM = ITEMS.register("cake_0", () -> new BlockItem(CAKE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0A_ITEM = ITEMS.register("cake_0a", () -> new BlockItem(CAKE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_0B_ITEM = ITEMS.register("cake_0b", () -> new BlockItem(CAKE_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_1_ITEM = ITEMS.register("cake_1", () -> new BlockItem(CAKE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAKE_2_ITEM = ITEMS.register("cake_2", () -> new BlockItem(CAKE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_0_ITEM = ITEMS.register("carrot_0", () -> new BlockItem(CARROT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_1_ITEM = ITEMS.register("carrot_1", () -> new BlockItem(CARROT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_1_TOP_ITEM = ITEMS.register("carrot_1_top", () -> new BlockItem(CARROT_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARROT_2_ITEM = ITEMS.register("carrot_2", () -> new BlockItem(CARROT_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_0_ITEM = ITEMS.register("cartography_table_0", () -> new BlockItem(CARTOGRAPHY_TABLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_0A_ITEM = ITEMS.register("cartography_table_0a", () -> new BlockItem(CARTOGRAPHY_TABLE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_1_ITEM = ITEMS.register("cartography_table_1", () -> new BlockItem(CARTOGRAPHY_TABLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_1A_ITEM = ITEMS.register("cartography_table_1a", () -> new BlockItem(CARTOGRAPHY_TABLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CARTOGRAPHY_TABLE_2_ITEM = ITEMS.register("cartography_table_2", () -> new BlockItem(CARTOGRAPHY_TABLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_0_ITEM = ITEMS.register("cauldron_0", () -> new BlockItem(CAULDRON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_0A_ITEM = ITEMS.register("cauldron_0a", () -> new BlockItem(CAULDRON_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_1_ITEM = ITEMS.register("cauldron_1", () -> new BlockItem(CAULDRON_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_1A_ITEM = ITEMS.register("cauldron_1a", () -> new BlockItem(CAULDRON_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_2_ITEM = ITEMS.register("cauldron_2", () -> new BlockItem(CAULDRON_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_3_ITEM = ITEMS.register("cauldron_3", () -> new BlockItem(CAULDRON_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4_ITEM = ITEMS.register("cauldron_4", () -> new BlockItem(CAULDRON_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4A_ITEM = ITEMS.register("cauldron_4a", () -> new BlockItem(CAULDRON_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4B_ITEM = ITEMS.register("cauldron_4b", () -> new BlockItem(CAULDRON_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4C_ITEM = ITEMS.register("cauldron_4c", () -> new BlockItem(CAULDRON_4C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_4D_ITEM = ITEMS.register("cauldron_4d", () -> new BlockItem(CAULDRON_4D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_5_ITEM = ITEMS.register("cauldron_5", () -> new BlockItem(CAULDRON_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CAULDRON_6_ITEM = ITEMS.register("cauldron_6", () -> new BlockItem(CAULDRON_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_0_ITEM = ITEMS.register("chest_0", () -> new BlockItem(CHEST_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_1_ITEM = ITEMS.register("chest_1", () -> new BlockItem(CHEST_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_2_ITEM = ITEMS.register("chest_2", () -> new BlockItem(CHEST_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_2A_ITEM = ITEMS.register("chest_2a", () -> new BlockItem(CHEST_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_3_ITEM = ITEMS.register("chest_3", () -> new BlockItem(CHEST_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CHEST_4_ITEM = ITEMS.register("chest_4", () -> new BlockItem(CHEST_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0_ITEM = ITEMS.register("clock_0", () -> new BlockItem(CLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0A_ITEM = ITEMS.register("clock_0a", () -> new BlockItem(CLOCK_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0B_ITEM = ITEMS.register("clock_0b", () -> new BlockItem(CLOCK_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_0C_ITEM = ITEMS.register("clock_0c", () -> new BlockItem(CLOCK_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1_ITEM = ITEMS.register("clock_1", () -> new BlockItem(CLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1A_ITEM = ITEMS.register("clock_1a", () -> new BlockItem(CLOCK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1B_ITEM = ITEMS.register("clock_1b", () -> new BlockItem(CLOCK_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CLOCK_1C_ITEM = ITEMS.register("clock_1c", () -> new BlockItem(CLOCK_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COCOA_BEANS_0_ITEM = ITEMS.register("cocoa_beans_0", () -> new BlockItem(COCOA_BEANS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_CHICKEN_0_ITEM = ITEMS.register("cooked_chicken_0", () -> new BlockItem(COOKED_CHICKEN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_COD_0_ITEM = ITEMS.register("cooked_cod_0", () -> new BlockItem(COOKED_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_MUTTON_0_ITEM = ITEMS.register("cooked_mutton_0", () -> new BlockItem(COOKED_MUTTON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_PORKCHOP_0_ITEM = ITEMS.register("cooked_porkchop_0", () -> new BlockItem(COOKED_PORKCHOP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_RABBIT_0_ITEM = ITEMS.register("cooked_rabbit_0", () -> new BlockItem(COOKED_RABBIT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKED_SALMON_0_ITEM = ITEMS.register("cooked_salmon_0", () -> new BlockItem(COOKED_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_0_ITEM = ITEMS.register("cookie_0", () -> new BlockItem(COOKIE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_1_ITEM = ITEMS.register("cookie_1", () -> new BlockItem(COOKIE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_2_ITEM = ITEMS.register("cookie_2", () -> new BlockItem(COOKIE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> COOKIE_3_ITEM = ITEMS.register("cookie_3", () -> new BlockItem(COOKIE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_ITEM = ITEMS.register("cornflower_0", () -> new BlockItem(CORNFLOWER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_TOP_ITEM = ITEMS.register("cornflower_0_top", () -> new BlockItem(CORNFLOWER_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CORNFLOWER_0_WALL_ITEM = ITEMS.register("cornflower_0_wall", () -> new BlockItem(CORNFLOWER_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_0_ITEM = ITEMS.register("crafting_table_0", () -> new BlockItem(CRAFTING_TABLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_0A_ITEM = ITEMS.register("crafting_table_0a", () -> new BlockItem(CRAFTING_TABLE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_1_ITEM = ITEMS.register("crafting_table_1", () -> new BlockItem(CRAFTING_TABLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_1A_ITEM = ITEMS.register("crafting_table_1a", () -> new BlockItem(CRAFTING_TABLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_2_ITEM = ITEMS.register("crafting_table_2", () -> new BlockItem(CRAFTING_TABLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_2A_ITEM = ITEMS.register("crafting_table_2a", () -> new BlockItem(CRAFTING_TABLE_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_3_ITEM = ITEMS.register("crafting_table_3", () -> new BlockItem(CRAFTING_TABLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_3A_ITEM = ITEMS.register("crafting_table_3a", () -> new BlockItem(CRAFTING_TABLE_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_4_ITEM = ITEMS.register("crafting_table_4", () -> new BlockItem(CRAFTING_TABLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_4A_ITEM = ITEMS.register("crafting_table_4a", () -> new BlockItem(CRAFTING_TABLE_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_5_ITEM = ITEMS.register("crafting_table_5", () -> new BlockItem(CRAFTING_TABLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_5A_ITEM = ITEMS.register("crafting_table_5a", () -> new BlockItem(CRAFTING_TABLE_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_6_ITEM = ITEMS.register("crafting_table_6", () -> new BlockItem(CRAFTING_TABLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_6A_ITEM = ITEMS.register("crafting_table_6a", () -> new BlockItem(CRAFTING_TABLE_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_7_ITEM = ITEMS.register("crafting_table_7", () -> new BlockItem(CRAFTING_TABLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CRAFTING_TABLE_7A_ITEM = ITEMS.register("crafting_table_7a", () -> new BlockItem(CRAFTING_TABLE_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_0_ITEM = ITEMS.register("creeper_head_0", () -> new BlockItem(CREEPER_HEAD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_1_ITEM = ITEMS.register("creeper_head_1", () -> new BlockItem(CREEPER_HEAD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CREEPER_HEAD_2_ITEM = ITEMS.register("creeper_head_2", () -> new BlockItem(CREEPER_HEAD_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_CARPET_0_ITEM = ITEMS.register("cyan_carpet_0", () -> new BlockItem(CYAN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_CARPET_0A_ITEM = ITEMS.register("cyan_carpet_0a", () -> new BlockItem(CYAN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> CYAN_WOOL_0_ITEM = ITEMS.register("cyan_wool_0", () -> new BlockItem(CYAN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_ITEM = ITEMS.register("dandelion_0", () -> new BlockItem(DANDELION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_TOP_ITEM = ITEMS.register("dandelion_0_top", () -> new BlockItem(DANDELION_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_0_WALL_ITEM = ITEMS.register("dandelion_0_wall", () -> new BlockItem(DANDELION_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_1_ITEM = ITEMS.register("dandelion_1", () -> new BlockItem(DANDELION_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DANDELION_2_ITEM = ITEMS.register("dandelion_2", () -> new BlockItem(DANDELION_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_FENCE_0_ITEM = ITEMS.register("dark_oak_fence_0", () -> new BlockItem(DARK_OAK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_FENCE_1_ITEM = ITEMS.register("dark_oak_fence_1", () -> new BlockItem(DARK_OAK_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_ARMORER_ITEM = ITEMS.register("dark_oak_sign_armorer", () -> new BlockItem(DARK_OAK_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BAKERY_ITEM = ITEMS.register("dark_oak_sign_bakery", () -> new BlockItem(DARK_OAK_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BAR_ITEM = ITEMS.register("dark_oak_sign_bar", () -> new BlockItem(DARK_OAK_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BLACKSMITH_ITEM = ITEMS.register("dark_oak_sign_blacksmith", () -> new BlockItem(DARK_OAK_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_BUTCHER_ITEM = ITEMS.register("dark_oak_sign_butcher", () -> new BlockItem(DARK_OAK_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_CLERIC_ITEM = ITEMS.register("dark_oak_sign_cleric", () -> new BlockItem(DARK_OAK_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_COFFEE_ITEM = ITEMS.register("dark_oak_sign_coffee", () -> new BlockItem(DARK_OAK_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_ENCHANT_ITEM = ITEMS.register("dark_oak_sign_enchant", () -> new BlockItem(DARK_OAK_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FARMER_ITEM = ITEMS.register("dark_oak_sign_farmer", () -> new BlockItem(DARK_OAK_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FISHERMAN_ITEM = ITEMS.register("dark_oak_sign_fisherman", () -> new BlockItem(DARK_OAK_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_FLETCHER_ITEM = ITEMS.register("dark_oak_sign_fletcher", () -> new BlockItem(DARK_OAK_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_INN_ITEM = ITEMS.register("dark_oak_sign_inn", () -> new BlockItem(DARK_OAK_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_LIBRARY_ITEM = ITEMS.register("dark_oak_sign_library", () -> new BlockItem(DARK_OAK_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_MAP_ITEM = ITEMS.register("dark_oak_sign_map", () -> new BlockItem(DARK_OAK_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_OPEN_ITEM = ITEMS.register("dark_oak_sign_open", () -> new BlockItem(DARK_OAK_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_POTION_ITEM = ITEMS.register("dark_oak_sign_potion", () -> new BlockItem(DARK_OAK_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_SHEPHERD_ITEM = ITEMS.register("dark_oak_sign_shepherd", () -> new BlockItem(DARK_OAK_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_SHOP_ITEM = ITEMS.register("dark_oak_sign_shop", () -> new BlockItem(DARK_OAK_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_STONEMASON_ITEM = ITEMS.register("dark_oak_sign_stonemason", () -> new BlockItem(DARK_OAK_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TANNERY_ITEM = ITEMS.register("dark_oak_sign_tannery", () -> new BlockItem(DARK_OAK_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TAVERN_ITEM = ITEMS.register("dark_oak_sign_tavern", () -> new BlockItem(DARK_OAK_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_TOOLSMITH_ITEM = ITEMS.register("dark_oak_sign_toolsmith", () -> new BlockItem(DARK_OAK_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_WEAPONSMITH_ITEM = ITEMS.register("dark_oak_sign_weaponsmith", () -> new BlockItem(DARK_OAK_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_WELCOME_ITEM = ITEMS.register("dark_oak_sign_welcome", () -> new BlockItem(DARK_OAK_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> DARK_OAK_SIGN_XP_FARM_ITEM = ITEMS.register("dark_oak_sign_xp_farm", () -> new BlockItem(DARK_OAK_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> EGG_1_ITEM = ITEMS.register("egg_1", () -> new BlockItem(EGG_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_0_ITEM = ITEMS.register("enchanted_book_0", () -> new BlockItem(ENCHANTED_BOOK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_1_ITEM = ITEMS.register("enchanted_book_1", () -> new BlockItem(ENCHANTED_BOOK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_BOOK_2_ITEM = ITEMS.register("enchanted_book_2", () -> new BlockItem(ENCHANTED_BOOK_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ENCHANTED_GOLDEN_APPLE_0_ITEM = ITEMS.register("enchanted_golden_apple_0", () -> new BlockItem(ENCHANTED_GOLDEN_APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_ITEM = ITEMS.register("fern_0", () -> new BlockItem(FERN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_TOP_ITEM = ITEMS.register("fern_0_top", () -> new BlockItem(FERN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_0_WALL_ITEM = ITEMS.register("fern_0_wall", () -> new BlockItem(FERN_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_1_ITEM = ITEMS.register("fern_1", () -> new BlockItem(FERN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_2_ITEM = ITEMS.register("fern_2", () -> new BlockItem(FERN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_3_ITEM = ITEMS.register("fern_3", () -> new BlockItem(FERN_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FERN_4_ITEM = ITEMS.register("fern_4", () -> new BlockItem(FERN_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0_ITEM = ITEMS.register("flower_pot_0", () -> new BlockItem(FLOWER_POT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0A_ITEM = ITEMS.register("flower_pot_0a", () -> new BlockItem(FLOWER_POT_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_0B_ITEM = ITEMS.register("flower_pot_0b", () -> new BlockItem(FLOWER_POT_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> FLOWER_POT_1_ITEM = ITEMS.register("flower_pot_1", () -> new BlockItem(FLOWER_POT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_0_ITEM = ITEMS.register("glass_bottle_0", () -> new BlockItem(GLASS_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_1_ITEM = ITEMS.register("glass_bottle_1", () -> new BlockItem(GLASS_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_10_ITEM = ITEMS.register("glass_bottle_10", () -> new BlockItem(GLASS_BOTTLE_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_11_ITEM = ITEMS.register("glass_bottle_11", () -> new BlockItem(GLASS_BOTTLE_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_12_ITEM = ITEMS.register("glass_bottle_12", () -> new BlockItem(GLASS_BOTTLE_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_1A_ITEM = ITEMS.register("glass_bottle_1a", () -> new BlockItem(GLASS_BOTTLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_2_ITEM = ITEMS.register("glass_bottle_2", () -> new BlockItem(GLASS_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_2A_ITEM = ITEMS.register("glass_bottle_2a", () -> new BlockItem(GLASS_BOTTLE_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_3_ITEM = ITEMS.register("glass_bottle_3", () -> new BlockItem(GLASS_BOTTLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_4_ITEM = ITEMS.register("glass_bottle_4", () -> new BlockItem(GLASS_BOTTLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_5_ITEM = ITEMS.register("glass_bottle_5", () -> new BlockItem(GLASS_BOTTLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_6_ITEM = ITEMS.register("glass_bottle_6", () -> new BlockItem(GLASS_BOTTLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_7_ITEM = ITEMS.register("glass_bottle_7", () -> new BlockItem(GLASS_BOTTLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_8_ITEM = ITEMS.register("glass_bottle_8", () -> new BlockItem(GLASS_BOTTLE_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLASS_BOTTLE_9_ITEM = ITEMS.register("glass_bottle_9", () -> new BlockItem(GLASS_BOTTLE_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLISTERING_MELON_SLICE_0_ITEM = ITEMS.register("glistering_melon_slice_0", () -> new BlockItem(GLISTERING_MELON_SLICE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_0_ITEM = ITEMS.register("glow_berries_0", () -> new BlockItem(GLOW_BERRIES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_1_ITEM = ITEMS.register("glow_berries_1", () -> new BlockItem(GLOW_BERRIES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOW_BERRIES_1_TOP_ITEM = ITEMS.register("glow_berries_1_top", () -> new BlockItem(GLOW_BERRIES_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOWSTONE_0_ITEM = ITEMS.register("glowstone_0", () -> new BlockItem(GLOWSTONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GLOWSTONE_DUST_0_ITEM = ITEMS.register("glowstone_dust_0", () -> new BlockItem(GLOWSTONE_DUST_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_BLOCK_0_ITEM = ITEMS.register("gold_block_0", () -> new BlockItem(GOLD_BLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_BLOCK_1_ITEM = ITEMS.register("gold_block_1", () -> new BlockItem(GOLD_BLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLD_INGOT_0_ITEM = ITEMS.register("gold_ingot_0", () -> new BlockItem(GOLD_INGOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLDEN_APPLE_0_ITEM = ITEMS.register("golden_apple_0", () -> new BlockItem(GOLDEN_APPLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GOLDEN_CARROT_0_ITEM = ITEMS.register("golden_carrot_0", () -> new BlockItem(GOLDEN_CARROT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_ITEM = ITEMS.register("grass_0", () -> new BlockItem(GRASS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_TOP_ITEM = ITEMS.register("grass_0_top", () -> new BlockItem(GRASS_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_0_WALL_ITEM = ITEMS.register("grass_0_wall", () -> new BlockItem(GRASS_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_1_ITEM = ITEMS.register("grass_1", () -> new BlockItem(GRASS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_2_ITEM = ITEMS.register("grass_2", () -> new BlockItem(GRASS_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_3_ITEM = ITEMS.register("grass_3", () -> new BlockItem(GRASS_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_4_ITEM = ITEMS.register("grass_4", () -> new BlockItem(GRASS_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_5_ITEM = ITEMS.register("grass_5", () -> new BlockItem(GRASS_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRASS_6_ITEM = ITEMS.register("grass_6", () -> new BlockItem(GRASS_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_CARPET_0_ITEM = ITEMS.register("gray_carpet_0", () -> new BlockItem(GRAY_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_CARPET_0A_ITEM = ITEMS.register("gray_carpet_0a", () -> new BlockItem(GRAY_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GRAY_WOOL_0_ITEM = ITEMS.register("gray_wool_0", () -> new BlockItem(GRAY_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_CARPET_0_ITEM = ITEMS.register("green_carpet_0", () -> new BlockItem(GREEN_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_CARPET_0A_ITEM = ITEMS.register("green_carpet_0a", () -> new BlockItem(GREEN_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GREEN_WOOL_0_ITEM = ITEMS.register("green_wool_0", () -> new BlockItem(GREEN_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> GUNPOWDER_0_ITEM = ITEMS.register("gunpowder_0", () -> new BlockItem(GUNPOWDER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HEAVY_WEIGHTED_PRESSURE_PLATE_0_ITEM = ITEMS.register("heavy_weighted_pressure_plate_0", () -> new BlockItem(HEAVY_WEIGHTED_PRESSURE_PLATE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_0_ITEM = ITEMS.register("honey_bottle_0", () -> new BlockItem(HONEY_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_1_ITEM = ITEMS.register("honey_bottle_1", () -> new BlockItem(HONEY_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> HONEY_BOTTLE_2_ITEM = ITEMS.register("honey_bottle_2", () -> new BlockItem(HONEY_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_BARS_0_ITEM = ITEMS.register("iron_bars_0", () -> new BlockItem(IRON_BARS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_BARS_1_ITEM = ITEMS.register("iron_bars_1", () -> new BlockItem(IRON_BARS_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> IRON_INGOT_0_ITEM = ITEMS.register("iron_ingot_0", () -> new BlockItem(IRON_INGOT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_0_ITEM = ITEMS.register("item_frame_0", () -> new BlockItem(ITEM_FRAME_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_1_ITEM = ITEMS.register("item_frame_1", () -> new BlockItem(ITEM_FRAME_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ITEM_FRAME_1A_ITEM = ITEMS.register("item_frame_1a", () -> new BlockItem(ITEM_FRAME_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_FENCE_0_ITEM = ITEMS.register("jungle_fence_0", () -> new BlockItem(JUNGLE_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_FENCE_1_ITEM = ITEMS.register("jungle_fence_1", () -> new BlockItem(JUNGLE_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_LEAVES_0_ITEM = ITEMS.register("jungle_leaves_0", () -> new BlockItem(JUNGLE_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_LEAVES_1_ITEM = ITEMS.register("jungle_leaves_1", () -> new BlockItem(JUNGLE_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_0_ITEM = ITEMS.register("jungle_sapling_0", () -> new BlockItem(JUNGLE_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_1_ITEM = ITEMS.register("jungle_sapling_1", () -> new BlockItem(JUNGLE_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_2_ITEM = ITEMS.register("jungle_sapling_2", () -> new BlockItem(JUNGLE_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_3_ITEM = ITEMS.register("jungle_sapling_3", () -> new BlockItem(JUNGLE_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SAPLING_4_ITEM = ITEMS.register("jungle_sapling_4", () -> new BlockItem(JUNGLE_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_ARMORER_ITEM = ITEMS.register("jungle_sign_armorer", () -> new BlockItem(JUNGLE_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BAKERY_ITEM = ITEMS.register("jungle_sign_bakery", () -> new BlockItem(JUNGLE_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BAR_ITEM = ITEMS.register("jungle_sign_bar", () -> new BlockItem(JUNGLE_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BLACKSMITH_ITEM = ITEMS.register("jungle_sign_blacksmith", () -> new BlockItem(JUNGLE_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_BUTCHER_ITEM = ITEMS.register("jungle_sign_butcher", () -> new BlockItem(JUNGLE_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_CLERIC_ITEM = ITEMS.register("jungle_sign_cleric", () -> new BlockItem(JUNGLE_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_COFFEE_ITEM = ITEMS.register("jungle_sign_coffee", () -> new BlockItem(JUNGLE_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_ENCHANT_ITEM = ITEMS.register("jungle_sign_enchant", () -> new BlockItem(JUNGLE_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FARMER_ITEM = ITEMS.register("jungle_sign_farmer", () -> new BlockItem(JUNGLE_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FISHERMAN_ITEM = ITEMS.register("jungle_sign_fisherman", () -> new BlockItem(JUNGLE_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_FLETCHER_ITEM = ITEMS.register("jungle_sign_fletcher", () -> new BlockItem(JUNGLE_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_INN_ITEM = ITEMS.register("jungle_sign_inn", () -> new BlockItem(JUNGLE_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_LIBRARY_ITEM = ITEMS.register("jungle_sign_library", () -> new BlockItem(JUNGLE_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_MAP_ITEM = ITEMS.register("jungle_sign_map", () -> new BlockItem(JUNGLE_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_OPEN_ITEM = ITEMS.register("jungle_sign_open", () -> new BlockItem(JUNGLE_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_POTION_ITEM = ITEMS.register("jungle_sign_potion", () -> new BlockItem(JUNGLE_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_SHEPHERD_ITEM = ITEMS.register("jungle_sign_shepherd", () -> new BlockItem(JUNGLE_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_SHOP_ITEM = ITEMS.register("jungle_sign_shop", () -> new BlockItem(JUNGLE_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_STONEMASON_ITEM = ITEMS.register("jungle_sign_stonemason", () -> new BlockItem(JUNGLE_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TANNERY_ITEM = ITEMS.register("jungle_sign_tannery", () -> new BlockItem(JUNGLE_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TAVERN_ITEM = ITEMS.register("jungle_sign_tavern", () -> new BlockItem(JUNGLE_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_TOOLSMITH_ITEM = ITEMS.register("jungle_sign_toolsmith", () -> new BlockItem(JUNGLE_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_WEAPONSMITH_ITEM = ITEMS.register("jungle_sign_weaponsmith", () -> new BlockItem(JUNGLE_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_WELCOME_ITEM = ITEMS.register("jungle_sign_welcome", () -> new BlockItem(JUNGLE_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> JUNGLE_SIGN_XP_FARM_ITEM = ITEMS.register("jungle_sign_xp_farm", () -> new BlockItem(JUNGLE_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_0_ITEM = ITEMS.register("lantern_0", () -> new BlockItem(LANTERN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_0_TOP_ITEM = ITEMS.register("lantern_0_top", () -> new BlockItem(LANTERN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1_ITEM = ITEMS.register("lantern_1", () -> new BlockItem(LANTERN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1A_ITEM = ITEMS.register("lantern_1a", () -> new BlockItem(LANTERN_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_1B_ITEM = ITEMS.register("lantern_1b", () -> new BlockItem(LANTERN_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2_ITEM = ITEMS.register("lantern_2", () -> new BlockItem(LANTERN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2A_ITEM = ITEMS.register("lantern_2a", () -> new BlockItem(LANTERN_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_2B_ITEM = ITEMS.register("lantern_2b", () -> new BlockItem(LANTERN_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3_ITEM = ITEMS.register("lantern_3", () -> new BlockItem(LANTERN_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3A_ITEM = ITEMS.register("lantern_3a", () -> new BlockItem(LANTERN_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LANTERN_3B_ITEM = ITEMS.register("lantern_3b", () -> new BlockItem(LANTERN_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LAVA_BUCKET_0_ITEM = ITEMS.register("lava_bucket_0", () -> new BlockItem(LAVA_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0_ITEM = ITEMS.register("leather_0", () -> new BlockItem(LEATHER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0_WALL_ITEM = ITEMS.register("leather_0_wall", () -> new BlockItem(LEATHER_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0A_ITEM = ITEMS.register("leather_0a", () -> new BlockItem(LEATHER_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_0A_WALL_ITEM = ITEMS.register("leather_0a_wall", () -> new BlockItem(LEATHER_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_1_ITEM = ITEMS.register("leather_1", () -> new BlockItem(LEATHER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LEATHER_2_ITEM = ITEMS.register("leather_2", () -> new BlockItem(LEATHER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_CARPET_0_ITEM = ITEMS.register("light_blue_carpet_0", () -> new BlockItem(LIGHT_BLUE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_CARPET_0A_ITEM = ITEMS.register("light_blue_carpet_0a", () -> new BlockItem(LIGHT_BLUE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_BLUE_WOOL_0_ITEM = ITEMS.register("light_blue_wool_0", () -> new BlockItem(LIGHT_BLUE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_CARPET_0_ITEM = ITEMS.register("light_gray_carpet_0", () -> new BlockItem(LIGHT_GRAY_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_CARPET_0A_ITEM = ITEMS.register("light_gray_carpet_0a", () -> new BlockItem(LIGHT_GRAY_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_GRAY_WOOL_0_ITEM = ITEMS.register("light_gray_wool_0", () -> new BlockItem(LIGHT_GRAY_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIGHT_WEIGHTED_PRESSURE_PLATE_0_ITEM = ITEMS.register("light_weighted_pressure_plate_0", () -> new BlockItem(LIGHT_WEIGHTED_PRESSURE_PLATE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LILAC_0_ITEM = ITEMS.register("lilac_0", () -> new BlockItem(LILAC_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LILY_OF_THE_VALLEY_0_ITEM = ITEMS.register("lily_of_the_valley_0", () -> new BlockItem(LILY_OF_THE_VALLEY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_CARPET_0_ITEM = ITEMS.register("lime_carpet_0", () -> new BlockItem(LIME_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_CARPET_0A_ITEM = ITEMS.register("lime_carpet_0a", () -> new BlockItem(LIME_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LIME_WOOL_0_ITEM = ITEMS.register("lime_wool_0", () -> new BlockItem(LIME_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> LINGERING_POTION_0_ITEM = ITEMS.register("lingering_potion_0", () -> new BlockItem(LINGERING_POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_CARPET_0_ITEM = ITEMS.register("magenta_carpet_0", () -> new BlockItem(MAGENTA_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_CARPET_0A_ITEM = ITEMS.register("magenta_carpet_0a", () -> new BlockItem(MAGENTA_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MAGENTA_WOOL_0_ITEM = ITEMS.register("magenta_wool_0", () -> new BlockItem(MAGENTA_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MELON_SEEDS_0_ITEM = ITEMS.register("melon_seeds_0", () -> new BlockItem(MELON_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MELON_SLICE_0_ITEM = ITEMS.register("melon_slice_0", () -> new BlockItem(MELON_SLICE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_0_ITEM = ITEMS.register("milk_bucket_0", () -> new BlockItem(MILK_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_1_ITEM = ITEMS.register("milk_bucket_1", () -> new BlockItem(MILK_BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_2_ITEM = ITEMS.register("milk_bucket_2", () -> new BlockItem(MILK_BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_3_ITEM = ITEMS.register("milk_bucket_3", () -> new BlockItem(MILK_BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4_ITEM = ITEMS.register("milk_bucket_4", () -> new BlockItem(MILK_BUCKET_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4A_ITEM = ITEMS.register("milk_bucket_4a", () -> new BlockItem(MILK_BUCKET_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_4B_ITEM = ITEMS.register("milk_bucket_4b", () -> new BlockItem(MILK_BUCKET_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_5_ITEM = ITEMS.register("milk_bucket_5", () -> new BlockItem(MILK_BUCKET_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_6_ITEM = ITEMS.register("milk_bucket_6", () -> new BlockItem(MILK_BUCKET_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MILK_BUCKET_7_ITEM = ITEMS.register("milk_bucket_7", () -> new BlockItem(MILK_BUCKET_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> MUSHROOM_STEW_0_ITEM = ITEMS.register("mushroom_stew_0", () -> new BlockItem(MUSHROOM_STEW_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_BRICK_0_ITEM = ITEMS.register("nether_brick_0", () -> new BlockItem(NETHER_BRICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_BRICK_FENCE_0_ITEM = ITEMS.register("nether_brick_fence_0", () -> new BlockItem(NETHER_BRICK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_WART_0_ITEM = ITEMS.register("nether_wart_0", () -> new BlockItem(NETHER_WART_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> NETHER_WART_1_ITEM = ITEMS.register("nether_wart_1", () -> new BlockItem(NETHER_WART_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_FENCE_0_ITEM = ITEMS.register("oak_fence_0", () -> new BlockItem(OAK_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_FENCE_1_ITEM = ITEMS.register("oak_fence_1", () -> new BlockItem(OAK_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_0_ITEM = ITEMS.register("oak_leaves_0", () -> new BlockItem(OAK_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_1_ITEM = ITEMS.register("oak_leaves_1", () -> new BlockItem(OAK_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_2_ITEM = ITEMS.register("oak_leaves_2", () -> new BlockItem(OAK_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LEAVES_2A_ITEM = ITEMS.register("oak_leaves_2a", () -> new BlockItem(OAK_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_0_ITEM = ITEMS.register("oak_log_0", () -> new BlockItem(OAK_LOG_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_1_ITEM = ITEMS.register("oak_log_1", () -> new BlockItem(OAK_LOG_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_LOG_2_ITEM = ITEMS.register("oak_log_2", () -> new BlockItem(OAK_LOG_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_ITEM = ITEMS.register("oak_sapling_0", () -> new BlockItem(OAK_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_TOP_ITEM = ITEMS.register("oak_sapling_0_top", () -> new BlockItem(OAK_SAPLING_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_0_WALL_ITEM = ITEMS.register("oak_sapling_0_wall", () -> new BlockItem(OAK_SAPLING_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_ITEM = ITEMS.register("oak_sapling_1", () -> new BlockItem(OAK_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_TOP_ITEM = ITEMS.register("oak_sapling_1_top", () -> new BlockItem(OAK_SAPLING_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_1_WALL_ITEM = ITEMS.register("oak_sapling_1_wall", () -> new BlockItem(OAK_SAPLING_1_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_ITEM = ITEMS.register("oak_sapling_2", () -> new BlockItem(OAK_SAPLING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_TOP_ITEM = ITEMS.register("oak_sapling_2_top", () -> new BlockItem(OAK_SAPLING_2_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_2_WALL_ITEM = ITEMS.register("oak_sapling_2_wall", () -> new BlockItem(OAK_SAPLING_2_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_ITEM = ITEMS.register("oak_sapling_3", () -> new BlockItem(OAK_SAPLING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_TOP_ITEM = ITEMS.register("oak_sapling_3_top", () -> new BlockItem(OAK_SAPLING_3_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_3_WALL_ITEM = ITEMS.register("oak_sapling_3_wall", () -> new BlockItem(OAK_SAPLING_3_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_4_ITEM = ITEMS.register("oak_sapling_4", () -> new BlockItem(OAK_SAPLING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_5_ITEM = ITEMS.register("oak_sapling_5", () -> new BlockItem(OAK_SAPLING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_6_ITEM = ITEMS.register("oak_sapling_6", () -> new BlockItem(OAK_SAPLING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_7_ITEM = ITEMS.register("oak_sapling_7", () -> new BlockItem(OAK_SAPLING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_8_ITEM = ITEMS.register("oak_sapling_8", () -> new BlockItem(OAK_SAPLING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SAPLING_9_ITEM = ITEMS.register("oak_sapling_9", () -> new BlockItem(OAK_SAPLING_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_0_ITEM = ITEMS.register("oak_sign_0", () -> new BlockItem(OAK_SIGN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_1_ITEM = ITEMS.register("oak_sign_1", () -> new BlockItem(OAK_SIGN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_2_ITEM = ITEMS.register("oak_sign_2", () -> new BlockItem(OAK_SIGN_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_ARMORER_ITEM = ITEMS.register("oak_sign_armorer", () -> new BlockItem(OAK_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BAKERY_ITEM = ITEMS.register("oak_sign_bakery", () -> new BlockItem(OAK_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BAR_ITEM = ITEMS.register("oak_sign_bar", () -> new BlockItem(OAK_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BLACKSMITH_ITEM = ITEMS.register("oak_sign_blacksmith", () -> new BlockItem(OAK_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_BUTCHER_ITEM = ITEMS.register("oak_sign_butcher", () -> new BlockItem(OAK_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_CLERIC_ITEM = ITEMS.register("oak_sign_cleric", () -> new BlockItem(OAK_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_COFFEE_ITEM = ITEMS.register("oak_sign_coffee", () -> new BlockItem(OAK_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_ENCHANT_ITEM = ITEMS.register("oak_sign_enchant", () -> new BlockItem(OAK_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FARMER_ITEM = ITEMS.register("oak_sign_farmer", () -> new BlockItem(OAK_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FISHERMAN_ITEM = ITEMS.register("oak_sign_fisherman", () -> new BlockItem(OAK_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_FLETCHER_ITEM = ITEMS.register("oak_sign_fletcher", () -> new BlockItem(OAK_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_INN_ITEM = ITEMS.register("oak_sign_inn", () -> new BlockItem(OAK_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_LIBRARY_ITEM = ITEMS.register("oak_sign_library", () -> new BlockItem(OAK_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_MAP_ITEM = ITEMS.register("oak_sign_map", () -> new BlockItem(OAK_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_OPEN_ITEM = ITEMS.register("oak_sign_open", () -> new BlockItem(OAK_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_POTION_ITEM = ITEMS.register("oak_sign_potion", () -> new BlockItem(OAK_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_SHEPHERD_ITEM = ITEMS.register("oak_sign_shepherd", () -> new BlockItem(OAK_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_SHOP_ITEM = ITEMS.register("oak_sign_shop", () -> new BlockItem(OAK_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_STONEMASON_ITEM = ITEMS.register("oak_sign_stonemason", () -> new BlockItem(OAK_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TANNERY_ITEM = ITEMS.register("oak_sign_tannery", () -> new BlockItem(OAK_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TAVERN_ITEM = ITEMS.register("oak_sign_tavern", () -> new BlockItem(OAK_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_TOOLSMITH_ITEM = ITEMS.register("oak_sign_toolsmith", () -> new BlockItem(OAK_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_WEAPONSMITH_ITEM = ITEMS.register("oak_sign_weaponsmith", () -> new BlockItem(OAK_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_WELCOME_ITEM = ITEMS.register("oak_sign_welcome", () -> new BlockItem(OAK_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_SIGN_XP_FARM_ITEM = ITEMS.register("oak_sign_xp_farm", () -> new BlockItem(OAK_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_0_ITEM = ITEMS.register("oak_trapdoor_0", () -> new BlockItem(OAK_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_1_ITEM = ITEMS.register("oak_trapdoor_1", () -> new BlockItem(OAK_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OAK_TRAPDOOR_2_ITEM = ITEMS.register("oak_trapdoor_2", () -> new BlockItem(OAK_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_CARPET_0_ITEM = ITEMS.register("orange_carpet_0", () -> new BlockItem(ORANGE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_CARPET_0A_ITEM = ITEMS.register("orange_carpet_0a", () -> new BlockItem(ORANGE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0_ITEM = ITEMS.register("orange_tulip_0", () -> new BlockItem(ORANGE_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0_WALL_ITEM = ITEMS.register("orange_tulip_0_wall", () -> new BlockItem(ORANGE_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0A_ITEM = ITEMS.register("orange_tulip_0a", () -> new BlockItem(ORANGE_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_TULIP_0A_WALL_ITEM = ITEMS.register("orange_tulip_0a_wall", () -> new BlockItem(ORANGE_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ORANGE_WOOL_0_ITEM = ITEMS.register("orange_wool_0", () -> new BlockItem(ORANGE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_ITEM = ITEMS.register("oxeye_daisy_0", () -> new BlockItem(OXEYE_DAISY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_TOP_ITEM = ITEMS.register("oxeye_daisy_0_top", () -> new BlockItem(OXEYE_DAISY_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> OXEYE_DAISY_0_WALL_ITEM = ITEMS.register("oxeye_daisy_0_wall", () -> new BlockItem(OXEYE_DAISY_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0_ITEM = ITEMS.register("painting_0", () -> new BlockItem(PAINTING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0A_ITEM = ITEMS.register("painting_0a", () -> new BlockItem(PAINTING_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0B_ITEM = ITEMS.register("painting_0b", () -> new BlockItem(PAINTING_0B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0C_ITEM = ITEMS.register("painting_0c", () -> new BlockItem(PAINTING_0C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_0D_ITEM = ITEMS.register("painting_0d", () -> new BlockItem(PAINTING_0D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1_ITEM = ITEMS.register("painting_1", () -> new BlockItem(PAINTING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1A_ITEM = ITEMS.register("painting_1a", () -> new BlockItem(PAINTING_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1B_ITEM = ITEMS.register("painting_1b", () -> new BlockItem(PAINTING_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1C_ITEM = ITEMS.register("painting_1c", () -> new BlockItem(PAINTING_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_1D_ITEM = ITEMS.register("painting_1d", () -> new BlockItem(PAINTING_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2_ITEM = ITEMS.register("painting_2", () -> new BlockItem(PAINTING_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2A_ITEM = ITEMS.register("painting_2a", () -> new BlockItem(PAINTING_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2B_ITEM = ITEMS.register("painting_2b", () -> new BlockItem(PAINTING_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2C_ITEM = ITEMS.register("painting_2c", () -> new BlockItem(PAINTING_2C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2D_ITEM = ITEMS.register("painting_2d", () -> new BlockItem(PAINTING_2D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2E_ITEM = ITEMS.register("painting_2e", () -> new BlockItem(PAINTING_2E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_2F_ITEM = ITEMS.register("painting_2f", () -> new BlockItem(PAINTING_2F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3_ITEM = ITEMS.register("painting_3", () -> new BlockItem(PAINTING_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3A_ITEM = ITEMS.register("painting_3a", () -> new BlockItem(PAINTING_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3B_ITEM = ITEMS.register("painting_3b", () -> new BlockItem(PAINTING_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_3C_ITEM = ITEMS.register("painting_3c", () -> new BlockItem(PAINTING_3C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4_ITEM = ITEMS.register("painting_4", () -> new BlockItem(PAINTING_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4A_ITEM = ITEMS.register("painting_4a", () -> new BlockItem(PAINTING_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4B_ITEM = ITEMS.register("painting_4b", () -> new BlockItem(PAINTING_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4C_ITEM = ITEMS.register("painting_4c", () -> new BlockItem(PAINTING_4C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4D_ITEM = ITEMS.register("painting_4d", () -> new BlockItem(PAINTING_4D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4E_ITEM = ITEMS.register("painting_4e", () -> new BlockItem(PAINTING_4E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4F_ITEM = ITEMS.register("painting_4f", () -> new BlockItem(PAINTING_4F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4G_ITEM = ITEMS.register("painting_4g", () -> new BlockItem(PAINTING_4G.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4H_ITEM = ITEMS.register("painting_4h", () -> new BlockItem(PAINTING_4H.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4I_ITEM = ITEMS.register("painting_4i", () -> new BlockItem(PAINTING_4I.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4J_ITEM = ITEMS.register("painting_4j", () -> new BlockItem(PAINTING_4J.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_4K_ITEM = ITEMS.register("painting_4k", () -> new BlockItem(PAINTING_4K.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5_ITEM = ITEMS.register("painting_5", () -> new BlockItem(PAINTING_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5A_ITEM = ITEMS.register("painting_5a", () -> new BlockItem(PAINTING_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5B_ITEM = ITEMS.register("painting_5b", () -> new BlockItem(PAINTING_5B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_5C_ITEM = ITEMS.register("painting_5c", () -> new BlockItem(PAINTING_5C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6_ITEM = ITEMS.register("painting_6", () -> new BlockItem(PAINTING_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6A_ITEM = ITEMS.register("painting_6a", () -> new BlockItem(PAINTING_6A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6B_ITEM = ITEMS.register("painting_6b", () -> new BlockItem(PAINTING_6B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6C_ITEM = ITEMS.register("painting_6c", () -> new BlockItem(PAINTING_6C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6D_ITEM = ITEMS.register("painting_6d", () -> new BlockItem(PAINTING_6D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6E_ITEM = ITEMS.register("painting_6e", () -> new BlockItem(PAINTING_6E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_6F_ITEM = ITEMS.register("painting_6f", () -> new BlockItem(PAINTING_6F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_7_ITEM = ITEMS.register("painting_7", () -> new BlockItem(PAINTING_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_7A_ITEM = ITEMS.register("painting_7a", () -> new BlockItem(PAINTING_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_8_ITEM = ITEMS.register("painting_8", () -> new BlockItem(PAINTING_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_0_ITEM = ITEMS.register("painting_decor_0", () -> new BlockItem(PAINTING_DECOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_1_ITEM = ITEMS.register("painting_decor_1", () -> new BlockItem(PAINTING_DECOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10_ITEM = ITEMS.register("painting_decor_10", () -> new BlockItem(PAINTING_DECOR_10.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10A_ITEM = ITEMS.register("painting_decor_10a", () -> new BlockItem(PAINTING_DECOR_10A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_10B_ITEM = ITEMS.register("painting_decor_10b", () -> new BlockItem(PAINTING_DECOR_10B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_11_ITEM = ITEMS.register("painting_decor_11", () -> new BlockItem(PAINTING_DECOR_11.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_11A_ITEM = ITEMS.register("painting_decor_11a", () -> new BlockItem(PAINTING_DECOR_11A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_12_ITEM = ITEMS.register("painting_decor_12", () -> new BlockItem(PAINTING_DECOR_12.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_13_ITEM = ITEMS.register("painting_decor_13", () -> new BlockItem(PAINTING_DECOR_13.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14_ITEM = ITEMS.register("painting_decor_14", () -> new BlockItem(PAINTING_DECOR_14.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14_TOP_ITEM = ITEMS.register("painting_decor_14_top", () -> new BlockItem(PAINTING_DECOR_14_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14A_ITEM = ITEMS.register("painting_decor_14a", () -> new BlockItem(PAINTING_DECOR_14A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14A_TOP_ITEM = ITEMS.register("painting_decor_14a_top", () -> new BlockItem(PAINTING_DECOR_14A_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14B_ITEM = ITEMS.register("painting_decor_14b", () -> new BlockItem(PAINTING_DECOR_14B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14B_TOP_ITEM = ITEMS.register("painting_decor_14b_top", () -> new BlockItem(PAINTING_DECOR_14B_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14C_ITEM = ITEMS.register("painting_decor_14c", () -> new BlockItem(PAINTING_DECOR_14C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14C_TOP_ITEM = ITEMS.register("painting_decor_14c_top", () -> new BlockItem(PAINTING_DECOR_14C_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14D_ITEM = ITEMS.register("painting_decor_14d", () -> new BlockItem(PAINTING_DECOR_14D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14D_TOP_ITEM = ITEMS.register("painting_decor_14d_top", () -> new BlockItem(PAINTING_DECOR_14D_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14E_ITEM = ITEMS.register("painting_decor_14e", () -> new BlockItem(PAINTING_DECOR_14E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14E_TOP_ITEM = ITEMS.register("painting_decor_14e_top", () -> new BlockItem(PAINTING_DECOR_14E_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14F_ITEM = ITEMS.register("painting_decor_14f", () -> new BlockItem(PAINTING_DECOR_14F.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_14F_TOP_ITEM = ITEMS.register("painting_decor_14f_top", () -> new BlockItem(PAINTING_DECOR_14F_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15_ITEM = ITEMS.register("painting_decor_15", () -> new BlockItem(PAINTING_DECOR_15.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15A_ITEM = ITEMS.register("painting_decor_15a", () -> new BlockItem(PAINTING_DECOR_15A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15B_ITEM = ITEMS.register("painting_decor_15b", () -> new BlockItem(PAINTING_DECOR_15B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_15C_ITEM = ITEMS.register("painting_decor_15c", () -> new BlockItem(PAINTING_DECOR_15C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_16_ITEM = ITEMS.register("painting_decor_16", () -> new BlockItem(PAINTING_DECOR_16.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_16A_ITEM = ITEMS.register("painting_decor_16a", () -> new BlockItem(PAINTING_DECOR_16A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_1A_ITEM = ITEMS.register("painting_decor_1a", () -> new BlockItem(PAINTING_DECOR_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_2_ITEM = ITEMS.register("painting_decor_2", () -> new BlockItem(PAINTING_DECOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_20_ITEM = ITEMS.register("painting_decor_20", () -> new BlockItem(PAINTING_DECOR_20.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_20A_ITEM = ITEMS.register("painting_decor_20a", () -> new BlockItem(PAINTING_DECOR_20A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_3_ITEM = ITEMS.register("painting_decor_3", () -> new BlockItem(PAINTING_DECOR_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30_ITEM = ITEMS.register("painting_decor_30", () -> new BlockItem(PAINTING_DECOR_30.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30A_ITEM = ITEMS.register("painting_decor_30a", () -> new BlockItem(PAINTING_DECOR_30A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_30B_ITEM = ITEMS.register("painting_decor_30b", () -> new BlockItem(PAINTING_DECOR_30B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31_ITEM = ITEMS.register("painting_decor_31", () -> new BlockItem(PAINTING_DECOR_31.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31A_ITEM = ITEMS.register("painting_decor_31a", () -> new BlockItem(PAINTING_DECOR_31A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_31B_ITEM = ITEMS.register("painting_decor_31b", () -> new BlockItem(PAINTING_DECOR_31B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32_ITEM = ITEMS.register("painting_decor_32", () -> new BlockItem(PAINTING_DECOR_32.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32A_ITEM = ITEMS.register("painting_decor_32a", () -> new BlockItem(PAINTING_DECOR_32A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_32B_ITEM = ITEMS.register("painting_decor_32b", () -> new BlockItem(PAINTING_DECOR_32B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33_ITEM = ITEMS.register("painting_decor_33", () -> new BlockItem(PAINTING_DECOR_33.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33A_ITEM = ITEMS.register("painting_decor_33a", () -> new BlockItem(PAINTING_DECOR_33A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_33B_ITEM = ITEMS.register("painting_decor_33b", () -> new BlockItem(PAINTING_DECOR_33B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34_ITEM = ITEMS.register("painting_decor_34", () -> new BlockItem(PAINTING_DECOR_34.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34A_ITEM = ITEMS.register("painting_decor_34a", () -> new BlockItem(PAINTING_DECOR_34A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_34B_ITEM = ITEMS.register("painting_decor_34b", () -> new BlockItem(PAINTING_DECOR_34B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_3A_ITEM = ITEMS.register("painting_decor_3a", () -> new BlockItem(PAINTING_DECOR_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_4_ITEM = ITEMS.register("painting_decor_4", () -> new BlockItem(PAINTING_DECOR_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_40_ITEM = ITEMS.register("painting_decor_40", () -> new BlockItem(PAINTING_DECOR_40.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_41_ITEM = ITEMS.register("painting_decor_41", () -> new BlockItem(PAINTING_DECOR_41.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_42_ITEM = ITEMS.register("painting_decor_42", () -> new BlockItem(PAINTING_DECOR_42.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_5_ITEM = ITEMS.register("painting_decor_5", () -> new BlockItem(PAINTING_DECOR_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50_ITEM = ITEMS.register("painting_decor_50", () -> new BlockItem(PAINTING_DECOR_50.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50A_ITEM = ITEMS.register("painting_decor_50a", () -> new BlockItem(PAINTING_DECOR_50A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50B_ITEM = ITEMS.register("painting_decor_50b", () -> new BlockItem(PAINTING_DECOR_50B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50C_ITEM = ITEMS.register("painting_decor_50c", () -> new BlockItem(PAINTING_DECOR_50C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50D_ITEM = ITEMS.register("painting_decor_50d", () -> new BlockItem(PAINTING_DECOR_50D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_50E_ITEM = ITEMS.register("painting_decor_50e", () -> new BlockItem(PAINTING_DECOR_50E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51_ITEM = ITEMS.register("painting_decor_51", () -> new BlockItem(PAINTING_DECOR_51.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51A_ITEM = ITEMS.register("painting_decor_51a", () -> new BlockItem(PAINTING_DECOR_51A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51B_ITEM = ITEMS.register("painting_decor_51b", () -> new BlockItem(PAINTING_DECOR_51B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51C_ITEM = ITEMS.register("painting_decor_51c", () -> new BlockItem(PAINTING_DECOR_51C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51D_ITEM = ITEMS.register("painting_decor_51d", () -> new BlockItem(PAINTING_DECOR_51D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_51E_ITEM = ITEMS.register("painting_decor_51e", () -> new BlockItem(PAINTING_DECOR_51E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52_ITEM = ITEMS.register("painting_decor_52", () -> new BlockItem(PAINTING_DECOR_52.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52A_ITEM = ITEMS.register("painting_decor_52a", () -> new BlockItem(PAINTING_DECOR_52A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52B_ITEM = ITEMS.register("painting_decor_52b", () -> new BlockItem(PAINTING_DECOR_52B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52C_ITEM = ITEMS.register("painting_decor_52c", () -> new BlockItem(PAINTING_DECOR_52C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52D_ITEM = ITEMS.register("painting_decor_52d", () -> new BlockItem(PAINTING_DECOR_52D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_52E_ITEM = ITEMS.register("painting_decor_52e", () -> new BlockItem(PAINTING_DECOR_52E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_6_ITEM = ITEMS.register("painting_decor_6", () -> new BlockItem(PAINTING_DECOR_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_7_ITEM = ITEMS.register("painting_decor_7", () -> new BlockItem(PAINTING_DECOR_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_90_ITEM = ITEMS.register("painting_decor_90", () -> new BlockItem(PAINTING_DECOR_90.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAINTING_DECOR_91_ITEM = ITEMS.register("painting_decor_91", () -> new BlockItem(PAINTING_DECOR_91.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_0_ITEM = ITEMS.register("paper_0", () -> new BlockItem(PAPER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_1_ITEM = ITEMS.register("paper_1", () -> new BlockItem(PAPER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_2_ITEM = ITEMS.register("paper_2", () -> new BlockItem(PAPER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_3_ITEM = ITEMS.register("paper_3", () -> new BlockItem(PAPER_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_4_ITEM = ITEMS.register("paper_4", () -> new BlockItem(PAPER_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PAPER_5_ITEM = ITEMS.register("paper_5", () -> new BlockItem(PAPER_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PEONY_0_ITEM = ITEMS.register("peony_0", () -> new BlockItem(PEONY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_CARPET_0_ITEM = ITEMS.register("pink_carpet_0", () -> new BlockItem(PINK_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_CARPET_0A_ITEM = ITEMS.register("pink_carpet_0a", () -> new BlockItem(PINK_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0_ITEM = ITEMS.register("pink_tulip_0", () -> new BlockItem(PINK_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0_WALL_ITEM = ITEMS.register("pink_tulip_0_wall", () -> new BlockItem(PINK_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0A_ITEM = ITEMS.register("pink_tulip_0a", () -> new BlockItem(PINK_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_TULIP_0A_WALL_ITEM = ITEMS.register("pink_tulip_0a_wall", () -> new BlockItem(PINK_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PINK_WOOL_0_ITEM = ITEMS.register("pink_wool_0", () -> new BlockItem(PINK_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_ITEM = ITEMS.register("poppy_0", () -> new BlockItem(POPPY_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_TOP_ITEM = ITEMS.register("poppy_0_top", () -> new BlockItem(POPPY_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POPPY_0_WALL_ITEM = ITEMS.register("poppy_0_wall", () -> new BlockItem(POPPY_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_0_ITEM = ITEMS.register("potato_0", () -> new BlockItem(POTATO_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_1_ITEM = ITEMS.register("potato_1", () -> new BlockItem(POTATO_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_1_TOP_ITEM = ITEMS.register("potato_1_top", () -> new BlockItem(POTATO_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTATO_2_ITEM = ITEMS.register("potato_2", () -> new BlockItem(POTATO_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> POTION_0_ITEM = ITEMS.register("potion_0", () -> new BlockItem(POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUFFERFISH_0_ITEM = ITEMS.register("pufferfish_0", () -> new BlockItem(PUFFERFISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUFFERFISH_1_ITEM = ITEMS.register("pufferfish_1", () -> new BlockItem(PUFFERFISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_0_ITEM = ITEMS.register("pumpkin_0", () -> new BlockItem(PUMPKIN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_1_ITEM = ITEMS.register("pumpkin_1", () -> new BlockItem(PUMPKIN_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_PIE_0_ITEM = ITEMS.register("pumpkin_pie_0", () -> new BlockItem(PUMPKIN_PIE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PUMPKIN_SEEDS_0_ITEM = ITEMS.register("pumpkin_seeds_0", () -> new BlockItem(PUMPKIN_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_CARPET_0_ITEM = ITEMS.register("purple_carpet_0", () -> new BlockItem(PURPLE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_CARPET_0A_ITEM = ITEMS.register("purple_carpet_0a", () -> new BlockItem(PURPLE_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> PURPLE_WOOL_0_ITEM = ITEMS.register("purple_wool_0", () -> new BlockItem(PURPLE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0_ITEM = ITEMS.register("rabbit_hide_0", () -> new BlockItem(RABBIT_HIDE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0_WALL_ITEM = ITEMS.register("rabbit_hide_0_wall", () -> new BlockItem(RABBIT_HIDE_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0A_ITEM = ITEMS.register("rabbit_hide_0a", () -> new BlockItem(RABBIT_HIDE_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_0A_WALL_ITEM = ITEMS.register("rabbit_hide_0a_wall", () -> new BlockItem(RABBIT_HIDE_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1_ITEM = ITEMS.register("rabbit_hide_1", () -> new BlockItem(RABBIT_HIDE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1A_ITEM = ITEMS.register("rabbit_hide_1a", () -> new BlockItem(RABBIT_HIDE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1B_ITEM = ITEMS.register("rabbit_hide_1b", () -> new BlockItem(RABBIT_HIDE_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1C_ITEM = ITEMS.register("rabbit_hide_1c", () -> new BlockItem(RABBIT_HIDE_1C.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1D_ITEM = ITEMS.register("rabbit_hide_1d", () -> new BlockItem(RABBIT_HIDE_1D.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_HIDE_1E_ITEM = ITEMS.register("rabbit_hide_1e", () -> new BlockItem(RABBIT_HIDE_1E.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RABBIT_STEW_0_ITEM = ITEMS.register("rabbit_stew_0", () -> new BlockItem(RABBIT_STEW_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_BEEF_0_ITEM = ITEMS.register("raw_beef_0", () -> new BlockItem(RAW_BEEF_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_BEEF_1_ITEM = ITEMS.register("raw_beef_1", () -> new BlockItem(RAW_BEEF_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_CHICKEN_0_ITEM = ITEMS.register("raw_chicken_0", () -> new BlockItem(RAW_CHICKEN_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_CHICKEN_0_TOP_ITEM = ITEMS.register("raw_chicken_0_top", () -> new BlockItem(RAW_CHICKEN_0_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_0_ITEM = ITEMS.register("raw_cod_0", () -> new BlockItem(RAW_COD_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_1_ITEM = ITEMS.register("raw_cod_1", () -> new BlockItem(RAW_COD_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_COD_1A_ITEM = ITEMS.register("raw_cod_1a", () -> new BlockItem(RAW_COD_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_MUTTON_0_ITEM = ITEMS.register("raw_mutton_0", () -> new BlockItem(RAW_MUTTON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_0_ITEM = ITEMS.register("raw_porkchop_0", () -> new BlockItem(RAW_PORKCHOP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_1_ITEM = ITEMS.register("raw_porkchop_1", () -> new BlockItem(RAW_PORKCHOP_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_2_ITEM = ITEMS.register("raw_porkchop_2", () -> new BlockItem(RAW_PORKCHOP_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_3_ITEM = ITEMS.register("raw_porkchop_3", () -> new BlockItem(RAW_PORKCHOP_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_PORKCHOP_4_ITEM = ITEMS.register("raw_porkchop_4", () -> new BlockItem(RAW_PORKCHOP_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_RABBIT_0_ITEM = ITEMS.register("raw_rabbit_0", () -> new BlockItem(RAW_RABBIT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_0_ITEM = ITEMS.register("raw_salmon_0", () -> new BlockItem(RAW_SALMON_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_1_ITEM = ITEMS.register("raw_salmon_1", () -> new BlockItem(RAW_SALMON_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RAW_SALMON_2_ITEM = ITEMS.register("raw_salmon_2", () -> new BlockItem(RAW_SALMON_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_CARPET_0_ITEM = ITEMS.register("red_carpet_0", () -> new BlockItem(RED_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_CARPET_0A_ITEM = ITEMS.register("red_carpet_0a", () -> new BlockItem(RED_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0_ITEM = ITEMS.register("red_tulip_0", () -> new BlockItem(RED_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0_WALL_ITEM = ITEMS.register("red_tulip_0_wall", () -> new BlockItem(RED_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0A_ITEM = ITEMS.register("red_tulip_0a", () -> new BlockItem(RED_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_TULIP_0A_WALL_ITEM = ITEMS.register("red_tulip_0a_wall", () -> new BlockItem(RED_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> RED_WOOL_0_ITEM = ITEMS.register("red_wool_0", () -> new BlockItem(RED_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> REDSTONE_0_ITEM = ITEMS.register("redstone_0", () -> new BlockItem(REDSTONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> ROSE_BUSH_0_ITEM = ITEMS.register("rose_bush_0", () -> new BlockItem(ROSE_BUSH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SKELETON_SKULL_0_ITEM = ITEMS.register("skeleton_skull_0", () -> new BlockItem(SKELETON_SKULL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_0_ITEM = ITEMS.register("snow_block_0", () -> new BlockItem(SNOW_BLOCK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_1_ITEM = ITEMS.register("snow_block_1", () -> new BlockItem(SNOW_BLOCK_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOW_BLOCK_1A_ITEM = ITEMS.register("snow_block_1a", () -> new BlockItem(SNOW_BLOCK_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SNOWBALL_0_ITEM = ITEMS.register("snowball_0", () -> new BlockItem(SNOWBALL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPLASH_POTION_0_ITEM = ITEMS.register("splash_potion_0", () -> new BlockItem(SPLASH_POTION_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_FENCE_0_ITEM = ITEMS.register("spruce_fence_0", () -> new BlockItem(SPRUCE_FENCE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_FENCE_1_ITEM = ITEMS.register("spruce_fence_1", () -> new BlockItem(SPRUCE_FENCE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_0_ITEM = ITEMS.register("spruce_leaves_0", () -> new BlockItem(SPRUCE_LEAVES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_1_ITEM = ITEMS.register("spruce_leaves_1", () -> new BlockItem(SPRUCE_LEAVES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_1A_ITEM = ITEMS.register("spruce_leaves_1a", () -> new BlockItem(SPRUCE_LEAVES_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2_ITEM = ITEMS.register("spruce_leaves_2", () -> new BlockItem(SPRUCE_LEAVES_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2A_ITEM = ITEMS.register("spruce_leaves_2a", () -> new BlockItem(SPRUCE_LEAVES_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_2B_ITEM = ITEMS.register("spruce_leaves_2b", () -> new BlockItem(SPRUCE_LEAVES_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_3_ITEM = ITEMS.register("spruce_leaves_3", () -> new BlockItem(SPRUCE_LEAVES_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_LEAVES_3A_ITEM = ITEMS.register("spruce_leaves_3a", () -> new BlockItem(SPRUCE_LEAVES_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SAPLING_0_ITEM = ITEMS.register("spruce_sapling_0", () -> new BlockItem(SPRUCE_SAPLING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SAPLING_1_ITEM = ITEMS.register("spruce_sapling_1", () -> new BlockItem(SPRUCE_SAPLING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_ARMORER_ITEM = ITEMS.register("spruce_sign_armorer", () -> new BlockItem(SPRUCE_SIGN_ARMORER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BAKERY_ITEM = ITEMS.register("spruce_sign_bakery", () -> new BlockItem(SPRUCE_SIGN_BAKERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BAR_ITEM = ITEMS.register("spruce_sign_bar", () -> new BlockItem(SPRUCE_SIGN_BAR.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BLACKSMITH_ITEM = ITEMS.register("spruce_sign_blacksmith", () -> new BlockItem(SPRUCE_SIGN_BLACKSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_BUTCHER_ITEM = ITEMS.register("spruce_sign_butcher", () -> new BlockItem(SPRUCE_SIGN_BUTCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_CLERIC_ITEM = ITEMS.register("spruce_sign_cleric", () -> new BlockItem(SPRUCE_SIGN_CLERIC.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_COFFEE_ITEM = ITEMS.register("spruce_sign_coffee", () -> new BlockItem(SPRUCE_SIGN_COFFEE.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_ENCHANT_ITEM = ITEMS.register("spruce_sign_enchant", () -> new BlockItem(SPRUCE_SIGN_ENCHANT.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FARMER_ITEM = ITEMS.register("spruce_sign_farmer", () -> new BlockItem(SPRUCE_SIGN_FARMER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FISHERMAN_ITEM = ITEMS.register("spruce_sign_fisherman", () -> new BlockItem(SPRUCE_SIGN_FISHERMAN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_FLETCHER_ITEM = ITEMS.register("spruce_sign_fletcher", () -> new BlockItem(SPRUCE_SIGN_FLETCHER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_INN_ITEM = ITEMS.register("spruce_sign_inn", () -> new BlockItem(SPRUCE_SIGN_INN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_LIBRARY_ITEM = ITEMS.register("spruce_sign_library", () -> new BlockItem(SPRUCE_SIGN_LIBRARY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_MAP_ITEM = ITEMS.register("spruce_sign_map", () -> new BlockItem(SPRUCE_SIGN_MAP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_OPEN_ITEM = ITEMS.register("spruce_sign_open", () -> new BlockItem(SPRUCE_SIGN_OPEN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_POTION_ITEM = ITEMS.register("spruce_sign_potion", () -> new BlockItem(SPRUCE_SIGN_POTION.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_SHEPHERD_ITEM = ITEMS.register("spruce_sign_shepherd", () -> new BlockItem(SPRUCE_SIGN_SHEPHERD.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_SHOP_ITEM = ITEMS.register("spruce_sign_shop", () -> new BlockItem(SPRUCE_SIGN_SHOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_STONEMASON_ITEM = ITEMS.register("spruce_sign_stonemason", () -> new BlockItem(SPRUCE_SIGN_STONEMASON.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TANNERY_ITEM = ITEMS.register("spruce_sign_tannery", () -> new BlockItem(SPRUCE_SIGN_TANNERY.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TAVERN_ITEM = ITEMS.register("spruce_sign_tavern", () -> new BlockItem(SPRUCE_SIGN_TAVERN.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_TOOLSMITH_ITEM = ITEMS.register("spruce_sign_toolsmith", () -> new BlockItem(SPRUCE_SIGN_TOOLSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_WEAPONSMITH_ITEM = ITEMS.register("spruce_sign_weaponsmith", () -> new BlockItem(SPRUCE_SIGN_WEAPONSMITH.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_WELCOME_ITEM = ITEMS.register("spruce_sign_welcome", () -> new BlockItem(SPRUCE_SIGN_WELCOME.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_SIGN_XP_FARM_ITEM = ITEMS.register("spruce_sign_xp_farm", () -> new BlockItem(SPRUCE_SIGN_XP_FARM.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_0_ITEM = ITEMS.register("spruce_trapdoor_0", () -> new BlockItem(SPRUCE_TRAPDOOR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_1_ITEM = ITEMS.register("spruce_trapdoor_1", () -> new BlockItem(SPRUCE_TRAPDOOR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SPRUCE_TRAPDOOR_2_ITEM = ITEMS.register("spruce_trapdoor_2", () -> new BlockItem(SPRUCE_TRAPDOOR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STEAK_0_ITEM = ITEMS.register("steak_0", () -> new BlockItem(STEAK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STICK_0_ITEM = ITEMS.register("stick_0", () -> new BlockItem(STICK_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STONE_0_ITEM = ITEMS.register("stone_0", () -> new BlockItem(STONE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_0_ITEM = ITEMS.register("sugar_0", () -> new BlockItem(SUGAR_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1_ITEM = ITEMS.register("sugar_1", () -> new BlockItem(SUGAR_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1A_ITEM = ITEMS.register("sugar_1a", () -> new BlockItem(SUGAR_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_1B_ITEM = ITEMS.register("sugar_1b", () -> new BlockItem(SUGAR_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_2_ITEM = ITEMS.register("sugar_2", () -> new BlockItem(SUGAR_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_3_ITEM = ITEMS.register("sugar_3", () -> new BlockItem(SUGAR_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_4_ITEM = ITEMS.register("sugar_4", () -> new BlockItem(SUGAR_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_5_ITEM = ITEMS.register("sugar_5", () -> new BlockItem(SUGAR_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_5A_ITEM = ITEMS.register("sugar_5a", () -> new BlockItem(SUGAR_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_6_ITEM = ITEMS.register("sugar_6", () -> new BlockItem(SUGAR_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUGAR_7_ITEM = ITEMS.register("sugar_7", () -> new BlockItem(SUGAR_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SUNFLOWER_0_ITEM = ITEMS.register("sunflower_0", () -> new BlockItem(SUNFLOWER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_0_ITEM = ITEMS.register("sweet_berries_0", () -> new BlockItem(SWEET_BERRIES_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_1_ITEM = ITEMS.register("sweet_berries_1", () -> new BlockItem(SWEET_BERRIES_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SWEET_BERRIES_1_TOP_ITEM = ITEMS.register("sweet_berries_1_top", () -> new BlockItem(SWEET_BERRIES_1_TOP.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_0_ITEM = ITEMS.register("terracotta_0", () -> new BlockItem(TERRACOTTA_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_1_ITEM = ITEMS.register("terracotta_1", () -> new BlockItem(TERRACOTTA_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_1A_ITEM = ITEMS.register("terracotta_1a", () -> new BlockItem(TERRACOTTA_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2_ITEM = ITEMS.register("terracotta_2", () -> new BlockItem(TERRACOTTA_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2A_ITEM = ITEMS.register("terracotta_2a", () -> new BlockItem(TERRACOTTA_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_2B_ITEM = ITEMS.register("terracotta_2b", () -> new BlockItem(TERRACOTTA_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_3_ITEM = ITEMS.register("terracotta_3", () -> new BlockItem(TERRACOTTA_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4_ITEM = ITEMS.register("terracotta_4", () -> new BlockItem(TERRACOTTA_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4A_ITEM = ITEMS.register("terracotta_4a", () -> new BlockItem(TERRACOTTA_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TERRACOTTA_4B_ITEM = ITEMS.register("terracotta_4b", () -> new BlockItem(TERRACOTTA_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0_ITEM = ITEMS.register("torch_0", () -> new BlockItem(TORCH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0_WALL_ITEM = ITEMS.register("torch_0_wall", () -> new BlockItem(TORCH_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0A_ITEM = ITEMS.register("torch_0a", () -> new BlockItem(TORCH_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_0A_WALL_ITEM = ITEMS.register("torch_0a_wall", () -> new BlockItem(TORCH_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_1_ITEM = ITEMS.register("torch_1", () -> new BlockItem(TORCH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_1_WALL_ITEM = ITEMS.register("torch_1_wall", () -> new BlockItem(TORCH_1_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_2_ITEM = ITEMS.register("torch_2", () -> new BlockItem(TORCH_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_2_WALL_ITEM = ITEMS.register("torch_2_wall", () -> new BlockItem(TORCH_2_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3_ITEM = ITEMS.register("torch_3", () -> new BlockItem(TORCH_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3_WALL_ITEM = ITEMS.register("torch_3_wall", () -> new BlockItem(TORCH_3_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3A_ITEM = ITEMS.register("torch_3a", () -> new BlockItem(TORCH_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3A_WALL_ITEM = ITEMS.register("torch_3a_wall", () -> new BlockItem(TORCH_3A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3B_ITEM = ITEMS.register("torch_3b", () -> new BlockItem(TORCH_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_3B_WALL_ITEM = ITEMS.register("torch_3b_wall", () -> new BlockItem(TORCH_3B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4_ITEM = ITEMS.register("torch_4", () -> new BlockItem(TORCH_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4_WALL_ITEM = ITEMS.register("torch_4_wall", () -> new BlockItem(TORCH_4_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4A_ITEM = ITEMS.register("torch_4a", () -> new BlockItem(TORCH_4A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4A_WALL_ITEM = ITEMS.register("torch_4a_wall", () -> new BlockItem(TORCH_4A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4B_ITEM = ITEMS.register("torch_4b", () -> new BlockItem(TORCH_4B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_4B_WALL_ITEM = ITEMS.register("torch_4b_wall", () -> new BlockItem(TORCH_4B_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5_ITEM = ITEMS.register("torch_5", () -> new BlockItem(TORCH_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5_WALL_ITEM = ITEMS.register("torch_5_wall", () -> new BlockItem(TORCH_5_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5A_ITEM = ITEMS.register("torch_5a", () -> new BlockItem(TORCH_5A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_5A_WALL_ITEM = ITEMS.register("torch_5a_wall", () -> new BlockItem(TORCH_5A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_6_ITEM = ITEMS.register("torch_6", () -> new BlockItem(TORCH_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_6_WALL_ITEM = ITEMS.register("torch_6_wall", () -> new BlockItem(TORCH_6_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_7_ITEM = ITEMS.register("torch_7", () -> new BlockItem(TORCH_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_7_WALL_ITEM = ITEMS.register("torch_7_wall", () -> new BlockItem(TORCH_7_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_8_ITEM = ITEMS.register("torch_8", () -> new BlockItem(TORCH_8.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_8_WALL_ITEM = ITEMS.register("torch_8_wall", () -> new BlockItem(TORCH_8_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_9_ITEM = ITEMS.register("torch_9", () -> new BlockItem(TORCH_9.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TORCH_9_WALL_ITEM = ITEMS.register("torch_9_wall", () -> new BlockItem(TORCH_9_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TOTEM_OF_UNDYING_0_ITEM = ITEMS.register("totem_of_undying_0", () -> new BlockItem(TOTEM_OF_UNDYING_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TOTEM_OF_UNDYING_1_ITEM = ITEMS.register("totem_of_undying_1", () -> new BlockItem(TOTEM_OF_UNDYING_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TROPICAL_FISH_0_ITEM = ITEMS.register("tropical_fish_0", () -> new BlockItem(TROPICAL_FISH_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> TROPICAL_FISH_1_ITEM = ITEMS.register("tropical_fish_1", () -> new BlockItem(TROPICAL_FISH_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_0_ITEM = ITEMS.register("vine_0", () -> new BlockItem(VINE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_1_ITEM = ITEMS.register("vine_1", () -> new BlockItem(VINE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_2_ITEM = ITEMS.register("vine_2", () -> new BlockItem(VINE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_3_ITEM = ITEMS.register("vine_3", () -> new BlockItem(VINE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_4_ITEM = ITEMS.register("vine_4", () -> new BlockItem(VINE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> VINE_5_ITEM = ITEMS.register("vine_5", () -> new BlockItem(VINE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_0_ITEM = ITEMS.register("water_bottle_0", () -> new BlockItem(WATER_BOTTLE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1_ITEM = ITEMS.register("water_bottle_1", () -> new BlockItem(WATER_BOTTLE_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1A_ITEM = ITEMS.register("water_bottle_1a", () -> new BlockItem(WATER_BOTTLE_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_1B_ITEM = ITEMS.register("water_bottle_1b", () -> new BlockItem(WATER_BOTTLE_1B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_2_ITEM = ITEMS.register("water_bottle_2", () -> new BlockItem(WATER_BOTTLE_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_3_ITEM = ITEMS.register("water_bottle_3", () -> new BlockItem(WATER_BOTTLE_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_3A_ITEM = ITEMS.register("water_bottle_3a", () -> new BlockItem(WATER_BOTTLE_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_4_ITEM = ITEMS.register("water_bottle_4", () -> new BlockItem(WATER_BOTTLE_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_5_ITEM = ITEMS.register("water_bottle_5", () -> new BlockItem(WATER_BOTTLE_5.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_6_ITEM = ITEMS.register("water_bottle_6", () -> new BlockItem(WATER_BOTTLE_6.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7_ITEM = ITEMS.register("water_bottle_7", () -> new BlockItem(WATER_BOTTLE_7.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7A_ITEM = ITEMS.register("water_bottle_7a", () -> new BlockItem(WATER_BOTTLE_7A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BOTTLE_7B_ITEM = ITEMS.register("water_bottle_7b", () -> new BlockItem(WATER_BOTTLE_7B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_0_ITEM = ITEMS.register("water_bucket_0", () -> new BlockItem(WATER_BUCKET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_1_ITEM = ITEMS.register("water_bucket_1", () -> new BlockItem(WATER_BUCKET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_1A_ITEM = ITEMS.register("water_bucket_1a", () -> new BlockItem(WATER_BUCKET_1A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_2_ITEM = ITEMS.register("water_bucket_2", () -> new BlockItem(WATER_BUCKET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_3_ITEM = ITEMS.register("water_bucket_3", () -> new BlockItem(WATER_BUCKET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WATER_BUCKET_4_ITEM = ITEMS.register("water_bucket_4", () -> new BlockItem(WATER_BUCKET_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_0_ITEM = ITEMS.register("wheat_0", () -> new BlockItem(WHEAT_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_1_ITEM = ITEMS.register("wheat_1", () -> new BlockItem(WHEAT_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHEAT_SEEDS_0_ITEM = ITEMS.register("wheat_seeds_0", () -> new BlockItem(WHEAT_SEEDS_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_0_ITEM = ITEMS.register("white_banner_0", () -> new BlockItem(WHITE_BANNER_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_1_ITEM = ITEMS.register("white_banner_1", () -> new BlockItem(WHITE_BANNER_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_2_ITEM = ITEMS.register("white_banner_2", () -> new BlockItem(WHITE_BANNER_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_3_ITEM = ITEMS.register("white_banner_3", () -> new BlockItem(WHITE_BANNER_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_BANNER_4_ITEM = ITEMS.register("white_banner_4", () -> new BlockItem(WHITE_BANNER_4.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_0_ITEM = ITEMS.register("white_carpet_0", () -> new BlockItem(WHITE_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_1_ITEM = ITEMS.register("white_carpet_1", () -> new BlockItem(WHITE_CARPET_1.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2_ITEM = ITEMS.register("white_carpet_2", () -> new BlockItem(WHITE_CARPET_2.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2A_ITEM = ITEMS.register("white_carpet_2a", () -> new BlockItem(WHITE_CARPET_2A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_2B_ITEM = ITEMS.register("white_carpet_2b", () -> new BlockItem(WHITE_CARPET_2B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3_ITEM = ITEMS.register("white_carpet_3", () -> new BlockItem(WHITE_CARPET_3.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3A_ITEM = ITEMS.register("white_carpet_3a", () -> new BlockItem(WHITE_CARPET_3A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_CARPET_3B_ITEM = ITEMS.register("white_carpet_3b", () -> new BlockItem(WHITE_CARPET_3B.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0_ITEM = ITEMS.register("white_tulip_0", () -> new BlockItem(WHITE_TULIP_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0_WALL_ITEM = ITEMS.register("white_tulip_0_wall", () -> new BlockItem(WHITE_TULIP_0_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0A_ITEM = ITEMS.register("white_tulip_0a", () -> new BlockItem(WHITE_TULIP_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_TULIP_0A_WALL_ITEM = ITEMS.register("white_tulip_0a_wall", () -> new BlockItem(WHITE_TULIP_0A_WALL.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_WOOL_0_ITEM = ITEMS.register("white_wool_0", () -> new BlockItem(WHITE_WOOL_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WHITE_WOOL_0A_ITEM = ITEMS.register("white_wool_0a", () -> new BlockItem(WHITE_WOOL_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> WITHER_ROSE_0_ITEM = ITEMS.register("wither_rose_0", () -> new BlockItem(WITHER_ROSE_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_CARPET_0_ITEM = ITEMS.register("yellow_carpet_0", () -> new BlockItem(YELLOW_CARPET_0.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_CARPET_0A_ITEM = ITEMS.register("yellow_carpet_0a", () -> new BlockItem(YELLOW_CARPET_0A.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> YELLOW_WOOL_0_ITEM = ITEMS.register("yellow_wool_0", () -> new BlockItem(YELLOW_WOOL_0.get(), new Item.Properties()));
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATIVE_TAB = CREATIVE_TABS.register("blocks", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.mizunocraft"))
            .icon(() -> OAK_LEAVES_2_ITEM.get().getDefaultInstance())
            .build());
    public MizunoCraft(IEventBus bus) {
        registerImportedPacks();
        BLOCKS.register(bus);
        ITEMS.register(bus);
        CREATIVE_TABS.register(bus);
        bus.addListener(this::buildCreativeTabContents);
    }

    private static final String[] IMPORTED_IDS = {
            // BEGIN GENERATED IMPORTED IDS
            "ghoulcraft_furniture_acacia_fence_a06",
            "ghoulcraft_furniture_acacia_fence_a07",
            "ghoulcraft_furniture_acacia_fence_a08",
            "ghoulcraft_furniture_acacia_fence_a09",
            "ghoulcraft_furniture_acacia_fence_a10",
            "ghoulcraft_furniture_acacia_fence_a11",
            "ghoulcraft_furniture_acacia_fence_a12",
            "ghoulcraft_furniture_acacia_fence_a13",
            "ghoulcraft_furniture_acacia_fence_a14",
            "ghoulcraft_furniture_barstool1acacia",
            "ghoulcraft_furniture_barstool1birch",
            "ghoulcraft_furniture_barstool1darkoak",
            "ghoulcraft_furniture_barstool1jungle",
            "ghoulcraft_furniture_barstool1oak",
            "ghoulcraft_furniture_barstool1spruce",
            "ghoulcraft_furniture_barstool2acacia",
            "ghoulcraft_furniture_barstool2birch",
            "ghoulcraft_furniture_barstool2darkoak",
            "ghoulcraft_furniture_barstool2jungle",
            "ghoulcraft_furniture_barstool2oak",
            "ghoulcraft_furniture_barstool2spruce",
            "ghoulcraft_furniture_barstool3acacia",
            "ghoulcraft_furniture_barstool3birch",
            "ghoulcraft_furniture_barstool3darkoak",
            "ghoulcraft_furniture_barstool3jungle",
            "ghoulcraft_furniture_barstool3oak",
            "ghoulcraft_furniture_barstool3spruce",
            "ghoulcraft_furniture_barstool4acacia",
            "ghoulcraft_furniture_barstool4birch",
            "ghoulcraft_furniture_barstool4darkoak",
            "ghoulcraft_furniture_barstool4jungle",
            "ghoulcraft_furniture_barstool4oak",
            "ghoulcraft_furniture_barstool4spruce",
            "ghoulcraft_furniture_beachchair1blue",
            "ghoulcraft_furniture_beachchair1lblue",
            "ghoulcraft_furniture_beachchair1lime",
            "ghoulcraft_furniture_beachchair1pink",
            "ghoulcraft_furniture_beachchair1yellow",
            "ghoulcraft_furniture_bed_iron_blue",
            "ghoulcraft_furniture_bed_iron_brown",
            "ghoulcraft_furniture_bed_iron_cyan",
            "ghoulcraft_furniture_bed_iron_gray",
            "ghoulcraft_furniture_bed_iron_green",
            "ghoulcraft_furniture_bed_iron_lblue",
            "ghoulcraft_furniture_bed_iron_lgray",
            "ghoulcraft_furniture_bed_iron_magenta",
            "ghoulcraft_furniture_bed_iron_orange",
            "ghoulcraft_furniture_bed_iron_white",
            "ghoulcraft_furniture_bed_iron1",
            "ghoulcraft_furniture_bed_iron2",
            "ghoulcraft_furniture_bed_iron3",
            "ghoulcraft_furniture_bed_iron4",
            "ghoulcraft_furniture_bed_iron5",
            "ghoulcraft_furniture_bed_iron6",
            "ghoulcraft_furniture_bed_iron7",
            "ghoulcraft_furniture_birch_fence_a02",
            "ghoulcraft_furniture_birch_fence_a03",
            "ghoulcraft_furniture_birch_fence_a04",
            "ghoulcraft_furniture_birch_fence_a05",
            "ghoulcraft_furniture_birch_fence_a08",
            "ghoulcraft_furniture_birch_fence_a09",
            "ghoulcraft_furniture_birch_fence_a10",
            "ghoulcraft_furniture_birch_fence_a11",
            "ghoulcraft_furniture_birch_fence_a12",
            "ghoulcraft_furniture_birch_fence_a13",
            "ghoulcraft_furniture_birch_fence_a14",
            "ghoulcraft_furniture_birdcage",
            "ghoulcraft_furniture_bohopillow_blue",
            "ghoulcraft_furniture_bohopillow_green",
            "ghoulcraft_furniture_bohopillow_pink",
            "ghoulcraft_furniture_bohopillow_purple",
            "ghoulcraft_furniture_bohopillow_red",
            "ghoulcraft_furniture_bohopillow_wicker",
            "ghoulcraft_furniture_bunkbed_acacia",
            "ghoulcraft_furniture_bunkbed_birch",
            "ghoulcraft_furniture_bunkbed_dark",
            "ghoulcraft_furniture_bunkbed_jungle",
            "ghoulcraft_furniture_bunkbed_oak",
            "ghoulcraft_furniture_bunkbed_spruce",
            "ghoulcraft_furniture_bunkmatch_acacia",
            "ghoulcraft_furniture_bunkmatch_birch",
            "ghoulcraft_furniture_bunkmatch_dark",
            "ghoulcraft_furniture_bunkmatch_jungle",
            "ghoulcraft_furniture_bunkmatch_oak",
            "ghoulcraft_furniture_bunkmatch_spruce",
            "ghoulcraft_furniture_canmatch_acacia_black",
            "ghoulcraft_furniture_canmatch_acacia_blue",
            "ghoulcraft_furniture_canmatch_acacia_brown",
            "ghoulcraft_furniture_canmatch_acacia_cyan",
            "ghoulcraft_furniture_canmatch_acacia_gray",
            "ghoulcraft_furniture_canmatch_acacia_green",
            "ghoulcraft_furniture_canmatch_acacia_lblue",
            "ghoulcraft_furniture_canmatch_acacia_lgray",
            "ghoulcraft_furniture_canmatch_acacia_lime",
            "ghoulcraft_furniture_canmatch_acacia_magenta",
            "ghoulcraft_furniture_canmatch_acacia_orange",
            "ghoulcraft_furniture_canmatch_acacia_pink",
            "ghoulcraft_furniture_canmatch_acacia_purple",
            "ghoulcraft_furniture_canmatch_acacia_red",
            "ghoulcraft_furniture_canmatch_acacia_white",
            "ghoulcraft_furniture_canmatch_acacia_yellow",
            "ghoulcraft_furniture_canmatch_birch_black",
            "ghoulcraft_furniture_canmatch_birch_blue",
            "ghoulcraft_furniture_canmatch_birch_brown",
            "ghoulcraft_furniture_canmatch_birch_cyan",
            "ghoulcraft_furniture_canmatch_birch_gray",
            "ghoulcraft_furniture_canmatch_birch_green",
            "ghoulcraft_furniture_canmatch_birch_lblue",
            "ghoulcraft_furniture_canmatch_birch_lgray",
            "ghoulcraft_furniture_canmatch_birch_lime",
            "ghoulcraft_furniture_canmatch_birch_magenta",
            "ghoulcraft_furniture_canmatch_birch_orange",
            "ghoulcraft_furniture_canmatch_birch_pink",
            "ghoulcraft_furniture_canmatch_birch_purple",
            "ghoulcraft_furniture_canmatch_birch_red",
            "ghoulcraft_furniture_canmatch_birch_white",
            "ghoulcraft_furniture_canmatch_birch_yellow",
            "ghoulcraft_furniture_canmatch_dark_black",
            "ghoulcraft_furniture_canmatch_dark_blue",
            "ghoulcraft_furniture_canmatch_dark_brown",
            "ghoulcraft_furniture_canmatch_dark_cyan",
            "ghoulcraft_furniture_canmatch_dark_gray",
            "ghoulcraft_furniture_canmatch_dark_green",
            "ghoulcraft_furniture_canmatch_dark_lblue",
            "ghoulcraft_furniture_canmatch_dark_lgray",
            "ghoulcraft_furniture_canmatch_dark_lime",
            "ghoulcraft_furniture_canmatch_dark_magenta",
            "ghoulcraft_furniture_canmatch_dark_orange",
            "ghoulcraft_furniture_canmatch_dark_pink",
            "ghoulcraft_furniture_canmatch_dark_purple",
            "ghoulcraft_furniture_canmatch_dark_red",
            "ghoulcraft_furniture_canmatch_dark_white",
            "ghoulcraft_furniture_canmatch_dark_yellow",
            "ghoulcraft_furniture_canmatch_jungle_black",
            "ghoulcraft_furniture_canmatch_jungle_blue",
            "ghoulcraft_furniture_canmatch_jungle_brown",
            "ghoulcraft_furniture_canmatch_jungle_cyan",
            "ghoulcraft_furniture_canmatch_jungle_gray",
            "ghoulcraft_furniture_canmatch_jungle_green",
            "ghoulcraft_furniture_canmatch_jungle_lblue",
            "ghoulcraft_furniture_canmatch_jungle_lgray",
            "ghoulcraft_furniture_canmatch_jungle_lime",
            "ghoulcraft_furniture_canmatch_jungle_magenta",
            "ghoulcraft_furniture_canmatch_jungle_orange",
            "ghoulcraft_furniture_canmatch_jungle_pink",
            "ghoulcraft_furniture_canmatch_jungle_purple",
            "ghoulcraft_furniture_canmatch_jungle_red",
            "ghoulcraft_furniture_canmatch_jungle_white",
            "ghoulcraft_furniture_canmatch_jungle_yellow",
            "ghoulcraft_furniture_canmatch_oak_black",
            "ghoulcraft_furniture_canmatch_oak_blue",
            "ghoulcraft_furniture_canmatch_oak_brown",
            "ghoulcraft_furniture_canmatch_oak_cyan",
            "ghoulcraft_furniture_canmatch_oak_gray",
            "ghoulcraft_furniture_canmatch_oak_green",
            "ghoulcraft_furniture_canmatch_oak_lblue",
            "ghoulcraft_furniture_canmatch_oak_lgray",
            "ghoulcraft_furniture_canmatch_oak_lime",
            "ghoulcraft_furniture_canmatch_oak_magenta",
            "ghoulcraft_furniture_canmatch_oak_orange",
            "ghoulcraft_furniture_canmatch_oak_pink",
            "ghoulcraft_furniture_canmatch_oak_purple",
            "ghoulcraft_furniture_canmatch_oak_red",
            "ghoulcraft_furniture_canmatch_oak_white",
            "ghoulcraft_furniture_canmatch_oak_yellow",
            "ghoulcraft_furniture_canmatch_spruce_black",
            "ghoulcraft_furniture_canmatch_spruce_blue",
            "ghoulcraft_furniture_canmatch_spruce_brown",
            "ghoulcraft_furniture_canmatch_spruce_cyan",
            "ghoulcraft_furniture_canmatch_spruce_gray",
            "ghoulcraft_furniture_canmatch_spruce_green",
            "ghoulcraft_furniture_canmatch_spruce_lblue",
            "ghoulcraft_furniture_canmatch_spruce_lgray",
            "ghoulcraft_furniture_canmatch_spruce_lime",
            "ghoulcraft_furniture_canmatch_spruce_magenta",
            "ghoulcraft_furniture_canmatch_spruce_orange",
            "ghoulcraft_furniture_canmatch_spruce_pink",
            "ghoulcraft_furniture_canmatch_spruce_purple",
            "ghoulcraft_furniture_canmatch_spruce_red",
            "ghoulcraft_furniture_canmatch_spruce_white",
            "ghoulcraft_furniture_canmatch_spruce_yellow",
            "ghoulcraft_furniture_canopy_acacia_black",
            "ghoulcraft_furniture_canopy_acacia_blue",
            "ghoulcraft_furniture_canopy_acacia_brown",
            "ghoulcraft_furniture_canopy_acacia_cyan",
            "ghoulcraft_furniture_canopy_acacia_gray",
            "ghoulcraft_furniture_canopy_acacia_green",
            "ghoulcraft_furniture_canopy_acacia_lblue",
            "ghoulcraft_furniture_canopy_acacia_lgray",
            "ghoulcraft_furniture_canopy_acacia_lime",
            "ghoulcraft_furniture_canopy_acacia_magenta",
            "ghoulcraft_furniture_canopy_acacia_orange",
            "ghoulcraft_furniture_canopy_acacia_pink",
            "ghoulcraft_furniture_canopy_acacia_purple",
            "ghoulcraft_furniture_canopy_acacia_red",
            "ghoulcraft_furniture_canopy_acacia_white",
            "ghoulcraft_furniture_canopy_acacia_yellow",
            "ghoulcraft_furniture_canopy_birch_black",
            "ghoulcraft_furniture_canopy_birch_blue",
            "ghoulcraft_furniture_canopy_birch_brown",
            "ghoulcraft_furniture_canopy_birch_cyan",
            "ghoulcraft_furniture_canopy_birch_gray",
            "ghoulcraft_furniture_canopy_birch_green",
            "ghoulcraft_furniture_canopy_birch_lblue",
            "ghoulcraft_furniture_canopy_birch_lgray",
            "ghoulcraft_furniture_canopy_birch_lime",
            "ghoulcraft_furniture_canopy_birch_magenta",
            "ghoulcraft_furniture_canopy_birch_orange",
            "ghoulcraft_furniture_canopy_birch_pink",
            "ghoulcraft_furniture_canopy_birch_purple",
            "ghoulcraft_furniture_canopy_birch_red",
            "ghoulcraft_furniture_canopy_birch_white",
            "ghoulcraft_furniture_canopy_birch_yellow",
            "ghoulcraft_furniture_canopy_dark_black",
            "ghoulcraft_furniture_canopy_dark_blue",
            "ghoulcraft_furniture_canopy_dark_brown",
            "ghoulcraft_furniture_canopy_dark_gray",
            "ghoulcraft_furniture_canopy_dark_green",
            "ghoulcraft_furniture_canopy_dark_lblue",
            "ghoulcraft_furniture_canopy_dark_lgray",
            "ghoulcraft_furniture_canopy_dark_lime",
            "ghoulcraft_furniture_canopy_dark_magenta",
            "ghoulcraft_furniture_canopy_dark_orange",
            "ghoulcraft_furniture_canopy_dark_pink",
            "ghoulcraft_furniture_canopy_dark_purple",
            "ghoulcraft_furniture_canopy_dark_red",
            "ghoulcraft_furniture_canopy_dark_white",
            "ghoulcraft_furniture_canopy_dark_yellow",
            "ghoulcraft_furniture_canopy_junge_lime",
            "ghoulcraft_furniture_canopy_junge_purple",
            "ghoulcraft_furniture_canopy_jungle_black",
            "ghoulcraft_furniture_canopy_jungle_blue",
            "ghoulcraft_furniture_canopy_jungle_brown",
            "ghoulcraft_furniture_canopy_jungle_cyan",
            "ghoulcraft_furniture_canopy_jungle_gray",
            "ghoulcraft_furniture_canopy_jungle_green",
            "ghoulcraft_furniture_canopy_jungle_lblue",
            "ghoulcraft_furniture_canopy_jungle_lgray",
            "ghoulcraft_furniture_canopy_jungle_lime",
            "ghoulcraft_furniture_canopy_jungle_magenta",
            "ghoulcraft_furniture_canopy_jungle_orange",
            "ghoulcraft_furniture_canopy_jungle_pink",
            "ghoulcraft_furniture_canopy_jungle_purple",
            "ghoulcraft_furniture_canopy_jungle_red",
            "ghoulcraft_furniture_canopy_jungle_white",
            "ghoulcraft_furniture_canopy_jungle_yellow",
            "ghoulcraft_furniture_canopy_oak_black",
            "ghoulcraft_furniture_canopy_oak_blue",
            "ghoulcraft_furniture_canopy_oak_brown",
            "ghoulcraft_furniture_canopy_oak_cyan",
            "ghoulcraft_furniture_canopy_oak_gray",
            "ghoulcraft_furniture_canopy_oak_green",
            "ghoulcraft_furniture_canopy_oak_lblue",
            "ghoulcraft_furniture_canopy_oak_lgray",
            "ghoulcraft_furniture_canopy_oak_lime",
            "ghoulcraft_furniture_canopy_oak_magenta",
            "ghoulcraft_furniture_canopy_oak_orange",
            "ghoulcraft_furniture_canopy_oak_pink",
            "ghoulcraft_furniture_canopy_oak_purple",
            "ghoulcraft_furniture_canopy_oak_red",
            "ghoulcraft_furniture_canopy_oak_white",
            "ghoulcraft_furniture_canopy_oak_yellow",
            "ghoulcraft_furniture_canopy_spruce_black",
            "ghoulcraft_furniture_canopy_spruce_blue",
            "ghoulcraft_furniture_canopy_spruce_brown",
            "ghoulcraft_furniture_canopy_spruce_cyan",
            "ghoulcraft_furniture_canopy_spruce_gray",
            "ghoulcraft_furniture_canopy_spruce_green",
            "ghoulcraft_furniture_canopy_spruce_lblue",
            "ghoulcraft_furniture_canopy_spruce_lgray",
            "ghoulcraft_furniture_canopy_spruce_lime",
            "ghoulcraft_furniture_canopy_spruce_magenta",
            "ghoulcraft_furniture_canopy_spruce_orange",
            "ghoulcraft_furniture_canopy_spruce_pink",
            "ghoulcraft_furniture_canopy_spruce_purple",
            "ghoulcraft_furniture_canopy_spruce_red",
            "ghoulcraft_furniture_canopy_spruce_white",
            "ghoulcraft_furniture_canopy_spruce_yellow",
            "ghoulcraft_furniture_chair1acacia",
            "ghoulcraft_furniture_chair1birch",
            "ghoulcraft_furniture_chair1darkoak",
            "ghoulcraft_furniture_chair1jungle",
            "ghoulcraft_furniture_chair1oak",
            "ghoulcraft_furniture_chair1spruce",
            "ghoulcraft_furniture_chair2acacia",
            "ghoulcraft_furniture_chair2birch",
            "ghoulcraft_furniture_chair2darkoak",
            "ghoulcraft_furniture_chair2jungle",
            "ghoulcraft_furniture_chair2oak",
            "ghoulcraft_furniture_chair2spruce",
            "ghoulcraft_furniture_chair3acacia",
            "ghoulcraft_furniture_chair3birch",
            "ghoulcraft_furniture_chair3darkoak",
            "ghoulcraft_furniture_chair3jungle",
            "ghoulcraft_furniture_chair3oak",
            "ghoulcraft_furniture_chair3spruce",
            "ghoulcraft_furniture_chair4acacia",
            "ghoulcraft_furniture_chair4birch",
            "ghoulcraft_furniture_chair4darkoak",
            "ghoulcraft_furniture_chair4jungle",
            "ghoulcraft_furniture_chair4oak",
            "ghoulcraft_furniture_chair4spruce",
            "ghoulcraft_furniture_chair4white",
            "ghoulcraft_furniture_clothesline1",
            "ghoulcraft_furniture_clothesline2",
            "ghoulcraft_furniture_clothesline3",
            "ghoulcraft_furniture_clothesline4",
            "ghoulcraft_furniture_crib_lblue",
            "ghoulcraft_furniture_crib_lgray",
            "ghoulcraft_furniture_crib_pink",
            "ghoulcraft_furniture_crib_yellow",
            "ghoulcraft_furniture_dark_oak_fence_a02",
            "ghoulcraft_furniture_dark_oak_fence_a03",
            "ghoulcraft_furniture_dark_oak_fence_a04",
            "ghoulcraft_furniture_dark_oak_fence_a05",
            "ghoulcraft_furniture_dark_oak_fence_a06",
            "ghoulcraft_furniture_dark_oak_fence_a07",
            "ghoulcraft_furniture_dark_oak_fence_a08",
            "ghoulcraft_furniture_dark_oak_fence_a09",
            "ghoulcraft_furniture_dark_oak_fence_a10",
            "ghoulcraft_furniture_dark_oak_fence_a11",
            "ghoulcraft_furniture_darkoak_fence_a12",
            "ghoulcraft_furniture_darkoak_fence_a13",
            "ghoulcraft_furniture_darkoak_fence_a14",
            "ghoulcraft_furniture_directorchair_black",
            "ghoulcraft_furniture_directorchair_blue",
            "ghoulcraft_furniture_directorchair_red",
            "ghoulcraft_furniture_drawers_acacia",
            "ghoulcraft_furniture_drawers_birch",
            "ghoulcraft_furniture_drawers_dark",
            "ghoulcraft_furniture_drawers_jungle",
            "ghoulcraft_furniture_drawers_oak",
            "ghoulcraft_furniture_drawers_spruce",
            "ghoulcraft_furniture_dresser_acacia",
            "ghoulcraft_furniture_dresser_birch",
            "ghoulcraft_furniture_dresser_dark",
            "ghoulcraft_furniture_dresser_jungle",
            "ghoulcraft_furniture_dresser_oak",
            "ghoulcraft_furniture_dresser_spruce",
            "ghoulcraft_furniture_easel_acacia",
            "ghoulcraft_furniture_easel_birch",
            "ghoulcraft_furniture_easel_dark",
            "ghoulcraft_furniture_easel_jungle",
            "ghoulcraft_furniture_easel_oak",
            "ghoulcraft_furniture_easel_spruce",
            "ghoulcraft_furniture_faerielights",
            "ghoulcraft_furniture_fireplace_dark_plain",
            "ghoulcraft_furniture_fireplace_white_plain",
            "ghoulcraft_furniture_fp_brown_plain",
            "ghoulcraft_furniture_gamerchair_blue",
            "ghoulcraft_furniture_gamerchair_green",
            "ghoulcraft_furniture_gamerchair_red",
            "ghoulcraft_furniture_gamerchair_white",
            "ghoulcraft_furniture_grandclock",
            "ghoulcraft_furniture_hammock_blue",
            "ghoulcraft_furniture_hammock_white",
            "ghoulcraft_furniture_ikeashelf_birch",
            "ghoulcraft_furniture_ikeashelf_dark",
            "ghoulcraft_furniture_ikeashelf_oak",
            "ghoulcraft_furniture_ikeashelf_spruce",
            "ghoulcraft_furniture_ironfoot",
            "ghoulcraft_furniture_jungle_fence_a02",
            "ghoulcraft_furniture_jungle_fence_a03",
            "ghoulcraft_furniture_jungle_fence_a06",
            "ghoulcraft_furniture_jungle_fence_a07",
            "ghoulcraft_furniture_jungle_fence_a08",
            "ghoulcraft_furniture_jungle_fence_a09",
            "ghoulcraft_furniture_jungle_fence_a10",
            "ghoulcraft_furniture_jungle_fence_a11",
            "ghoulcraft_furniture_jungle_fence_a12",
            "ghoulcraft_furniture_jungle_fence_a13",
            "ghoulcraft_furniture_jungle_fence_a14",
            "ghoulcraft_furniture_logbed_acacia",
            "ghoulcraft_furniture_logbed_birch",
            "ghoulcraft_furniture_logbed_dark",
            "ghoulcraft_furniture_logbed_jungle",
            "ghoulcraft_furniture_logbed_oak",
            "ghoulcraft_furniture_logbed_spruce",
            "ghoulcraft_furniture_loungechair1blue",
            "ghoulcraft_furniture_loungechair1white",
            "ghoulcraft_furniture_oak_fence_a02",
            "ghoulcraft_furniture_oak_fence_a03",
            "ghoulcraft_furniture_oak_fence_a04",
            "ghoulcraft_furniture_oak_fence_a05",
            "ghoulcraft_furniture_oak_fence_a06",
            "ghoulcraft_furniture_oak_fence_a07",
            "ghoulcraft_furniture_oak_fence_a08",
            "ghoulcraft_furniture_oak_fence_a09",
            "ghoulcraft_furniture_oak_fence_a12",
            "ghoulcraft_furniture_oak_fence_a13",
            "ghoulcraft_furniture_oak_fence_a14",
            "ghoulcraft_furniture_paint",
            "ghoulcraft_furniture_sofa_corner_black1",
            "ghoulcraft_furniture_sofa_corner_black2",
            "ghoulcraft_furniture_sofa_corner_black3",
            "ghoulcraft_furniture_sofa_corner_black4",
            "ghoulcraft_furniture_sofa_corner_black5",
            "ghoulcraft_furniture_sofa_corner_black6",
            "ghoulcraft_furniture_sofa_corner_blue1",
            "ghoulcraft_furniture_sofa_corner_blue2",
            "ghoulcraft_furniture_sofa_corner_blue3",
            "ghoulcraft_furniture_sofa_corner_blue4",
            "ghoulcraft_furniture_sofa_corner_blue5",
            "ghoulcraft_furniture_sofa_corner_blue6",
            "ghoulcraft_furniture_sofa_corner_brown1",
            "ghoulcraft_furniture_sofa_corner_brown2",
            "ghoulcraft_furniture_sofa_corner_brown3",
            "ghoulcraft_furniture_sofa_corner_brown4",
            "ghoulcraft_furniture_sofa_corner_brown5",
            "ghoulcraft_furniture_sofa_corner_brown6",
            "ghoulcraft_furniture_sofa_corner_cyan1",
            "ghoulcraft_furniture_sofa_corner_cyan2",
            "ghoulcraft_furniture_sofa_corner_cyan3",
            "ghoulcraft_furniture_sofa_corner_cyan4",
            "ghoulcraft_furniture_sofa_corner_cyan5",
            "ghoulcraft_furniture_sofa_corner_cyan6",
            "ghoulcraft_furniture_sofa_corner_gray1",
            "ghoulcraft_furniture_sofa_corner_gray2",
            "ghoulcraft_furniture_sofa_corner_gray3",
            "ghoulcraft_furniture_sofa_corner_gray4",
            "ghoulcraft_furniture_sofa_corner_gray5",
            "ghoulcraft_furniture_sofa_corner_gray6",
            "ghoulcraft_furniture_sofa_corner_green1",
            "ghoulcraft_furniture_sofa_corner_green2",
            "ghoulcraft_furniture_sofa_corner_green3",
            "ghoulcraft_furniture_sofa_corner_green4",
            "ghoulcraft_furniture_sofa_corner_green5",
            "ghoulcraft_furniture_sofa_corner_green6",
            "ghoulcraft_furniture_sofa_corner_lblue1",
            "ghoulcraft_furniture_sofa_corner_lblue2",
            "ghoulcraft_furniture_sofa_corner_lblue3",
            "ghoulcraft_furniture_sofa_corner_lblue4",
            "ghoulcraft_furniture_sofa_corner_lblue5",
            "ghoulcraft_furniture_sofa_corner_lblue6",
            "ghoulcraft_furniture_sofa_corner_lgray1",
            "ghoulcraft_furniture_sofa_corner_lgray2",
            "ghoulcraft_furniture_sofa_corner_lgray3",
            "ghoulcraft_furniture_sofa_corner_lgray4",
            "ghoulcraft_furniture_sofa_corner_lgray5",
            "ghoulcraft_furniture_sofa_corner_lgray6",
            "ghoulcraft_furniture_sofa_corner_lime1",
            "ghoulcraft_furniture_sofa_corner_lime2",
            "ghoulcraft_furniture_sofa_corner_lime3",
            "ghoulcraft_furniture_sofa_corner_lime4",
            "ghoulcraft_furniture_sofa_corner_lime5",
            "ghoulcraft_furniture_sofa_corner_lime6",
            "ghoulcraft_furniture_sofa_corner_magenta1",
            "ghoulcraft_furniture_sofa_corner_magenta2",
            "ghoulcraft_furniture_sofa_corner_magenta3",
            "ghoulcraft_furniture_sofa_corner_magenta4",
            "ghoulcraft_furniture_sofa_corner_magenta5",
            "ghoulcraft_furniture_sofa_corner_magenta6",
            "ghoulcraft_furniture_sofa_corner_orange1",
            "ghoulcraft_furniture_sofa_corner_orange2",
            "ghoulcraft_furniture_sofa_corner_orange3",
            "ghoulcraft_furniture_sofa_corner_orange4",
            "ghoulcraft_furniture_sofa_corner_orange5",
            "ghoulcraft_furniture_sofa_corner_orange6",
            "ghoulcraft_furniture_sofa_corner_pink1",
            "ghoulcraft_furniture_sofa_corner_pink2",
            "ghoulcraft_furniture_sofa_corner_pink3",
            "ghoulcraft_furniture_sofa_corner_pink4",
            "ghoulcraft_furniture_sofa_corner_pink5",
            "ghoulcraft_furniture_sofa_corner_pink6",
            "ghoulcraft_furniture_sofa_corner_purple1",
            "ghoulcraft_furniture_sofa_corner_purple2",
            "ghoulcraft_furniture_sofa_corner_purple3",
            "ghoulcraft_furniture_sofa_corner_purple4",
            "ghoulcraft_furniture_sofa_corner_purple5",
            "ghoulcraft_furniture_sofa_corner_purple6",
            "ghoulcraft_furniture_sofa_corner_red1",
            "ghoulcraft_furniture_sofa_corner_red2",
            "ghoulcraft_furniture_sofa_corner_red3",
            "ghoulcraft_furniture_sofa_corner_red4",
            "ghoulcraft_furniture_sofa_corner_red5",
            "ghoulcraft_furniture_sofa_corner_red6",
            "ghoulcraft_furniture_sofa_corner_white1",
            "ghoulcraft_furniture_sofa_corner_white2",
            "ghoulcraft_furniture_sofa_corner_white3",
            "ghoulcraft_furniture_sofa_corner_white4",
            "ghoulcraft_furniture_sofa_corner_white5",
            "ghoulcraft_furniture_sofa_corner_white6",
            "ghoulcraft_furniture_sofa_corner_yellow1",
            "ghoulcraft_furniture_sofa_corner_yellow2",
            "ghoulcraft_furniture_sofa_corner_yellow3",
            "ghoulcraft_furniture_sofa_corner_yellow4",
            "ghoulcraft_furniture_sofa_corner_yellow5",
            "ghoulcraft_furniture_sofa_corner_yellow6",
            "ghoulcraft_furniture_sofa_left_black1",
            "ghoulcraft_furniture_sofa_left_black2",
            "ghoulcraft_furniture_sofa_left_black3",
            "ghoulcraft_furniture_sofa_left_black4",
            "ghoulcraft_furniture_sofa_left_black5",
            "ghoulcraft_furniture_sofa_left_black6",
            "ghoulcraft_furniture_sofa_left_blue1",
            "ghoulcraft_furniture_sofa_left_blue2",
            "ghoulcraft_furniture_sofa_left_blue3",
            "ghoulcraft_furniture_sofa_left_blue4",
            "ghoulcraft_furniture_sofa_left_blue5",
            "ghoulcraft_furniture_sofa_left_blue6",
            "ghoulcraft_furniture_sofa_left_brown1",
            "ghoulcraft_furniture_sofa_left_brown2",
            "ghoulcraft_furniture_sofa_left_brown3",
            "ghoulcraft_furniture_sofa_left_brown4",
            "ghoulcraft_furniture_sofa_left_brown5",
            "ghoulcraft_furniture_sofa_left_brown6",
            "ghoulcraft_furniture_sofa_left_cyan1",
            "ghoulcraft_furniture_sofa_left_cyan2",
            "ghoulcraft_furniture_sofa_left_cyan3",
            "ghoulcraft_furniture_sofa_left_cyan4",
            "ghoulcraft_furniture_sofa_left_cyan5",
            "ghoulcraft_furniture_sofa_left_cyan6",
            "ghoulcraft_furniture_sofa_left_gray1",
            "ghoulcraft_furniture_sofa_left_gray2",
            "ghoulcraft_furniture_sofa_left_gray3",
            "ghoulcraft_furniture_sofa_left_gray4",
            "ghoulcraft_furniture_sofa_left_gray5",
            "ghoulcraft_furniture_sofa_left_gray6",
            "ghoulcraft_furniture_sofa_left_green1",
            "ghoulcraft_furniture_sofa_left_green2",
            "ghoulcraft_furniture_sofa_left_green3",
            "ghoulcraft_furniture_sofa_left_green4",
            "ghoulcraft_furniture_sofa_left_green5",
            "ghoulcraft_furniture_sofa_left_green6",
            "ghoulcraft_furniture_sofa_left_lblue1",
            "ghoulcraft_furniture_sofa_left_lblue2",
            "ghoulcraft_furniture_sofa_left_lblue3",
            "ghoulcraft_furniture_sofa_left_lblue4",
            "ghoulcraft_furniture_sofa_left_lblue5",
            "ghoulcraft_furniture_sofa_left_lblue6",
            "ghoulcraft_furniture_sofa_left_lgray1",
            "ghoulcraft_furniture_sofa_left_lgray2",
            "ghoulcraft_furniture_sofa_left_lgray3",
            "ghoulcraft_furniture_sofa_left_lgray4",
            "ghoulcraft_furniture_sofa_left_lgray5",
            "ghoulcraft_furniture_sofa_left_lgray6",
            "ghoulcraft_furniture_sofa_left_lime1",
            "ghoulcraft_furniture_sofa_left_lime2",
            "ghoulcraft_furniture_sofa_left_lime3",
            "ghoulcraft_furniture_sofa_left_lime4",
            "ghoulcraft_furniture_sofa_left_lime5",
            "ghoulcraft_furniture_sofa_left_lime6",
            "ghoulcraft_furniture_sofa_left_magenta1",
            "ghoulcraft_furniture_sofa_left_magenta2",
            "ghoulcraft_furniture_sofa_left_magenta3",
            "ghoulcraft_furniture_sofa_left_magenta4",
            "ghoulcraft_furniture_sofa_left_magenta5",
            "ghoulcraft_furniture_sofa_left_magenta6",
            "ghoulcraft_furniture_sofa_left_orange1",
            "ghoulcraft_furniture_sofa_left_orange2",
            "ghoulcraft_furniture_sofa_left_orange3",
            "ghoulcraft_furniture_sofa_left_orange4",
            "ghoulcraft_furniture_sofa_left_orange5",
            "ghoulcraft_furniture_sofa_left_orange6",
            "ghoulcraft_furniture_sofa_left_pink1",
            "ghoulcraft_furniture_sofa_left_pink2",
            "ghoulcraft_furniture_sofa_left_pink3",
            "ghoulcraft_furniture_sofa_left_pink4",
            "ghoulcraft_furniture_sofa_left_pink5",
            "ghoulcraft_furniture_sofa_left_pink6",
            "ghoulcraft_furniture_sofa_left_purple1",
            "ghoulcraft_furniture_sofa_left_purple2",
            "ghoulcraft_furniture_sofa_left_purple3",
            "ghoulcraft_furniture_sofa_left_purple4",
            "ghoulcraft_furniture_sofa_left_purple5",
            "ghoulcraft_furniture_sofa_left_purple6",
            "ghoulcraft_furniture_sofa_left_red1",
            "ghoulcraft_furniture_sofa_left_red2",
            "ghoulcraft_furniture_sofa_left_red3",
            "ghoulcraft_furniture_sofa_left_red4",
            "ghoulcraft_furniture_sofa_left_red5",
            "ghoulcraft_furniture_sofa_left_red6",
            "ghoulcraft_furniture_sofa_left_white1",
            "ghoulcraft_furniture_sofa_left_white2",
            "ghoulcraft_furniture_sofa_left_white3",
            "ghoulcraft_furniture_sofa_left_white4",
            "ghoulcraft_furniture_sofa_left_white5",
            "ghoulcraft_furniture_sofa_left_white6",
            "ghoulcraft_furniture_sofa_left_yellow1",
            "ghoulcraft_furniture_sofa_left_yellow2",
            "ghoulcraft_furniture_sofa_left_yellow3",
            "ghoulcraft_furniture_sofa_left_yellow4",
            "ghoulcraft_furniture_sofa_left_yellow5",
            "ghoulcraft_furniture_sofa_left_yellow6",
            "ghoulcraft_furniture_sofa_mid_black1",
            "ghoulcraft_furniture_sofa_mid_black2",
            "ghoulcraft_furniture_sofa_mid_black3",
            "ghoulcraft_furniture_sofa_mid_black4",
            "ghoulcraft_furniture_sofa_mid_black5",
            "ghoulcraft_furniture_sofa_mid_black6",
            "ghoulcraft_furniture_sofa_mid_blue1",
            "ghoulcraft_furniture_sofa_mid_blue2",
            "ghoulcraft_furniture_sofa_mid_blue3",
            "ghoulcraft_furniture_sofa_mid_blue4",
            "ghoulcraft_furniture_sofa_mid_blue5",
            "ghoulcraft_furniture_sofa_mid_blue6",
            "ghoulcraft_furniture_sofa_mid_brown1",
            "ghoulcraft_furniture_sofa_mid_brown2",
            "ghoulcraft_furniture_sofa_mid_brown3",
            "ghoulcraft_furniture_sofa_mid_brown4",
            "ghoulcraft_furniture_sofa_mid_brown5",
            "ghoulcraft_furniture_sofa_mid_brown6",
            "ghoulcraft_furniture_sofa_mid_cyan1",
            "ghoulcraft_furniture_sofa_mid_cyan2",
            "ghoulcraft_furniture_sofa_mid_cyan3",
            "ghoulcraft_furniture_sofa_mid_cyan4",
            "ghoulcraft_furniture_sofa_mid_cyan5",
            "ghoulcraft_furniture_sofa_mid_cyan6",
            "ghoulcraft_furniture_sofa_mid_gray1",
            "ghoulcraft_furniture_sofa_mid_gray2",
            "ghoulcraft_furniture_sofa_mid_gray3",
            "ghoulcraft_furniture_sofa_mid_gray4",
            "ghoulcraft_furniture_sofa_mid_gray5",
            "ghoulcraft_furniture_sofa_mid_gray6",
            "ghoulcraft_furniture_sofa_mid_green1",
            "ghoulcraft_furniture_sofa_mid_green2",
            "ghoulcraft_furniture_sofa_mid_green3",
            "ghoulcraft_furniture_sofa_mid_green4",
            "ghoulcraft_furniture_sofa_mid_green5",
            "ghoulcraft_furniture_sofa_mid_green6",
            "ghoulcraft_furniture_sofa_mid_lblue1",
            "ghoulcraft_furniture_sofa_mid_lblue2",
            "ghoulcraft_furniture_sofa_mid_lblue3",
            "ghoulcraft_furniture_sofa_mid_lblue4",
            "ghoulcraft_furniture_sofa_mid_lblue5",
            "ghoulcraft_furniture_sofa_mid_lblue6",
            "ghoulcraft_furniture_sofa_mid_lgray1",
            "ghoulcraft_furniture_sofa_mid_lgray2",
            "ghoulcraft_furniture_sofa_mid_lgray3",
            "ghoulcraft_furniture_sofa_mid_lgray4",
            "ghoulcraft_furniture_sofa_mid_lgray5",
            "ghoulcraft_furniture_sofa_mid_lgray6",
            "ghoulcraft_furniture_sofa_mid_lime1",
            "ghoulcraft_furniture_sofa_mid_lime2",
            "ghoulcraft_furniture_sofa_mid_lime3",
            "ghoulcraft_furniture_sofa_mid_lime4",
            "ghoulcraft_furniture_sofa_mid_lime5",
            "ghoulcraft_furniture_sofa_mid_lime6",
            "ghoulcraft_furniture_sofa_mid_magenta1",
            "ghoulcraft_furniture_sofa_mid_magenta2",
            "ghoulcraft_furniture_sofa_mid_magenta3",
            "ghoulcraft_furniture_sofa_mid_magenta4",
            "ghoulcraft_furniture_sofa_mid_magenta5",
            "ghoulcraft_furniture_sofa_mid_magenta6",
            "ghoulcraft_furniture_sofa_mid_orange1",
            "ghoulcraft_furniture_sofa_mid_orange2",
            "ghoulcraft_furniture_sofa_mid_orange3",
            "ghoulcraft_furniture_sofa_mid_orange4",
            "ghoulcraft_furniture_sofa_mid_orange5",
            "ghoulcraft_furniture_sofa_mid_orange6",
            "ghoulcraft_furniture_sofa_mid_pink1",
            "ghoulcraft_furniture_sofa_mid_pink2",
            "ghoulcraft_furniture_sofa_mid_pink3",
            "ghoulcraft_furniture_sofa_mid_pink4",
            "ghoulcraft_furniture_sofa_mid_pink5",
            "ghoulcraft_furniture_sofa_mid_pink6",
            "ghoulcraft_furniture_sofa_mid_purple1",
            "ghoulcraft_furniture_sofa_mid_purple2",
            "ghoulcraft_furniture_sofa_mid_purple3",
            "ghoulcraft_furniture_sofa_mid_purple4",
            "ghoulcraft_furniture_sofa_mid_purple5",
            "ghoulcraft_furniture_sofa_mid_purple6",
            "ghoulcraft_furniture_sofa_mid_red1",
            "ghoulcraft_furniture_sofa_mid_red2",
            "ghoulcraft_furniture_sofa_mid_red3",
            "ghoulcraft_furniture_sofa_mid_red4",
            "ghoulcraft_furniture_sofa_mid_red5",
            "ghoulcraft_furniture_sofa_mid_red6",
            "ghoulcraft_furniture_sofa_mid_white1",
            "ghoulcraft_furniture_sofa_mid_white2",
            "ghoulcraft_furniture_sofa_mid_white3",
            "ghoulcraft_furniture_sofa_mid_white4",
            "ghoulcraft_furniture_sofa_mid_white5",
            "ghoulcraft_furniture_sofa_mid_white6",
            "ghoulcraft_furniture_sofa_mid_yellow1",
            "ghoulcraft_furniture_sofa_mid_yellow2",
            "ghoulcraft_furniture_sofa_mid_yellow3",
            "ghoulcraft_furniture_sofa_mid_yellow4",
            "ghoulcraft_furniture_sofa_mid_yellow5",
            "ghoulcraft_furniture_sofa_mid_yellow6",
            "ghoulcraft_furniture_sofa_right_black1",
            "ghoulcraft_furniture_sofa_right_black2",
            "ghoulcraft_furniture_sofa_right_black3",
            "ghoulcraft_furniture_sofa_right_black4",
            "ghoulcraft_furniture_sofa_right_black5",
            "ghoulcraft_furniture_sofa_right_black6",
            "ghoulcraft_furniture_sofa_right_blue1",
            "ghoulcraft_furniture_sofa_right_blue2",
            "ghoulcraft_furniture_sofa_right_blue3",
            "ghoulcraft_furniture_sofa_right_blue4",
            "ghoulcraft_furniture_sofa_right_blue5",
            "ghoulcraft_furniture_sofa_right_blue6",
            "ghoulcraft_furniture_sofa_right_brown1",
            "ghoulcraft_furniture_sofa_right_brown2",
            "ghoulcraft_furniture_sofa_right_brown3",
            "ghoulcraft_furniture_sofa_right_brown4",
            "ghoulcraft_furniture_sofa_right_brown5",
            "ghoulcraft_furniture_sofa_right_brown6",
            "ghoulcraft_furniture_sofa_right_cyan1",
            "ghoulcraft_furniture_sofa_right_cyan2",
            "ghoulcraft_furniture_sofa_right_cyan3",
            "ghoulcraft_furniture_sofa_right_cyan4",
            "ghoulcraft_furniture_sofa_right_cyan5",
            "ghoulcraft_furniture_sofa_right_cyan6",
            "ghoulcraft_furniture_sofa_right_gray1",
            "ghoulcraft_furniture_sofa_right_gray2",
            "ghoulcraft_furniture_sofa_right_gray3",
            "ghoulcraft_furniture_sofa_right_gray4",
            "ghoulcraft_furniture_sofa_right_gray5",
            "ghoulcraft_furniture_sofa_right_gray6",
            "ghoulcraft_furniture_sofa_right_green1",
            "ghoulcraft_furniture_sofa_right_green2",
            "ghoulcraft_furniture_sofa_right_green3",
            "ghoulcraft_furniture_sofa_right_green4",
            "ghoulcraft_furniture_sofa_right_green5",
            "ghoulcraft_furniture_sofa_right_green6",
            "ghoulcraft_furniture_sofa_right_lblue1",
            "ghoulcraft_furniture_sofa_right_lblue2",
            "ghoulcraft_furniture_sofa_right_lblue3",
            "ghoulcraft_furniture_sofa_right_lblue4",
            "ghoulcraft_furniture_sofa_right_lblue5",
            "ghoulcraft_furniture_sofa_right_lblue6",
            "ghoulcraft_furniture_sofa_right_lgray1",
            "ghoulcraft_furniture_sofa_right_lgray2",
            "ghoulcraft_furniture_sofa_right_lgray3",
            "ghoulcraft_furniture_sofa_right_lgray4",
            "ghoulcraft_furniture_sofa_right_lgray5",
            "ghoulcraft_furniture_sofa_right_lgray6",
            "ghoulcraft_furniture_sofa_right_lime1",
            "ghoulcraft_furniture_sofa_right_lime2",
            "ghoulcraft_furniture_sofa_right_lime3",
            "ghoulcraft_furniture_sofa_right_lime4",
            "ghoulcraft_furniture_sofa_right_lime5",
            "ghoulcraft_furniture_sofa_right_lime6",
            "ghoulcraft_furniture_sofa_right_magenta1",
            "ghoulcraft_furniture_sofa_right_magenta2",
            "ghoulcraft_furniture_sofa_right_magenta3",
            "ghoulcraft_furniture_sofa_right_magenta4",
            "ghoulcraft_furniture_sofa_right_magenta5",
            "ghoulcraft_furniture_sofa_right_magenta6",
            "ghoulcraft_furniture_sofa_right_orange1",
            "ghoulcraft_furniture_sofa_right_orange2",
            "ghoulcraft_furniture_sofa_right_orange3",
            "ghoulcraft_furniture_sofa_right_orange4",
            "ghoulcraft_furniture_sofa_right_orange5",
            "ghoulcraft_furniture_sofa_right_orange6",
            "ghoulcraft_furniture_sofa_right_pink1",
            "ghoulcraft_furniture_sofa_right_pink2",
            "ghoulcraft_furniture_sofa_right_pink3",
            "ghoulcraft_furniture_sofa_right_pink4",
            "ghoulcraft_furniture_sofa_right_pink5",
            "ghoulcraft_furniture_sofa_right_pink6",
            "ghoulcraft_furniture_sofa_right_purple1",
            "ghoulcraft_furniture_sofa_right_purple2",
            "ghoulcraft_furniture_sofa_right_purple3",
            "ghoulcraft_furniture_sofa_right_purple4",
            "ghoulcraft_furniture_sofa_right_purple5",
            "ghoulcraft_furniture_sofa_right_purple6",
            "ghoulcraft_furniture_sofa_right_red1",
            "ghoulcraft_furniture_sofa_right_red2",
            "ghoulcraft_furniture_sofa_right_red3",
            "ghoulcraft_furniture_sofa_right_red4",
            "ghoulcraft_furniture_sofa_right_red5",
            "ghoulcraft_furniture_sofa_right_red6",
            "ghoulcraft_furniture_sofa_right_white1",
            "ghoulcraft_furniture_sofa_right_white2",
            "ghoulcraft_furniture_sofa_right_white3",
            "ghoulcraft_furniture_sofa_right_white4",
            "ghoulcraft_furniture_sofa_right_white5",
            "ghoulcraft_furniture_sofa_right_white6",
            "ghoulcraft_furniture_sofa_right_yellow1",
            "ghoulcraft_furniture_sofa_right_yellow2",
            "ghoulcraft_furniture_sofa_right_yellow3",
            "ghoulcraft_furniture_sofa_right_yellow4",
            "ghoulcraft_furniture_sofa_right_yellow5",
            "ghoulcraft_furniture_sofa_right_yellow6",
            "ghoulcraft_furniture_sofa_single_black1",
            "ghoulcraft_furniture_sofa_single_black2",
            "ghoulcraft_furniture_sofa_single_black3",
            "ghoulcraft_furniture_sofa_single_black4",
            "ghoulcraft_furniture_sofa_single_black5",
            "ghoulcraft_furniture_sofa_single_black6",
            "ghoulcraft_furniture_sofa_single_blue1",
            "ghoulcraft_furniture_sofa_single_blue2",
            "ghoulcraft_furniture_sofa_single_blue3",
            "ghoulcraft_furniture_sofa_single_blue4",
            "ghoulcraft_furniture_sofa_single_blue5",
            "ghoulcraft_furniture_sofa_single_blue6",
            "ghoulcraft_furniture_sofa_single_brown1",
            "ghoulcraft_furniture_sofa_single_brown2",
            "ghoulcraft_furniture_sofa_single_brown3",
            "ghoulcraft_furniture_sofa_single_brown4",
            "ghoulcraft_furniture_sofa_single_brown5",
            "ghoulcraft_furniture_sofa_single_brown6",
            "ghoulcraft_furniture_sofa_single_cyan1",
            "ghoulcraft_furniture_sofa_single_cyan2",
            "ghoulcraft_furniture_sofa_single_cyan3",
            "ghoulcraft_furniture_sofa_single_cyan4",
            "ghoulcraft_furniture_sofa_single_cyan5",
            "ghoulcraft_furniture_sofa_single_cyan6",
            "ghoulcraft_furniture_sofa_single_gray1",
            "ghoulcraft_furniture_sofa_single_gray2",
            "ghoulcraft_furniture_sofa_single_gray3",
            "ghoulcraft_furniture_sofa_single_gray4",
            "ghoulcraft_furniture_sofa_single_gray5",
            "ghoulcraft_furniture_sofa_single_gray6",
            "ghoulcraft_furniture_sofa_single_green1",
            "ghoulcraft_furniture_sofa_single_green2",
            "ghoulcraft_furniture_sofa_single_green3",
            "ghoulcraft_furniture_sofa_single_green4",
            "ghoulcraft_furniture_sofa_single_green5",
            "ghoulcraft_furniture_sofa_single_green6",
            "ghoulcraft_furniture_sofa_single_lblue1",
            "ghoulcraft_furniture_sofa_single_lblue2",
            "ghoulcraft_furniture_sofa_single_lblue3",
            "ghoulcraft_furniture_sofa_single_lblue4",
            "ghoulcraft_furniture_sofa_single_lblue5",
            "ghoulcraft_furniture_sofa_single_lblue6",
            "ghoulcraft_furniture_sofa_single_lgray1",
            "ghoulcraft_furniture_sofa_single_lgray2",
            "ghoulcraft_furniture_sofa_single_lgray3",
            "ghoulcraft_furniture_sofa_single_lgray4",
            "ghoulcraft_furniture_sofa_single_lgray5",
            "ghoulcraft_furniture_sofa_single_lgray6",
            "ghoulcraft_furniture_sofa_single_lime1",
            "ghoulcraft_furniture_sofa_single_lime2",
            "ghoulcraft_furniture_sofa_single_lime3",
            "ghoulcraft_furniture_sofa_single_lime4",
            "ghoulcraft_furniture_sofa_single_lime5",
            "ghoulcraft_furniture_sofa_single_lime6",
            "ghoulcraft_furniture_sofa_single_magenta1",
            "ghoulcraft_furniture_sofa_single_magenta2",
            "ghoulcraft_furniture_sofa_single_magenta3",
            "ghoulcraft_furniture_sofa_single_magenta4",
            "ghoulcraft_furniture_sofa_single_magenta5",
            "ghoulcraft_furniture_sofa_single_magenta6",
            "ghoulcraft_furniture_sofa_single_orange1",
            "ghoulcraft_furniture_sofa_single_orange2",
            "ghoulcraft_furniture_sofa_single_orange3",
            "ghoulcraft_furniture_sofa_single_orange4",
            "ghoulcraft_furniture_sofa_single_orange5",
            "ghoulcraft_furniture_sofa_single_orange6",
            "ghoulcraft_furniture_sofa_single_pink1",
            "ghoulcraft_furniture_sofa_single_pink2",
            "ghoulcraft_furniture_sofa_single_pink3",
            "ghoulcraft_furniture_sofa_single_pink4",
            "ghoulcraft_furniture_sofa_single_pink5",
            "ghoulcraft_furniture_sofa_single_pink6",
            "ghoulcraft_furniture_sofa_single_purple1",
            "ghoulcraft_furniture_sofa_single_purple2",
            "ghoulcraft_furniture_sofa_single_purple3",
            "ghoulcraft_furniture_sofa_single_purple4",
            "ghoulcraft_furniture_sofa_single_purple5",
            "ghoulcraft_furniture_sofa_single_purple6",
            "ghoulcraft_furniture_sofa_single_red1",
            "ghoulcraft_furniture_sofa_single_red2",
            "ghoulcraft_furniture_sofa_single_red3",
            "ghoulcraft_furniture_sofa_single_red4",
            "ghoulcraft_furniture_sofa_single_red5",
            "ghoulcraft_furniture_sofa_single_red6",
            "ghoulcraft_furniture_sofa_single_white1",
            "ghoulcraft_furniture_sofa_single_white2",
            "ghoulcraft_furniture_sofa_single_white3",
            "ghoulcraft_furniture_sofa_single_white4",
            "ghoulcraft_furniture_sofa_single_white5",
            "ghoulcraft_furniture_sofa_single_white6",
            "ghoulcraft_furniture_sofa_single_yellow1",
            "ghoulcraft_furniture_sofa_single_yellow2",
            "ghoulcraft_furniture_sofa_single_yellow3",
            "ghoulcraft_furniture_sofa_single_yellow4",
            "ghoulcraft_furniture_sofa_single_yellow5",
            "ghoulcraft_furniture_sofa_single_yellow6",
            "ghoulcraft_furniture_spruce_fence_a02",
            "ghoulcraft_furniture_spruce_fence_a03",
            "ghoulcraft_furniture_spruce_fence_a04",
            "ghoulcraft_furniture_spruce_fence_a05",
            "ghoulcraft_furniture_spruce_fence_a06",
            "ghoulcraft_furniture_spruce_fence_a07",
            "ghoulcraft_furniture_spruce_fence_a10",
            "ghoulcraft_furniture_spruce_fence_a11",
            "ghoulcraft_furniture_spruce_fence_a12",
            "ghoulcraft_furniture_spruce_fence_a13",
            "ghoulcraft_furniture_spruce_fence_a14",
            "ghoulcraft_furniture_tablecloth_black",
            "ghoulcraft_furniture_tablecloth_blue",
            "ghoulcraft_furniture_tablecloth_brown",
            "ghoulcraft_furniture_tablecloth_cyan",
            "ghoulcraft_furniture_tablecloth_gray",
            "ghoulcraft_furniture_tablecloth_green",
            "ghoulcraft_furniture_tablecloth_lgray",
            "ghoulcraft_furniture_tablecloth_lightblue",
            "ghoulcraft_furniture_tablecloth_lightgray",
            "ghoulcraft_furniture_tablecloth_lime",
            "ghoulcraft_furniture_tablecloth_magenta",
            "ghoulcraft_furniture_tablecloth_orange",
            "ghoulcraft_furniture_tablecloth_pink",
            "ghoulcraft_furniture_tablecloth_purple",
            "ghoulcraft_furniture_tablecloth_red",
            "ghoulcraft_furniture_tablecloth_white",
            "ghoulcraft_furniture_tablecloth_yellow",
            "ghoulcraft_furniture_tallcabinet_lacacia",
            "ghoulcraft_furniture_tallcabinet_lbirch",
            "ghoulcraft_furniture_tallcabinet_ldark",
            "ghoulcraft_furniture_tallcabinet_ljungle",
            "ghoulcraft_furniture_tallcabinet_loak",
            "ghoulcraft_furniture_tallcabinet_lspruce",
            "ghoulcraft_furniture_tallcabinet_racacia",
            "ghoulcraft_furniture_tallcabinet_rbirch",
            "ghoulcraft_furniture_tallcabinet_rdark",
            "ghoulcraft_furniture_tallcabinet_rjungle",
            "ghoulcraft_furniture_tallcabinet_roak",
            "ghoulcraft_furniture_tallcabinet_rspruce",
            "ghoulcraft_furniture_tallshelf_acacia",
            "ghoulcraft_furniture_tallshelf_birch",
            "ghoulcraft_furniture_tallshelf_dark",
            "ghoulcraft_furniture_tallshelf_jungle",
            "ghoulcraft_furniture_tallshelf_oak",
            "ghoulcraft_furniture_tallshelf_spruce",
            "ghoulcraft_furniture_uprightpiano_black",
            "ghoulcraft_furniture_uprightpiano_white",
            "ghoulcraft_furniture_uprightpiano_wood",
            "ghoulcraft_furniture_utah_teapot",
            "ghoulcraft_furniture_windowseat_birch_black",
            "ghoulcraft_furniture_windowseat_birch_blue",
            "ghoulcraft_furniture_windowseat_birch_brown",
            "ghoulcraft_furniture_windowseat_birch_cyan",
            "ghoulcraft_furniture_windowseat_birch_gray",
            "ghoulcraft_furniture_windowseat_birch_green",
            "ghoulcraft_furniture_windowseat_birch_lblue",
            "ghoulcraft_furniture_windowseat_birch_lgray",
            "ghoulcraft_furniture_windowseat_birch_lime",
            "ghoulcraft_furniture_windowseat_birch_magenta",
            "ghoulcraft_furniture_windowseat_birch_orange",
            "ghoulcraft_furniture_windowseat_birch_pink",
            "ghoulcraft_furniture_windowseat_birch_purple",
            "ghoulcraft_furniture_windowseat_birch_red",
            "ghoulcraft_furniture_windowseat_birch_white",
            "ghoulcraft_furniture_windowseat_birch_yellow",
            "ghoulcraft_furniture_windowseat_dark_black",
            "ghoulcraft_furniture_windowseat_dark_blue",
            "ghoulcraft_furniture_windowseat_dark_brown",
            "ghoulcraft_furniture_windowseat_dark_cyan",
            "ghoulcraft_furniture_windowseat_dark_gray",
            "ghoulcraft_furniture_windowseat_dark_green",
            "ghoulcraft_furniture_windowseat_dark_lblue",
            "ghoulcraft_furniture_windowseat_dark_lgray",
            "ghoulcraft_furniture_windowseat_dark_lime",
            "ghoulcraft_furniture_windowseat_dark_magenta",
            "ghoulcraft_furniture_windowseat_dark_orange",
            "ghoulcraft_furniture_windowseat_dark_pink",
            "ghoulcraft_furniture_windowseat_dark_purple",
            "ghoulcraft_furniture_windowseat_dark_red",
            "ghoulcraft_furniture_windowseat_dark_white",
            "ghoulcraft_furniture_windowseat_dark_yellow",
            "ghoulcraft_furniture_windowseat_oak_black",
            "ghoulcraft_furniture_windowseat_oak_blue",
            "ghoulcraft_furniture_windowseat_oak_brown",
            "ghoulcraft_furniture_windowseat_oak_cyan",
            "ghoulcraft_furniture_windowseat_oak_gray",
            "ghoulcraft_furniture_windowseat_oak_green",
            "ghoulcraft_furniture_windowseat_oak_lblue",
            "ghoulcraft_furniture_windowseat_oak_lgray",
            "ghoulcraft_furniture_windowseat_oak_lime",
            "ghoulcraft_furniture_windowseat_oak_magenta",
            "ghoulcraft_furniture_windowseat_oak_orange",
            "ghoulcraft_furniture_windowseat_oak_pink",
            "ghoulcraft_furniture_windowseat_oak_purple",
            "ghoulcraft_furniture_windowseat_oak_red",
            "ghoulcraft_furniture_windowseat_oak_white",
            "ghoulcraft_furniture_windowseat_oak_yellow",
            "ghoulcraft_furniture_windowseat_spruce_black",
            "ghoulcraft_furniture_windowseat_spruce_blue",
            "ghoulcraft_furniture_windowseat_spruce_brown",
            "ghoulcraft_furniture_windowseat_spruce_cyan",
            "ghoulcraft_furniture_windowseat_spruce_gray",
            "ghoulcraft_furniture_windowseat_spruce_green",
            "ghoulcraft_furniture_windowseat_spruce_lblue",
            "ghoulcraft_furniture_windowseat_spruce_lgray",
            "ghoulcraft_furniture_windowseat_spruce_lime",
            "ghoulcraft_furniture_windowseat_spruce_magenta",
            "ghoulcraft_furniture_windowseat_spruce_orange",
            "ghoulcraft_furniture_windowseat_spruce_pink",
            "ghoulcraft_furniture_windowseat_spruce_purple",
            "ghoulcraft_furniture_windowseat_spruce_red",
            "ghoulcraft_furniture_windowseat_spruce_white",
            "ghoulcraft_furniture_windowseat_spruce_yellow",
            "ghoulcraft_furniture_acacia_fence_a04",
            "ghoulcraft_furniture_acacia_fence_a05",
            "ghoulcraft_garden_bee",
            "ghoulcraft_garden_black_awning",
            "ghoulcraft_garden_blackstripe_awning",
            "ghoulcraft_garden_blue_awning",
            "ghoulcraft_garden_blueberrybush",
            "ghoulcraft_garden_bluestripe_awning",
            "ghoulcraft_garden_brown_awning",
            "ghoulcraft_garden_brownstripe_awning",
            "ghoulcraft_garden_cattail",
            "ghoulcraft_garden_chest_picnic",
            "ghoulcraft_garden_chili",
            "ghoulcraft_garden_coop",
            "ghoulcraft_garden_cornfield",
            "ghoulcraft_garden_cyan_awning",
            "ghoulcraft_garden_cyanstripe_awning",
            "ghoulcraft_garden_eggplant",
            "ghoulcraft_garden_fertilizer",
            "ghoulcraft_garden_ficus",
            "ghoulcraft_garden_grapes_green",
            "ghoulcraft_garden_grapes_purple",
            "ghoulcraft_garden_grapes_red",
            "ghoulcraft_garden_gray_awning",
            "ghoulcraft_garden_graystripe_awning",
            "ghoulcraft_garden_green_awning",
            "ghoulcraft_garden_greengrape_barrel",
            "ghoulcraft_garden_greenhouse_acacia",
            "ghoulcraft_garden_greenhouse_birch",
            "ghoulcraft_garden_greenhouse_dark",
            "ghoulcraft_garden_greenhouse_jungle",
            "ghoulcraft_garden_greenhouse_oak",
            "ghoulcraft_garden_greenhouse_quartz",
            "ghoulcraft_garden_greenhouse_spruce",
            "ghoulcraft_garden_greenstripe_awning",
            "ghoulcraft_garden_hose1",
            "ghoulcraft_garden_hose2",
            "ghoulcraft_garden_jalapeno",
            "ghoulcraft_garden_lattice_acacia_empty",
            "ghoulcraft_garden_lattice_acacia_flower",
            "ghoulcraft_garden_lattice_birch_empty",
            "ghoulcraft_garden_lattice_birch_flower",
            "ghoulcraft_garden_lattice_dark_empty",
            "ghoulcraft_garden_lattice_dark_flower",
            "ghoulcraft_garden_lattice_jungle_empty",
            "ghoulcraft_garden_lattice_jungle_flower",
            "ghoulcraft_garden_lattice_oak_empty",
            "ghoulcraft_garden_lattice_oak_flower",
            "ghoulcraft_garden_lattice_spruce_empty",
            "ghoulcraft_garden_lattice_spruce_flower",
            "ghoulcraft_garden_lattice_white_empty",
            "ghoulcraft_garden_lattice_white_flower",
            "ghoulcraft_garden_lawnmower",
            "ghoulcraft_garden_lblue_awning",
            "ghoulcraft_garden_lbluestripe_awning",
            "ghoulcraft_garden_lettuce",
            "ghoulcraft_garden_lgray_awning",
            "ghoulcraft_garden_lgraystripe_awning",
            "ghoulcraft_garden_lime_awning",
            "ghoulcraft_garden_limestripe_awning",
            "ghoulcraft_garden_magenta_awning",
            "ghoulcraft_garden_magentastripe_awning",
            "ghoulcraft_garden_onion",
            "ghoulcraft_garden_orange_awning",
            "ghoulcraft_garden_orangestripe_awning",
            "ghoulcraft_garden_palmtree",
            "ghoulcraft_garden_pepper_green",
            "ghoulcraft_garden_pepper_red",
            "ghoulcraft_garden_pepper_yellow",
            "ghoulcraft_garden_picnicblanket_pink",
            "ghoulcraft_garden_picnicblanket_red",
            "ghoulcraft_garden_pink_awning",
            "ghoulcraft_garden_pinkstripe_awning",
            "ghoulcraft_garden_pinksucc_double",
            "ghoulcraft_garden_pinksucc_shortfat",
            "ghoulcraft_garden_pot_spilled",
            "ghoulcraft_garden_pot_stacked1",
            "ghoulcraft_garden_pot_stacked2",
            "ghoulcraft_garden_purple_awning",
            "ghoulcraft_garden_purplegrape_barrel",
            "ghoulcraft_garden_purplestripe_awning",
            "ghoulcraft_garden_rabbithutch",
            "ghoulcraft_garden_red_awning",
            "ghoulcraft_garden_redgrape_barrel",
            "ghoulcraft_garden_redstripe_awning",
            "ghoulcraft_garden_scarecrow",
            "ghoulcraft_garden_shutter_acacia",
            "ghoulcraft_garden_shutter_birch",
            "ghoulcraft_garden_shutter_black",
            "ghoulcraft_garden_shutter_blue",
            "ghoulcraft_garden_shutter_brown",
            "ghoulcraft_garden_shutter_cyan",
            "ghoulcraft_garden_shutter_dark",
            "ghoulcraft_garden_shutter_gray",
            "ghoulcraft_garden_shutter_green",
            "ghoulcraft_garden_shutter_jungle",
            "ghoulcraft_garden_shutter_lblue",
            "ghoulcraft_garden_shutter_lgray",
            "ghoulcraft_garden_shutter_lime",
            "ghoulcraft_garden_shutter_magenta",
            "ghoulcraft_garden_shutter_oak",
            "ghoulcraft_garden_shutter_orange",
            "ghoulcraft_garden_shutter_pink",
            "ghoulcraft_garden_shutter_purple",
            "ghoulcraft_garden_shutter_red",
            "ghoulcraft_garden_shutter_spruce",
            "ghoulcraft_garden_shutter_white",
            "ghoulcraft_garden_shutter_yellow",
            "ghoulcraft_garden_sprouts1",
            "ghoulcraft_garden_sprouts2",
            "ghoulcraft_garden_sprouts3",
            "ghoulcraft_garden_strawberrybush",
            "ghoulcraft_garden_strawhat",
            "ghoulcraft_garden_stump_mossy_acacia",
            "ghoulcraft_garden_stump_mossy_birch",
            "ghoulcraft_garden_stump_mossy_dark",
            "ghoulcraft_garden_stump_mossy_jungle",
            "ghoulcraft_garden_stump_mossy_oak",
            "ghoulcraft_garden_stump_mossy_spruce",
            "ghoulcraft_garden_succulent1",
            "ghoulcraft_garden_succulent2",
            "ghoulcraft_garden_succulent3",
            "ghoulcraft_garden_tomato",
            "ghoulcraft_garden_toolrack1",
            "ghoulcraft_garden_toolrack2",
            "ghoulcraft_garden_trowel",
            "ghoulcraft_garden_trowel_dirt",
            "ghoulcraft_garden_wateringcanmetal",
            "ghoulcraft_garden_wheelbarrow_blue",
            "ghoulcraft_garden_wheelbarrow_red",
            "ghoulcraft_garden_white_awning",
            "ghoulcraft_garden_winbasket_allium",
            "ghoulcraft_garden_winbasket_azure",
            "ghoulcraft_garden_winbasket_cornflower",
            "ghoulcraft_garden_winbasket_daisy",
            "ghoulcraft_garden_winbasket_dand",
            "ghoulcraft_garden_winbasket_lilac",
            "ghoulcraft_garden_winbasket_lily",
            "ghoulcraft_garden_winbasket_orchid",
            "ghoulcraft_garden_winbasket_otulip",
            "ghoulcraft_garden_winbasket_peony",
            "ghoulcraft_garden_winbasket_poppy",
            "ghoulcraft_garden_winbasket_ptulip",
            "ghoulcraft_garden_winbasket_rose",
            "ghoulcraft_garden_winbasket_rtulip",
            "ghoulcraft_garden_winbasket_wither",
            "ghoulcraft_garden_winbasket_wtulip",
            "ghoulcraft_garden_yellow_awning",
            "ghoulcraft_garden_yellowstripe_awning",
            "ghoulcraft_garden_apiary",
            "ghoulcraft_garden_apiary_big",
            "ghoulcraft_garden_basket_apple",
            "ghoulcraft_garden_basket_beetroot",
            "ghoulcraft_garden_basket_carrot",
            "ghoulcraft_garden_basket_empty",
            "ghoulcraft_garden_basket_potato",
            "ghoulcraft_garden_honey_jar",
            "garden_breeze_basket_daffodil",
            "garden_breeze_basket_daisy",
            "garden_breeze_basket_hydrangea_blue",
            "garden_breeze_basket_hydrangea_lilac",
            "garden_breeze_basket_hydrangea_pink",
            "garden_breeze_basket_hydrangea_white",
            "garden_breeze_basket_lavender",
            "garden_breeze_basket_pansy",
            "garden_breeze_basket_poppy",
            "garden_breeze_basket_rose_pink",
            "garden_breeze_basket_rose_red",
            "garden_breeze_basket_sunflower",
            "garden_breeze_basket_wheat",
            "garden_breeze_bench_log",
            "garden_breeze_bench_planks",
            "garden_breeze_bench_stone",
            "garden_breeze_big_shovel",
            "garden_breeze_bike_blue_hydrangea_blue",
            "garden_breeze_bike_blue_hydrangea_lilac",
            "garden_breeze_bike_blue_hydrangea_pink",
            "garden_breeze_bike_blue_hydrangea_white",
            "garden_breeze_bike_lilac_hydrangea_blue",
            "garden_breeze_bike_lilac_hydrangea_lilac",
            "garden_breeze_bike_lilac_hydrangea_pink",
            "garden_breeze_bike_lilac_hydrangea_white",
            "garden_breeze_bike_mint_hydrangea_blue",
            "garden_breeze_bike_mint_hydrangea_lilac",
            "garden_breeze_bike_mint_hydrangea_pink",
            "garden_breeze_bike_mint_hydrangea_white",
            "garden_breeze_bike_pink_hydrangea_blue",
            "garden_breeze_bike_pink_hydrangea_lilac",
            "garden_breeze_bike_pink_hydrangea_pink",
            "garden_breeze_bike_pink_hydrangea_white",
            "garden_breeze_bike_yellow_hydrangea_blue",
            "garden_breeze_bike_yellow_hydrangea_lilac",
            "garden_breeze_bike_yellow_hydrangea_pink",
            "garden_breeze_bike_yellow_hydrangea_white",
            "garden_breeze_birch_planter_allium",
            "garden_breeze_birch_planter_azure",
            "garden_breeze_birch_planter_cornflower",
            "garden_breeze_birch_planter_dandelion",
            "garden_breeze_birch_planter_lilac",
            "garden_breeze_birch_planter_lily",
            "garden_breeze_birch_planter_orchid",
            "garden_breeze_birch_planter_otulip",
            "garden_breeze_birch_planter_oxeye",
            "garden_breeze_birch_planter_peony",
            "garden_breeze_birch_planter_poppy",
            "garden_breeze_birch_planter_ptulip",
            "garden_breeze_birch_planter_rose",
            "garden_breeze_birch_planter_rtulip",
            "garden_breeze_birch_planter_sunflower",
            "garden_breeze_birch_planter_wither",
            "garden_breeze_birch_planter_wtulip",
            "garden_breeze_birch_windowbox_allium",
            "garden_breeze_birch_windowbox_azure",
            "garden_breeze_birch_windowbox_cornflower",
            "garden_breeze_birch_windowbox_dandelion",
            "garden_breeze_birch_windowbox_lilac",
            "garden_breeze_birch_windowbox_lily",
            "garden_breeze_birch_windowbox_orchid",
            "garden_breeze_birch_windowbox_otulip",
            "garden_breeze_birch_windowbox_oxeye",
            "garden_breeze_birch_windowbox_peony",
            "garden_breeze_birch_windowbox_poppy",
            "garden_breeze_birch_windowbox_ptulip",
            "garden_breeze_birch_windowbox_rose",
            "garden_breeze_birch_windowbox_rtulip",
            "garden_breeze_birch_windowbox_sunflower",
            "garden_breeze_birch_windowbox_wither",
            "garden_breeze_birch_windowbox_wtulip",
            "garden_breeze_bird_house_1",
            "garden_breeze_bird_house_2",
            "garden_breeze_bird_house_3",
            "garden_breeze_bird_house_4",
            "garden_breeze_bird_house_5",
            "garden_breeze_boots_green",
            "garden_breeze_boots_green_muddy",
            "garden_breeze_boots_red",
            "garden_breeze_boots_red_muddy",
            "garden_breeze_brick_planter_allium",
            "garden_breeze_brick_planter_azure",
            "garden_breeze_brick_planter_cornflower",
            "garden_breeze_brick_planter_dandelion",
            "garden_breeze_brick_planter_lilac",
            "garden_breeze_brick_planter_lily",
            "garden_breeze_brick_planter_orchid",
            "garden_breeze_brick_planter_otulip",
            "garden_breeze_brick_planter_oxeye",
            "garden_breeze_brick_planter_peony",
            "garden_breeze_brick_planter_poppy",
            "garden_breeze_brick_planter_ptulip",
            "garden_breeze_brick_planter_rose",
            "garden_breeze_brick_planter_rtulip",
            "garden_breeze_brick_planter_sunflower",
            "garden_breeze_brick_planter_wither",
            "garden_breeze_brick_planter_wtulip",
            "garden_breeze_brick_windowbox_allium",
            "garden_breeze_brick_windowbox_azure",
            "garden_breeze_brick_windowbox_cornflower",
            "garden_breeze_brick_windowbox_dandelion",
            "garden_breeze_brick_windowbox_lilac",
            "garden_breeze_brick_windowbox_lily",
            "garden_breeze_brick_windowbox_orchid",
            "garden_breeze_brick_windowbox_otulip",
            "garden_breeze_brick_windowbox_oxeye",
            "garden_breeze_brick_windowbox_peony",
            "garden_breeze_brick_windowbox_poppy",
            "garden_breeze_brick_windowbox_ptulip",
            "garden_breeze_brick_windowbox_rose",
            "garden_breeze_brick_windowbox_rtulip",
            "garden_breeze_brick_windowbox_sunflower",
            "garden_breeze_brick_windowbox_wither",
            "garden_breeze_brick_windowbox_wtulip",
            "garden_breeze_brown_mushroom_1",
            "garden_breeze_brown_mushroom_2",
            "garden_breeze_brown_mushroom_3",
            "garden_breeze_brown_vine_1",
            "garden_breeze_brown_vine_2",
            "garden_breeze_brown_vine_3",
            "garden_breeze_brown_vine_4",
            "garden_breeze_brown_vine_5",
            "garden_breeze_brown_vine_6",
            "garden_breeze_brown_vine_7",
            "garden_breeze_brown_vine_8",
            "garden_breeze_columpio_arbol_acacia",
            "garden_breeze_columpio_arbol_birch",
            "garden_breeze_columpio_arbol_dark_oak",
            "garden_breeze_columpio_arbol_oak",
            "garden_breeze_columpio_arbol_spruce",
            "garden_breeze_columpio_bench_acacia",
            "garden_breeze_columpio_bench_birch",
            "garden_breeze_columpio_bench_dark_oak",
            "garden_breeze_columpio_bench_oak",
            "garden_breeze_columpio_bench_spruce",
            "garden_breeze_darkoak_planter_allium",
            "garden_breeze_darkoak_planter_azure",
            "garden_breeze_darkoak_planter_cornflower",
            "garden_breeze_darkoak_planter_dandelion",
            "garden_breeze_darkoak_planter_lilac",
            "garden_breeze_darkoak_planter_lily",
            "garden_breeze_darkoak_planter_orchid",
            "garden_breeze_darkoak_planter_otulip",
            "garden_breeze_darkoak_planter_oxeye",
            "garden_breeze_darkoak_planter_peony",
            "garden_breeze_darkoak_planter_poppy",
            "garden_breeze_darkoak_planter_ptulip",
            "garden_breeze_darkoak_planter_rose",
            "garden_breeze_darkoak_planter_rtulip",
            "garden_breeze_darkoak_planter_sunflower",
            "garden_breeze_darkoak_planter_wither",
            "garden_breeze_darkoak_planter_wtulip",
            "garden_breeze_darkoak_windowbox_allium",
            "garden_breeze_darkoak_windowbox_azure",
            "garden_breeze_darkoak_windowbox_cornflower",
            "garden_breeze_darkoak_windowbox_dandelion",
            "garden_breeze_darkoak_windowbox_lilac",
            "garden_breeze_darkoak_windowbox_lily",
            "garden_breeze_darkoak_windowbox_orchid",
            "garden_breeze_darkoak_windowbox_otulip",
            "garden_breeze_darkoak_windowbox_oxeye",
            "garden_breeze_darkoak_windowbox_peony",
            "garden_breeze_darkoak_windowbox_poppy",
            "garden_breeze_darkoak_windowbox_ptulip",
            "garden_breeze_darkoak_windowbox_rose",
            "garden_breeze_darkoak_windowbox_rtulip",
            "garden_breeze_darkoak_windowbox_sunflower",
            "garden_breeze_darkoak_windowbox_wither",
            "garden_breeze_darkoak_windowbox_wtulip",
            "garden_breeze_doormat_1",
            "garden_breeze_doormat_2",
            "garden_breeze_expo_daffodil",
            "garden_breeze_expo_daisy",
            "garden_breeze_expo_hydrangea_blue",
            "garden_breeze_expo_hydrangea_lilac",
            "garden_breeze_expo_hydrangea_pink",
            "garden_breeze_expo_hydrangea_white",
            "garden_breeze_expo_lavender",
            "garden_breeze_expo_pansy",
            "garden_breeze_expo_poppy",
            "garden_breeze_expo_rose_pink",
            "garden_breeze_expo_rose_red",
            "garden_breeze_expo_sunflower",
            "garden_breeze_expo_wheat",
            "garden_breeze_garden_bell_1",
            "garden_breeze_garden_bell_2",
            "garden_breeze_green_vine_1",
            "garden_breeze_green_vine_2",
            "garden_breeze_green_vine_3",
            "garden_breeze_green_vine_4",
            "garden_breeze_green_vine_5",
            "garden_breeze_green_vine_6",
            "garden_breeze_green_vine_7",
            "garden_breeze_green_vine_8",
            "garden_breeze_hanging_daffodil_top",
            "garden_breeze_hanging_daffodil_wall",
            "garden_breeze_hanging_daisy_top",
            "garden_breeze_hanging_daisy_wall",
            "garden_breeze_hanging_hydrangeablue_top",
            "garden_breeze_hanging_hydrangeablue_wall",
            "garden_breeze_hanging_hydrangealilac_top",
            "garden_breeze_hanging_hydrangealilac_wall",
            "garden_breeze_hanging_hydrangeapink_top",
            "garden_breeze_hanging_hydrangeapink_wall",
            "garden_breeze_hanging_hydrangeawhite_top",
            "garden_breeze_hanging_hydrangeawhite_wall",
            "garden_breeze_hanging_lavender_top",
            "garden_breeze_hanging_lavender_wall",
            "garden_breeze_hanging_pansy_top",
            "garden_breeze_hanging_pansy_wall",
            "garden_breeze_hanging_plant1_top",
            "garden_breeze_hanging_plant1_wall",
            "garden_breeze_hanging_plant2_top",
            "garden_breeze_hanging_plant2_wall",
            "garden_breeze_hanging_poppy_top",
            "garden_breeze_hanging_poppy_wall",
            "garden_breeze_lantern_white_floor",
            "garden_breeze_lantern_white_top",
            "garden_breeze_lantern_white_wall",
            "garden_breeze_led_lights_block",
            "garden_breeze_led_lights_fence",
            "garden_breeze_led_lights_log",
            "garden_breeze_metal_bench_black",
            "garden_breeze_metal_bench_green",
            "garden_breeze_metal_bench_white",
            "garden_breeze_metal_chair_black",
            "garden_breeze_metal_chair_green",
            "garden_breeze_metal_chair_white",
            "garden_breeze_metal_table_black",
            "garden_breeze_metal_table_green",
            "garden_breeze_metal_table_white",
            "garden_breeze_outdoor_chair_acacia",
            "garden_breeze_outdoor_chair_aqua",
            "garden_breeze_outdoor_chair_birch",
            "garden_breeze_outdoor_chair_blue",
            "garden_breeze_outdoor_chair_darkoak",
            "garden_breeze_outdoor_chair_lilac",
            "garden_breeze_outdoor_chair_oak",
            "garden_breeze_outdoor_chair_orange",
            "garden_breeze_outdoor_chair_pillow_acacia",
            "garden_breeze_outdoor_chair_pillow_aqua",
            "garden_breeze_outdoor_chair_pillow_birch",
            "garden_breeze_outdoor_chair_pillow_blue",
            "garden_breeze_outdoor_chair_pillow_darkoak",
            "garden_breeze_outdoor_chair_pillow_lilac",
            "garden_breeze_outdoor_chair_pillow_oak",
            "garden_breeze_outdoor_chair_pillow_orange",
            "garden_breeze_outdoor_chair_pillow_pink",
            "garden_breeze_outdoor_chair_pillow_spruce",
            "garden_breeze_outdoor_chair_pillow_yellow",
            "garden_breeze_outdoor_chair_pink",
            "garden_breeze_outdoor_chair_spruce",
            "garden_breeze_outdoor_chair_yellow",
            "garden_breeze_outdoor_table_acacia",
            "garden_breeze_outdoor_table_aqua",
            "garden_breeze_outdoor_table_birch",
            "garden_breeze_outdoor_table_blue",
            "garden_breeze_outdoor_table_darkoak",
            "garden_breeze_outdoor_table_lilac",
            "garden_breeze_outdoor_table_oak",
            "garden_breeze_outdoor_table_orange",
            "garden_breeze_outdoor_table_pink",
            "garden_breeze_outdoor_table_spruce",
            "garden_breeze_outdoor_table_yellow",
            "garden_breeze_pile_of_dirt",
            "garden_breeze_pink_vine_1",
            "garden_breeze_pink_vine_2",
            "garden_breeze_pink_vine_3",
            "garden_breeze_pink_vine_4",
            "garden_breeze_pink_vine_5",
            "garden_breeze_pink_vine_6",
            "garden_breeze_pink_vine_7",
            "garden_breeze_pink_vine_8",
            "garden_breeze_red_mushroom_1",
            "garden_breeze_red_mushroom_2",
            "garden_breeze_red_vine_1",
            "garden_breeze_red_vine_2",
            "garden_breeze_red_vine_3",
            "garden_breeze_red_vine_4",
            "garden_breeze_red_vine_5",
            "garden_breeze_red_vine_6",
            "garden_breeze_red_vine_7",
            "garden_breeze_red_vine_8",
            "garden_breeze_seed_box",
            "garden_breeze_stone_windowbox_allium",
            "garden_breeze_stone_windowbox_azure",
            "garden_breeze_stone_windowbox_cornflower",
            "garden_breeze_stone_windowbox_dandelion",
            "garden_breeze_stone_windowbox_lilac",
            "garden_breeze_stone_windowbox_lily",
            "garden_breeze_stone_windowbox_orchid",
            "garden_breeze_stone_windowbox_otulip",
            "garden_breeze_stone_windowbox_oxeye",
            "garden_breeze_stone_windowbox_peony",
            "garden_breeze_stone_windowbox_poppy",
            "garden_breeze_stone_windowbox_ptulip",
            "garden_breeze_stone_windowbox_rose",
            "garden_breeze_stone_windowbox_rtulip",
            "garden_breeze_stone_windowbox_sunflower",
            "garden_breeze_stone_windowbox_wither",
            "garden_breeze_stone_windowbox_wtulip",
            "garden_breeze_vase1_daffodil",
            "garden_breeze_vase1_daisy",
            "garden_breeze_vase1_hydrangea_blue",
            "garden_breeze_vase1_hydrangea_lilac",
            "garden_breeze_vase1_hydrangea_pink",
            "garden_breeze_vase1_hydrangea_white",
            "garden_breeze_vase1_lavender",
            "garden_breeze_vase1_pansy",
            "garden_breeze_vase1_poppy",
            "garden_breeze_vase1_rose_pink",
            "garden_breeze_vase1_rose_red",
            "garden_breeze_vase1_sunflower",
            "garden_breeze_vase1_wheat",
            "garden_breeze_vase2_daffodil",
            "garden_breeze_vase2_daisy",
            "garden_breeze_vase2_hydrangea_blue",
            "garden_breeze_vase2_hydrangea_lilac",
            "garden_breeze_vase2_hydrangea_pink",
            "garden_breeze_vase2_hydrangea_white",
            "garden_breeze_vase2_lavender",
            "garden_breeze_vase2_pansy",
            "garden_breeze_vase2_poppy",
            "garden_breeze_vase2_rose_pink",
            "garden_breeze_vase2_rose_red",
            "garden_breeze_vase2_sunflower",
            "garden_breeze_vase2_wheat",
            "garden_breeze_vase3_daffodil",
            "garden_breeze_vase3_daisy",
            "garden_breeze_vase3_hydrangea_blue",
            "garden_breeze_vase3_hydrangea_lilac",
            "garden_breeze_vase3_hydrangea_pink",
            "garden_breeze_vase3_hydrangea_white",
            "garden_breeze_vase3_lavender",
            "garden_breeze_vase3_pansy",
            "garden_breeze_vase3_poppy",
            "garden_breeze_vase3_rose_pink",
            "garden_breeze_vase3_rose_red",
            "garden_breeze_vase3_sunflower",
            "garden_breeze_vase3_wheat",
            "garden_breeze_vase4_daffodil",
            "garden_breeze_vase4_daisy",
            "garden_breeze_vase4_hydrangea_blue",
            "garden_breeze_vase4_hydrangea_lilac",
            "garden_breeze_vase4_hydrangea_pink",
            "garden_breeze_vase4_hydrangea_white",
            "garden_breeze_vase4_lavender",
            "garden_breeze_vase4_pansy",
            "garden_breeze_vase4_poppy",
            "garden_breeze_vase4_rose_pink",
            "garden_breeze_vase4_rose_red",
            "garden_breeze_vase4_sunflower",
            "garden_breeze_vase4_wheat",
            "garden_breeze_wheelbarrow_acacia",
            "garden_breeze_wheelbarrow_birch",
            "garden_breeze_wheelbarrow_darkoak",
            "garden_breeze_wheelbarrow_oak",
            "garden_breeze_wheelbarrow_spruce",
            "garden_breeze_window_flower_1",
            "garden_breeze_window_flower_2",
            "garden_breeze_window_flower_3",
            "garden_breeze_window_flower_4",
            "garden_breeze_window_flower_5",
            "garden_breeze_window_flower_6",
            "garden_breeze_window_flower_7",
            "garden_breeze_window_flower_8",
            "garden_breeze_wisteria_10_lilac",
            "garden_breeze_wisteria_10_white",
            "garden_breeze_wisteria_11_lilac",
            "garden_breeze_wisteria_11_white",
            "garden_breeze_wisteria_12_lilac",
            "garden_breeze_wisteria_12_white",
            "garden_breeze_wisteria_13_lilac",
            "garden_breeze_wisteria_13_white",
            "garden_breeze_wisteria_1_lilac",
            "garden_breeze_wisteria_1_white",
            "garden_breeze_wisteria_2_lilac",
            "garden_breeze_wisteria_2_white",
            "garden_breeze_wisteria_3_lilac",
            "garden_breeze_wisteria_3_white",
            "garden_breeze_wisteria_4_lilac",
            "garden_breeze_wisteria_4_white",
            "garden_breeze_wisteria_5_lilac",
            "garden_breeze_wisteria_5_white",
            "garden_breeze_wisteria_6_lilac",
            "garden_breeze_wisteria_6_white",
            "garden_breeze_wisteria_7_lilac",
            "garden_breeze_wisteria_7_white",
            "garden_breeze_wisteria_8_lilac",
            "garden_breeze_wisteria_8_white",
            "garden_breeze_wisteria_9_lilac",
            "garden_breeze_wisteria_9_white",
            "garden_breeze_wooden_border_1",
            "garden_breeze_wooden_border_2",
            "hananacraft_painting_bluealtbf",
            "hananacraft_painting_bluebf",
            "hananacraft_painting_pinkaltbf",
            "hananacraft_painting_pinkbf",
            "hananacraft_dead_bush_cny",
            "hananacraft_golden_apple_orangebasket",
            "hananacraft_lantern_4",
            "hananacraft_lantern_5",
            "hananacraft_lantern_6",
            "hananacraft_lantern_7",
            "hananacraft_acacia_planks_gtiledcounter",
            "hananacraft_acacia_planks_tiledcounter",
            "hananacraft_birch_planks_tiledcounter",
            "hananacraft_birch_planks_wtiledcounter",
            "hananacraft_counter",
            "hananacraft_darkoak_planks_btiledcounter",
            "hananacraft_darkoak_planks_tiledcounter",
            "hananacraft_jungle_planks_tiledcounter",
            "hananacraft_oak_planks_tiledcounter",
            "hananacraft_quartz_block_counter1",
            "hananacraft_spruce_planks_tiledcounter",
            "hananacraft_acacia_planks_gstonebrickcounter",
            "hananacraft_acacia_planks_stonebrickcounter",
            "hananacraft_birch_planks_stonebrickcounter",
            "hananacraft_birch_planks_wstonebrickcounter",
            "hananacraft_darkoak_planks_bstonebrickcounter",
            "hananacraft_darkoak_planks_stonebrickcounter",
            "hananacraft_jungle_planks_stonebrickcounter",
            "hananacraft_oak_planks_stonebrickcounter",
            "hananacraft_spruce_planks_stonebrickcounter",
            "hananacraft_acacia_planks_gstonecounter",
            "hananacraft_acacia_planks_stonecounter",
            "hananacraft_birch_planks_stonecounter",
            "hananacraft_birch_planks_wstonecounter",
            "hananacraft_darkoak_planks_bstonecounter",
            "hananacraft_darkoak_planks_stonecounter",
            "hananacraft_jungle_planks_stonecounter",
            "hananacraft_oak_planks_stonecounter",
            "hananacraft_spruce_planks_stonecounter",
            "hananacraft_glass_1_display",
            "hananacraft_glass_2_display",
            "hananacraft_glass_3_display",
            "hananacraft_grass_hherbs",
            "hananacraft_iron_block_1_oldradio",
            "hananacraft_iron_block_1_oldtv",
            "hananacraft_iron_block_2_oldradio",
            "hananacraft_iron_block_2_oldtv",
            "hananacraft_iron_block_3_oldtv",
            "hananacraft_iron_ingot_1_phone",
            "hananacraft_iron_ingot_1_recordplayer",
            "hananacraft_iron_ingot_1_tableclock",
            "hananacraft_iron_ingot_2_phone",
            "hananacraft_iron_ingot_2_recordplayer",
            "hananacraft_iron_ingot_2_tableclock",
            "hananacraft_iron_ingot_3_phone",
            "hananacraft_iron_ingot_3_recordplayer",
            "hananacraft_iron_ingot_pcamera",
            "hananacraft_paper_1_polaroid",
            "hananacraft_paper_2_polaroid",
            "hananacraft_acacia_planks_cabinet1",
            "hananacraft_birch_planks_cabinet1",
            "hananacraft_cabinet1",
            "hananacraft_oak_planks_cabinet1",
            "hananacraft_spruce_planks_cabinet1",
            "hananacraft_acacia_planks_cabinet2",
            "hananacraft_birch_planks_cabinet2",
            "hananacraft_cabinet2",
            "hananacraft_oak_planks_cabinet2",
            "hananacraft_spruce_planks_cabinet2",
            "hananacraft_acacia_planks_cabinet3",
            "hananacraft_birch_planks_cabinet3",
            "hananacraft_cabinet3",
            "hananacraft_oak_planks_cabinet3",
            "hananacraft_spruce_planks_cabinet3",
            "hananacraft_acacia_planks_drawer0",
            "hananacraft_acacia_planks_gdrawer0",
            "hananacraft_birch_planks_drawer0",
            "hananacraft_birch_planks_wdrawer0",
            "hananacraft_darkoak_planks_bdrawer0",
            "hananacraft_darkoak_planks_drawer0",
            "hananacraft_drawer0",
            "hananacraft_jungle_planks_drawer0",
            "hananacraft_oak_planks_drawer0",
            "hananacraft_spruce_planks_drawer0",
            "hananacraft_acacia_planks_drawer1",
            "hananacraft_acacia_planks_gdrawer1",
            "hananacraft_birch_planks_drawer1",
            "hananacraft_birch_planks_wdrawer1",
            "hananacraft_darkoak_planks_bdrawer1",
            "hananacraft_darkoak_planks_drawer1",
            "hananacraft_drawer1",
            "hananacraft_jungle_planks_drawer1",
            "hananacraft_oak_planks_drawer1",
            "hananacraft_spruce_planks_drawer1",
            "hananacraft_acacia_planks_drawer2",
            "hananacraft_acacia_planks_gdrawer2",
            "hananacraft_birch_planks_drawer2",
            "hananacraft_birch_planks_wdrawer2",
            "hananacraft_darkoak_planks_bdrawer2",
            "hananacraft_darkoak_planks_drawer2",
            "hananacraft_drawer2",
            "hananacraft_jungle_planks_drawer2",
            "hananacraft_oak_planks_drawer2",
            "hananacraft_spruce_planks_drawer2",
            "hananacraft_acacia_planks_drawer3",
            "hananacraft_acacia_planks_gdrawer3",
            "hananacraft_birch_planks_drawer3",
            "hananacraft_birch_planks_wdrawer3",
            "hananacraft_darkoak_planks_bdrawer3",
            "hananacraft_darkoak_planks_drawer3",
            "hananacraft_drawer3",
            "hananacraft_jungle_planks_drawer3",
            "hananacraft_oak_planks_drawer3",
            "hananacraft_spruce_planks_drawer3",
            "hananacraft_acacia_planks_drawer4",
            "hananacraft_acacia_planks_gdrawer4",
            "hananacraft_birch_planks_drawer4",
            "hananacraft_birch_planks_wdrawer4",
            "hananacraft_darkoak_planks_bdrawer4",
            "hananacraft_darkoak_planks_drawer4",
            "hananacraft_drawer4",
            "hananacraft_jungle_planks_drawer4",
            "hananacraft_oak_planks_drawer4",
            "hananacraft_spruce_planks_drawer4",
            "hananacraft_acacia_planks_drawer5",
            "hananacraft_acacia_planks_gdrawer5",
            "hananacraft_birch_planks_drawer5",
            "hananacraft_birch_planks_wdrawer5",
            "hananacraft_darkoak_planks_bdrawer5",
            "hananacraft_darkoak_planks_drawer5",
            "hananacraft_drawer5",
            "hananacraft_jungle_planks_drawer5",
            "hananacraft_oak_planks_drawer5",
            "hananacraft_spruce_planks_drawer5",
            "hananacraft_acacia_planks_drawer6",
            "hananacraft_acacia_planks_gdrawer6",
            "hananacraft_birch_planks_drawer6",
            "hananacraft_birch_planks_wdrawer6",
            "hananacraft_darkoak_planks_bdrawer6",
            "hananacraft_darkoak_planks_drawer6",
            "hananacraft_drawer6",
            "hananacraft_jungle_planks_drawer6",
            "hananacraft_oak_planks_drawer6",
            "hananacraft_spruce_planks_drawer6",
            "hananacraft_acacia_planks_drawer7",
            "hananacraft_acacia_planks_gdrawer7",
            "hananacraft_birch_planks_drawer7",
            "hananacraft_birch_planks_wdrawer7",
            "hananacraft_darkoak_planks_bdrawer7",
            "hananacraft_darkoak_planks_drawer7",
            "hananacraft_drawer7",
            "hananacraft_jungle_planks_drawer7",
            "hananacraft_oak_planks_drawer7",
            "hananacraft_spruce_planks_drawer7",
            "hananacraft_acacia_planks_drawer8",
            "hananacraft_acacia_planks_gdrawer8",
            "hananacraft_birch_planks_drawer8",
            "hananacraft_birch_planks_wdrawer8",
            "hananacraft_darkoak_planks_bdrawer8",
            "hananacraft_darkoak_planks_drawer8",
            "hananacraft_drawer8",
            "hananacraft_jungle_planks_drawer8",
            "hananacraft_oak_planks_drawer8",
            "hananacraft_spruce_planks_drawer8",
            "hananacraft_acacia_planks_drawer9",
            "hananacraft_acacia_planks_gdrawer9",
            "hananacraft_birch_planks_drawer9",
            "hananacraft_birch_planks_wdrawer9",
            "hananacraft_darkoak_planks_bdrawer9",
            "hananacraft_darkoak_planks_drawer9",
            "hananacraft_drawer9",
            "hananacraft_jungle_planks_drawer9",
            "hananacraft_oak_planks_drawer9",
            "hananacraft_spruce_planks_drawer9",
            "hananacraft_barrel_3",
            "hananacraft_barrel_4",
            "hananacraft_stick_hanger1",
            "hananacraft_stick_hanger2",
            "hananacraft_string_clothesline_blue",
            "hananacraft_string_clothesline_dress",
            "hananacraft_string_clothesline_floatingblue",
            "hananacraft_string_clothesline_floatingdress",
            "hananacraft_string_clothesline_floatingsheet",
            "hananacraft_string_clothesline_sheet",
            "hananacraft_white_wool_1_gray",
            "hananacraft_white_wool_1_white",
            "hananacraft_white_wool_2_gray",
            "hananacraft_white_wool_2_white",
            "hananacraft_white_wool_3_gray",
            "hananacraft_white_wool_3_white",
            "hananacraft_oak_leaves_1_floweringleaves",
            "hananacraft_oak_leaves_1_wisteria",
            "hananacraft_oak_leaves_2_floweringleaves",
            "hananacraft_oak_leaves_2_wisteria",
            "hananacraft_oak_leaves_3_floweringleaves",
            "hananacraft_oak_leaves_3_wisteria",
            "hananacraft_oak_leaves_4_floweringleaves",
            "hananacraft_oak_leaves_4_wisteria",
            "hananacraft_oak_leaves_5_floweringleaves",
            "hananacraft_oak_leaves_6_floweringleaves",
            "hananacraft_acacia_planks_1_table",
            "hananacraft_barrel_1_emptybasket",
            "hananacraft_barrel_1_picnicbox",
            "hananacraft_barrel_2_emptybasket",
            "hananacraft_birch_planks_1_table",
            "hananacraft_feather_1_penholder",
            "hananacraft_feather_1_tbholder",
            "hananacraft_flower_pot_1_plant",
            "hananacraft_flower_pot_1_pot",
            "hananacraft_flower_pot_2_plant",
            "hananacraft_flower_pot_3_plant",
            "hananacraft_flower_pot_4_plant",
            "hananacraft_flower_pot_5_plant",
            "hananacraft_flower_pot_6_plant",
            "hananacraft_flower_pot_7_plant",
            "hananacraft_flower_pot_8_plant",
            "hananacraft_glass_bottle_1_drinkdispenser",
            "hananacraft_glass_bottle_9_plant",
            "hananacraft_glass_bottle_perfume",
            "hananacraft_glass_bottle_perfumesmall",
            "hananacraft_iron_ingot_1_scissors",
            "hananacraft_iron_ingot_2_scissors",
            "hananacraft_oak_planks_1_bench",
            "hananacraft_oak_planks_1_table",
            "hananacraft_oak_planks_2_bench",
            "hananacraft_smooth_stone_1_table",
            "hananacraft_spruce_planks_1_table",
            "hananacraft_stick_1_makeup",
            "hananacraft_stone_1_table",
            "hananacraft_bricks_1_pathedge1",
            "hananacraft_cobblestone_1_pathedge1",
            "hananacraft_mossy_cobblestone_1_pathedge1",
            "hananacraft_mossy_stone_bricks_1_pathedge1",
            "hananacraft_pathedge1",
            "hananacraft_red_nether_bricks_1_pathedge1",
            "hananacraft_stone_1_pathedge1",
            "hananacraft_stone_bricks_1_pathedge1",
            "hananacraft_cobblestone_1_stonepath",
            "hananacraft_mossy_cobblestone_1_stonepath",
            "hananacraft_mossy_stone_bricks_1_stonepath",
            "hananacraft_smooth_stone_1_stonepath",
            "hananacraft_stonepath1",
            "hananacraft_stone_1_stonepath",
            "hananacraft_stone_bricks_1_stonepath",
            "hananacraft_cobblestone_2_stonepath",
            "hananacraft_mossy_cobblestone_2_stonepath",
            "hananacraft_mossy_stone_bricks_2_stonepath",
            "hananacraft_smooth_stone_2_stonepath",
            "hananacraft_stonepath2",
            "hananacraft_stone_2_stonepath",
            "hananacraft_stone_bricks_2_stonepath",
            "hananacraft_cobblestone_3_stonepath",
            "hananacraft_mossy_cobblestone_3_stonepath",
            "hananacraft_mossy_stone_bricks_3_stonepath",
            "hananacraft_smooth_stone_3_stonepath",
            "hananacraft_stonepath3",
            "hananacraft_stone_3_stonepath",
            "hananacraft_stone_bricks_3_stonepath",
            "hananacraft_cobblestone_4_stonepath",
            "hananacraft_mossy_cobblestone_4_stonepath",
            "hananacraft_mossy_stone_bricks_4_stonepath",
            "hananacraft_smooth_stone_4_stonepath",
            "hananacraft_stonepath4",
            "hananacraft_stone_4_stonepath",
            "hananacraft_stone_bricks_4_stonepath",
            "hananacraft_cobblestone_5_stonepath",
            "hananacraft_mossy_cobblestone_5_stonepath",
            "hananacraft_mossy_stone_bricks_5_stonepath",
            "hananacraft_smooth_stone_5_stonepath",
            "hananacraft_stonepath5",
            "hananacraft_stone_5_stonepath",
            "hananacraft_stone_bricks_5_stonepath",
            "hananacraft_acacia_planks_woodenpath1",
            "hananacraft_birch_planks_woodenpath1",
            "hananacraft_dark_oak_planks_woodenpath1",
            "hananacraft_oak_planks_woodenpath1",
            "hananacraft_spruce_planks_woodenpath1",
            "hananacraft_woodenpath1",
            "hananacraft_acacia_planks_woodenpath2",
            "hananacraft_birch_planks_woodenpath2",
            "hananacraft_dark_oak_planks_woodenpath2",
            "hananacraft_oak_planks_woodenpath2",
            "hananacraft_spruce_planks_woodenpath2",
            "hananacraft_woodenpath2",
            "hananacraft_acacia_planks_woodenpath3",
            "hananacraft_birch_planks_woodenpath3",
            "hananacraft_dark_oak_planks_woodenpath3",
            "hananacraft_oak_planks_woodenpath3",
            "hananacraft_spruce_planks_woodenpath3",
            "hananacraft_woodenpath3",
            "hananacraft_brown_wool_1_rug",
            "hananacraft_brown_wool_2_rug",
            "hananacraft_brown_wool_3_rug",
            "hananacraft_brown_wool_4_rug",
            "hananacraft_green_wool_1_rug",
            "hananacraft_green_wool_2_rug",
            "hananacraft_green_wool_3_rug",
            "hananacraft_green_wool_4_rug",
            "hananacraft_red_wool_1_rug",
            "hananacraft_red_wool_2_rug",
            "hananacraft_red_wool_3_rug",
            "hananacraft_red_wool_4_rug",
            "hananacraft_acacia_planks_3_floorshelf",
            "hananacraft_acacia_planks_3_gfloorshelf",
            "hananacraft_birch_planks_3_floorshelf",
            "hananacraft_birch_planks_3_wfloorshelf",
            "hananacraft_darkoak_planks_3_bfloorshelf",
            "hananacraft_darkoak_planks_3_floorshelf",
            "hananacraft_doublefloorshelf1",
            "hananacraft_jungle_planks_3_floorshelf",
            "hananacraft_oak_planks_3_floorshelf",
            "hananacraft_spruce_planks_3_floorshelf",
            "hananacraft_acacia_planks_4_floorshelf",
            "hananacraft_acacia_planks_4_gfloorshelf",
            "hananacraft_birch_planks_4_floorshelf",
            "hananacraft_birch_planks_4_wfloorshelf",
            "hananacraft_darkoak_planks_4_bfloorshelf",
            "hananacraft_darkoak_planks_4_floorshelf",
            "hananacraft_doublefloorshelf2",
            "hananacraft_jungle_planks_4_floorshelf",
            "hananacraft_oak_planks_4_floorshelf",
            "hananacraft_spruce_planks_4_floorshelf",
            "hananacraft_acacia_planks_3_gwallshelf",
            "hananacraft_acacia_planks_3_wallshelf",
            "hananacraft_birch_planks_3_wallshelf",
            "hananacraft_birch_planks_3_wwallshelf",
            "hananacraft_darkoak_planks_3_bwallshelf",
            "hananacraft_darkoak_planks_3_wallshelf",
            "hananacraft_doublewallshelf1",
            "hananacraft_jungle_planks_3_wallshelf",
            "hananacraft_oak_planks_3_wallshelf",
            "hananacraft_spruce_planks_3_wallshelf",
            "hananacraft_acacia_planks_4_gwallshelf",
            "hananacraft_acacia_planks_4_wallshelf",
            "hananacraft_birch_planks_4_wallshelf",
            "hananacraft_birch_planks_4_wwallshelf",
            "hananacraft_darkoak_planks_4_bwallshelf",
            "hananacraft_darkoak_planks_4_wallshelf",
            "hananacraft_doublewallshelf2",
            "hananacraft_jungle_planks_4_wallshelf",
            "hananacraft_oak_planks_4_wallshelf",
            "hananacraft_spruce_planks_4_wallshelf",
            "hananacraft_acacia_planks_2_floorshelf",
            "hananacraft_acacia_planks_2_gfloorshelf",
            "hananacraft_birch_planks_2_floorshelf",
            "hananacraft_birch_planks_2_wfloorshelf",
            "hananacraft_darkoak_planks_2_bfloorshelf",
            "hananacraft_darkoak_planks_2_floorshelf",
            "hananacraft_floorshelf2",
            "hananacraft_jungle_planks_2_floorshelf",
            "hananacraft_oak_planks_2_floorshelf",
            "hananacraft_spruce_planks_2_floorshelf",
            "hananacraft_acacia_planks_1_floorshelf",
            "hananacraft_acacia_planks_1_gfloorshelf",
            "hananacraft_birch_planks_1_floorshelf",
            "hananacraft_birch_planks_1_wfloorshelf",
            "hananacraft_darkoak_planks_1_bfloorshelf",
            "hananacraft_darkoak_planks_1_floorshelf",
            "hananacraft_floorshelf",
            "hananacraft_jungle_planks_1_floorshelf",
            "hananacraft_oak_planks_1_floorshelf",
            "hananacraft_spruce_planks_1_floorshelf",
            "hananacraft_acacia_planks_2_gwallshelf",
            "hananacraft_acacia_planks_2_wallshelf",
            "hananacraft_birch_planks_2_wallshelf",
            "hananacraft_birch_planks_2_wwallshelf",
            "hananacraft_darkoak_planks_2_bwallshelf",
            "hananacraft_darkoak_planks_2_wallshelf",
            "hananacraft_jungle_planks_2_wallshelf",
            "hananacraft_oak_planks_2_wallshelf",
            "hananacraft_spruce_planks_2_wallshelf",
            "hananacraft_wallshelf2",
            "hananacraft_acacia_planks_1_gwallshelf",
            "hananacraft_acacia_planks_1_wallshelf",
            "hananacraft_birch_planks_1_wallshelf",
            "hananacraft_birch_planks_1_wwallshelf",
            "hananacraft_darkoak_planks_1_bwallshelf",
            "hananacraft_darkoak_planks_1_wallshelf",
            "hananacraft_jungle_planks_1_wallshelf",
            "hananacraft_oak_planks_1_wallshelf",
            "hananacraft_spruce_planks_1_wallshelf",
            "hananacraft_wallshelf",
            "hananacraft_black_wool_1_birchcsofa",
            "hananacraft_black_wool_1_oakcsofa",
            "hananacraft_black_wool_1_sprucecsofa",
            "hananacraft_blue_wool_1_birchcsofa",
            "hananacraft_blue_wool_1_oakcsofa",
            "hananacraft_blue_wool_1_sprucecsofa",
            "hananacraft_brown_wool_1_birchcsofa",
            "hananacraft_brown_wool_1_oakcsofa",
            "hananacraft_brown_wool_1_sprucecsofa",
            "hananacraft_cyan_wool_1_birchcsofa",
            "hananacraft_cyan_wool_1_oakcsofa",
            "hananacraft_cyan_wool_1_sprucecsofa",
            "hananacraft_gray_wool_1_birchcsofa",
            "hananacraft_gray_wool_1_oakcsofa",
            "hananacraft_gray_wool_1_sprucecsofa",
            "hananacraft_green_wool_1_birchcsofa",
            "hananacraft_green_wool_1_oakcsofa",
            "hananacraft_green_wool_1_sprucecsofa",
            "hananacraft_light_blue_wool_1_birchcsofa",
            "hananacraft_light_blue_wool_1_oakcsofa",
            "hananacraft_light_blue_wool_1_sprucecsofa",
            "hananacraft_light_gray_wool_1_birchcsofa",
            "hananacraft_light_gray_wool_1_oakcsofa",
            "hananacraft_light_gray_wool_1_sprucecsofa",
            "hananacraft_lime_wool_1_birchcsofa",
            "hananacraft_lime_wool_1_oakcsofa",
            "hananacraft_lime_wool_1_sprucecsofa",
            "hananacraft_magenta_wool_1_birchcsofa",
            "hananacraft_magenta_wool_1_oakcsofa",
            "hananacraft_magenta_wool_1_sprucecsofa",
            "hananacraft_orange_wool_1_birchcsofa",
            "hananacraft_orange_wool_1_oakcsofa",
            "hananacraft_orange_wool_1_sprucecsofa",
            "hananacraft_pink_wool_1_birchcsofa",
            "hananacraft_pink_wool_1_oakcsofa",
            "hananacraft_pink_wool_1_sprucecsofa",
            "hananacraft_purple_wool_1_birchcsofa",
            "hananacraft_purple_wool_1_oakcsofa",
            "hananacraft_purple_wool_1_sprucecsofa",
            "hananacraft_red_wool_1_birchcsofa",
            "hananacraft_red_wool_1_oakcsofa",
            "hananacraft_red_wool_1_sprucecsofa",
            "hananacraft_white_wool_1_birchcsofa",
            "hananacraft_white_wool_1_oakcsofa",
            "hananacraft_white_wool_1_sprucecsofa",
            "hananacraft_yellow_wool_1_birchcsofa",
            "hananacraft_yellow_wool_1_oakcsofa",
            "hananacraft_yellow_wool_1_sprucecsofa",
            "hananacraft_black_wool_1_birchlsofa",
            "hananacraft_black_wool_1_oaklsofa",
            "hananacraft_black_wool_1_sprucelsofa",
            "hananacraft_blue_wool_1_birchlsofa",
            "hananacraft_blue_wool_1_oaklsofa",
            "hananacraft_blue_wool_1_sprucelsofa",
            "hananacraft_brown_wool_1_birchlsofa",
            "hananacraft_brown_wool_1_oaklsofa",
            "hananacraft_brown_wool_1_sprucelsofa",
            "hananacraft_cyan_wool_1_birchlsofa",
            "hananacraft_cyan_wool_1_oaklsofa",
            "hananacraft_cyan_wool_1_sprucelsofa",
            "hananacraft_gray_wool_1_birchlsofa",
            "hananacraft_gray_wool_1_oaklsofa",
            "hananacraft_gray_wool_1_sprucelsofa",
            "hananacraft_green_wool_1_birchlsofa",
            "hananacraft_green_wool_1_oaklsofa",
            "hananacraft_green_wool_1_sprucelsofa",
            "hananacraft_light_blue_wool_1_birchlsofa",
            "hananacraft_light_blue_wool_1_oaklsofa",
            "hananacraft_light_blue_wool_1_sprucelsofa",
            "hananacraft_light_gray_wool_1_birchlsofa",
            "hananacraft_light_gray_wool_1_oaklsofa",
            "hananacraft_light_gray_wool_1_sprucelsofa",
            "hananacraft_lime_wool_1_birchlsofa",
            "hananacraft_lime_wool_1_oaklsofa",
            "hananacraft_lime_wool_1_sprucelsofa",
            "hananacraft_magenta_wool_1_birchlsofa",
            "hananacraft_magenta_wool_1_oaklsofa",
            "hananacraft_magenta_wool_1_sprucelsofa",
            "hananacraft_orange_wool_1_birchlsofa",
            "hananacraft_orange_wool_1_oaklsofa",
            "hananacraft_orange_wool_1_sprucelsofa",
            "hananacraft_pink_wool_1_birchlsofa",
            "hananacraft_pink_wool_1_oaklsofa",
            "hananacraft_pink_wool_1_sprucelsofa",
            "hananacraft_purple_wool_1_birchlsofa",
            "hananacraft_purple_wool_1_oaklsofa",
            "hananacraft_purple_wool_1_sprucelsofa",
            "hananacraft_red_wool_1_birchlsofa",
            "hananacraft_red_wool_1_oaklsofa",
            "hananacraft_red_wool_1_sprucelsofa",
            "hananacraft_white_wool_1_birchlsofa",
            "hananacraft_white_wool_1_oaklsofa",
            "hananacraft_white_wool_1_sprucelsofa",
            "hananacraft_yellow_wool_1_birchlsofa",
            "hananacraft_yellow_wool_1_oaklsofa",
            "hananacraft_yellow_wool_1_sprucelsofa",
            "hananacraft_black_wool_1_birchmsofa",
            "hananacraft_black_wool_1_oakmsofa",
            "hananacraft_black_wool_1_sprucemsofa",
            "hananacraft_blue_wool_1_birchmsofa",
            "hananacraft_blue_wool_1_oakmsofa",
            "hananacraft_blue_wool_1_sprucemsofa",
            "hananacraft_brown_wool_1_birchmsofa",
            "hananacraft_brown_wool_1_oakmsofa",
            "hananacraft_brown_wool_1_sprucemsofa",
            "hananacraft_cyan_wool_1_birchmsofa",
            "hananacraft_cyan_wool_1_oakmsofa",
            "hananacraft_cyan_wool_1_sprucemsofa",
            "hananacraft_gray_wool_1_birchmsofa",
            "hananacraft_gray_wool_1_oakmsofa",
            "hananacraft_gray_wool_1_sprucemsofa",
            "hananacraft_green_wool_1_birchmsofa",
            "hananacraft_green_wool_1_oakmsofa",
            "hananacraft_green_wool_1_sprucemsofa",
            "hananacraft_light_blue_wool_1_birchmsofa",
            "hananacraft_light_blue_wool_1_oakmsofa",
            "hananacraft_light_blue_wool_1_sprucemsofa",
            "hananacraft_light_gray_wool_1_birchmsofa",
            "hananacraft_light_gray_wool_1_oakmsofa",
            "hananacraft_light_gray_wool_1_sprucemsofa",
            "hananacraft_lime_wool_1_birchmsofa",
            "hananacraft_lime_wool_1_oakmsofa",
            "hananacraft_lime_wool_1_sprucemsofa",
            "hananacraft_magenta_wool_1_birchmsofa",
            "hananacraft_magenta_wool_1_oakmsofa",
            "hananacraft_magenta_wool_1_sprucemsofa",
            "hananacraft_orange_wool_1_birchmsofa",
            "hananacraft_orange_wool_1_oakmsofa",
            "hananacraft_orange_wool_1_sprucemsofa",
            "hananacraft_pink_wool_1_birchmsofa",
            "hananacraft_pink_wool_1_oakmsofa",
            "hananacraft_pink_wool_1_sprucemsofa",
            "hananacraft_purple_wool_1_birchmsofa",
            "hananacraft_purple_wool_1_oakmsofa",
            "hananacraft_purple_wool_1_sprucemsofa",
            "hananacraft_red_wool_1_birchmsofa",
            "hananacraft_red_wool_1_oakmsofa",
            "hananacraft_red_wool_1_sprucemsofa",
            "hananacraft_white_wool_1_birchmsofa",
            "hananacraft_white_wool_1_oakmsofa",
            "hananacraft_white_wool_1_sprucemsofa",
            "hananacraft_yellow_wool_1_birchmsofa",
            "hananacraft_yellow_wool_1_oakmsofa",
            "hananacraft_yellow_wool_1_sprucemsofa",
            "hananacraft_black_wool_1_birchrsofa",
            "hananacraft_black_wool_1_oakrsofa",
            "hananacraft_black_wool_1_sprucersofa",
            "hananacraft_blue_wool_1_birchrsofa",
            "hananacraft_blue_wool_1_oakrsofa",
            "hananacraft_blue_wool_1_sprucersofa",
            "hananacraft_brown_wool_1_birchrsofa",
            "hananacraft_brown_wool_1_oakrsofa",
            "hananacraft_brown_wool_1_sprucersofa",
            "hananacraft_cyan_wool_1_birchrsofa",
            "hananacraft_cyan_wool_1_oakrsofa",
            "hananacraft_cyan_wool_1_sprucersofa",
            "hananacraft_gray_wool_1_birchrsofa",
            "hananacraft_gray_wool_1_oakrsofa",
            "hananacraft_gray_wool_1_sprucersofa",
            "hananacraft_green_wool_1_birchrsofa",
            "hananacraft_green_wool_1_oakrsofa",
            "hananacraft_green_wool_1_sprucersofa",
            "hananacraft_light_blue_wool_1_birchrsofa",
            "hananacraft_light_blue_wool_1_oakrsofa",
            "hananacraft_light_blue_wool_1_sprucersofa",
            "hananacraft_light_gray_wool_1_birchrsofa",
            "hananacraft_light_gray_wool_1_oakrsofa",
            "hananacraft_light_gray_wool_1_sprucersofa",
            "hananacraft_lime_wool_1_birchrsofa",
            "hananacraft_lime_wool_1_oakrsofa",
            "hananacraft_lime_wool_1_sprucersofa",
            "hananacraft_magenta_wool_1_birchrsofa",
            "hananacraft_magenta_wool_1_oakrsofa",
            "hananacraft_magenta_wool_1_sprucersofa",
            "hananacraft_orange_wool_1_birchrsofa",
            "hananacraft_orange_wool_1_oakrsofa",
            "hananacraft_orange_wool_1_sprucersofa",
            "hananacraft_pink_wool_1_birchrsofa",
            "hananacraft_pink_wool_1_oakrsofa",
            "hananacraft_pink_wool_1_sprucersofa",
            "hananacraft_purple_wool_1_birchrsofa",
            "hananacraft_purple_wool_1_oakrsofa",
            "hananacraft_purple_wool_1_sprucersofa",
            "hananacraft_red_wool_1_birchrsofa",
            "hananacraft_red_wool_1_oakrsofa",
            "hananacraft_red_wool_1_sprucersofa",
            "hananacraft_white_wool_1_birchrsofa",
            "hananacraft_white_wool_1_oakrsofa",
            "hananacraft_white_wool_1_sprucersofa",
            "hananacraft_yellow_wool_1_birchrsofa",
            "hananacraft_yellow_wool_1_oakrsofa",
            "hananacraft_yellow_wool_1_sprucersofa",
            "hananacraft_black_wool_1_birchssofa",
            "hananacraft_black_wool_1_oakssofa",
            "hananacraft_black_wool_1_sprucessofa",
            "hananacraft_blue_wool_1_birchssofa",
            "hananacraft_blue_wool_1_oakssofa",
            "hananacraft_blue_wool_1_sprucessofa",
            "hananacraft_brown_wool_1_birchssofa",
            "hananacraft_brown_wool_1_oakssofa",
            "hananacraft_brown_wool_1_sprucessofa",
            "hananacraft_cyan_wool_1_birchssofa",
            "hananacraft_cyan_wool_1_oakssofa",
            "hananacraft_cyan_wool_1_sprucessofa",
            "hananacraft_gray_wool_1_birchssofa",
            "hananacraft_gray_wool_1_oakssofa",
            "hananacraft_gray_wool_1_sprucessofa",
            "hananacraft_green_wool_1_birchssofa",
            "hananacraft_green_wool_1_oakssofa",
            "hananacraft_green_wool_1_sprucessofa",
            "hananacraft_light_blue_wool_1_birchssofa",
            "hananacraft_light_blue_wool_1_oakssofa",
            "hananacraft_light_blue_wool_1_sprucessofa",
            "hananacraft_light_gray_wool_1_birchssofa",
            "hananacraft_light_gray_wool_1_oakssofa",
            "hananacraft_light_gray_wool_1_sprucessofa",
            "hananacraft_lime_wool_1_birchssofa",
            "hananacraft_lime_wool_1_oakssofa",
            "hananacraft_lime_wool_1_sprucessofa",
            "hananacraft_magenta_wool_1_birchssofa",
            "hananacraft_magenta_wool_1_oakssofa",
            "hananacraft_magenta_wool_1_sprucessofa",
            "hananacraft_orange_wool_1_birchssofa",
            "hananacraft_orange_wool_1_oakssofa",
            "hananacraft_orange_wool_1_sprucessofa",
            "hananacraft_pink_wool_1_birchssofa",
            "hananacraft_pink_wool_1_oakssofa",
            "hananacraft_pink_wool_1_sprucessofa",
            "hananacraft_purple_wool_1_birchssofa",
            "hananacraft_purple_wool_1_oakssofa",
            "hananacraft_purple_wool_1_sprucessofa",
            "hananacraft_red_wool_1_birchssofa",
            "hananacraft_red_wool_1_oakssofa",
            "hananacraft_red_wool_1_sprucessofa",
            "hananacraft_white_wool_1_birchssofa",
            "hananacraft_white_wool_1_oakssofa",
            "hananacraft_white_wool_1_sprucessofa",
            "hananacraft_yellow_wool_1_birchssofa",
            "hananacraft_yellow_wool_1_oakssofa",
            "hananacraft_yellow_wool_1_sprucessofa",
            "hananacraft_brown_wool_2_birchcsofa",
            "hananacraft_brown_wool_2_oakcsofa",
            "hananacraft_brown_wool_2_sprucecsofa",
            "hananacraft_green_wool_2_birchcsofa",
            "hananacraft_green_wool_2_oakcsofa",
            "hananacraft_green_wool_2_sprucecsofa",
            "hananacraft_red_wool_2_birchcsofa",
            "hananacraft_red_wool_2_oakcsofa",
            "hananacraft_red_wool_2_sprucecsofa",
            "hananacraft_brown_wool_2_birchlsofa",
            "hananacraft_brown_wool_2_oaklsofa",
            "hananacraft_brown_wool_2_sprucelsofa",
            "hananacraft_green_wool_2_birchlsofa",
            "hananacraft_green_wool_2_oaklsofa",
            "hananacraft_green_wool_2_sprucelsofa",
            "hananacraft_red_wool_2_birchlsofa",
            "hananacraft_red_wool_2_oaklsofa",
            "hananacraft_red_wool_2_sprucelsofa",
            "hananacraft_brown_wool_2_birchmsofa",
            "hananacraft_brown_wool_2_oakmsofa",
            "hananacraft_brown_wool_2_sprucemsofa",
            "hananacraft_green_wool_2_birchmsofa",
            "hananacraft_green_wool_2_oakmsofa",
            "hananacraft_green_wool_2_sprucemsofa",
            "hananacraft_red_wool_2_birchmsofa",
            "hananacraft_red_wool_2_oakmsofa",
            "hananacraft_red_wool_2_sprucemsofa",
            "hananacraft_brown_wool_2_birchrsofa",
            "hananacraft_brown_wool_2_oakrsofa",
            "hananacraft_brown_wool_2_sprucersofa",
            "hananacraft_green_wool_2_birchrsofa",
            "hananacraft_green_wool_2_oakrsofa",
            "hananacraft_green_wool_2_sprucersofa",
            "hananacraft_red_wool_2_birchrsofa",
            "hananacraft_red_wool_2_oakrsofa",
            "hananacraft_red_wool_2_sprucersofa",
            "hananacraft_brown_wool_2_birchssofa",
            "hananacraft_brown_wool_2_oakssofa",
            "hananacraft_brown_wool_2_sprucessofa",
            "hananacraft_green_wool_2_birchssofa",
            "hananacraft_green_wool_2_oakssofa",
            "hananacraft_green_wool_2_sprucessofa",
            "hananacraft_red_wool_2_birchssofa",
            "hananacraft_red_wool_2_oakssofa",
            "hananacraft_red_wool_2_sprucessofa",
            "hananacraft_brown_wool_3_birchcsofa",
            "hananacraft_brown_wool_3_oakcsofa",
            "hananacraft_brown_wool_3_sprucecsofa",
            "hananacraft_green_wool_3_birchcsofa",
            "hananacraft_green_wool_3_oakcsofa",
            "hananacraft_green_wool_3_sprucecsofa",
            "hananacraft_red_wool_3_birchcsofa",
            "hananacraft_red_wool_3_oakcsofa",
            "hananacraft_red_wool_3_sprucecsofa",
            "hananacraft_brown_wool_3_birchlsofa",
            "hananacraft_brown_wool_3_oaklsofa",
            "hananacraft_brown_wool_3_sprucelsofa",
            "hananacraft_green_wool_3_birchlsofa",
            "hananacraft_green_wool_3_oaklsofa",
            "hananacraft_green_wool_3_sprucelsofa",
            "hananacraft_red_wool_3_birchlsofa",
            "hananacraft_red_wool_3_oaklsofa",
            "hananacraft_red_wool_3_sprucelsofa",
            "hananacraft_brown_wool_3_birchmsofa",
            "hananacraft_brown_wool_3_oakmsofa",
            "hananacraft_brown_wool_3_sprucemsofa",
            "hananacraft_green_wool_3_birchmsofa",
            "hananacraft_green_wool_3_oakmsofa",
            "hananacraft_green_wool_3_sprucemsofa",
            "hananacraft_red_wool_3_birchmsofa",
            "hananacraft_red_wool_3_oakmsofa",
            "hananacraft_red_wool_3_sprucemsofa",
            "hananacraft_brown_wool_3_birchrsofa",
            "hananacraft_brown_wool_3_oakrsofa",
            "hananacraft_brown_wool_3_sprucersofa",
            "hananacraft_green_wool_3_birchrsofa",
            "hananacraft_green_wool_3_oakrsofa",
            "hananacraft_green_wool_3_sprucersofa",
            "hananacraft_red_wool_3_birchrsofa",
            "hananacraft_red_wool_3_oakrsofa",
            "hananacraft_red_wool_3_sprucersofa",
            "hananacraft_brown_wool_3_birchssofa",
            "hananacraft_brown_wool_3_oakssofa",
            "hananacraft_brown_wool_3_sprucessofa",
            "hananacraft_green_wool_3_birchssofa",
            "hananacraft_green_wool_3_oakssofa",
            "hananacraft_green_wool_3_sprucessofa",
            "hananacraft_red_wool_3_birchssofa",
            "hananacraft_red_wool_3_oakssofa",
            "hananacraft_red_wool_3_sprucessofa",
            "hananacraft_acacia_planks_stairs1",
            "hananacraft_birch_planks_stairs1",
            "hananacraft_oak_planks_stairs1",
            "hananacraft_spruce_planks_stairs1",
            "hananacraft_stairs1",
            "hananacraft_acacia_planks_stairs2",
            "hananacraft_birch_planks_stairs2",
            "hananacraft_oak_planks_stairs2",
            "hananacraft_spruce_planks_stairs2",
            "hananacraft_black_carpet_1_stairs",
            "hananacraft_blue_carpet_1_stairs",
            "hananacraft_brown_carpet_1_stairs",
            "hananacraft_cyan_carpet_1_stairs",
            "hananacraft_gray_carpet_1_stairs",
            "hananacraft_green_carpet_1_stairs",
            "hananacraft_light_blue_carpet_1_stairs",
            "hananacraft_light_gray_carpet_1_stairs",
            "hananacraft_lime_carpet_1_stairs",
            "hananacraft_magenta_carpet_1_stairs",
            "hananacraft_orange_carpet_1_stairs",
            "hananacraft_pink_carpet_1_stairs",
            "hananacraft_purple_carpet_1_stairs",
            "hananacraft_red_carpet_1_stairs",
            "hananacraft_white_carpet_1_stairs",
            "hananacraft_yellow_carpet_1_stairs",
            "hananacraft_acacia_planks_gstool1",
            "hananacraft_acacia_planks_stool1",
            "hananacraft_birch_planks_stool1",
            "hananacraft_birch_planks_wstool1",
            "hananacraft_darkoak_planks_bstool1",
            "hananacraft_darkoak_planks_stool1",
            "hananacraft_jungle_planks_stool1",
            "hananacraft_oak_planks_stool1",
            "hananacraft_spruce_planks_stool1",
            "hananacraft_stool1",
            "hananacraft_acacia_planks_gstool2",
            "hananacraft_acacia_planks_stool2",
            "hananacraft_birch_planks_stool2",
            "hananacraft_birch_planks_wstool2",
            "hananacraft_darkoak_planks_bstool2",
            "hananacraft_darkoak_planks_stool2",
            "hananacraft_jungle_planks_stool2",
            "hananacraft_oak_planks_stool2",
            "hananacraft_spruce_planks_stool2",
            "hananacraft_stool2",
            "hananacraft_acacia_planks_gstool3",
            "hananacraft_acacia_planks_stool3",
            "hananacraft_birch_planks_stool3",
            "hananacraft_birch_planks_wstool3",
            "hananacraft_darkoak_planks_bstool3",
            "hananacraft_darkoak_planks_stool3",
            "hananacraft_jungle_planks_stool3",
            "hananacraft_oak_planks_stool3",
            "hananacraft_spruce_planks_stool3",
            "hananacraft_stool3",
            "hananacraft_brown_wool_stool4",
            "hananacraft_green_wool_stool4",
            "hananacraft_stool4",
            "hananacraft_brown_wool_stool5",
            "hananacraft_green_wool_stool5",
            "hananacraft_stool5",
            "hananacraft_mushstool",
            "hananacraft_red_mushroom_mushstool",
            "hananacraft_smooth_stone_stool6",
            "hananacraft_stool6",
            "hananacraft_black_wool_1_tablecloth",
            "hananacraft_blue_wool_1_tablecloth",
            "hananacraft_brown_wool_1_tablecloth",
            "hananacraft_cyan_wool_1_tablecloth",
            "hananacraft_gray_wool_1_tablecloth",
            "hananacraft_green_wool_1_tablecloth",
            "hananacraft_light_blue_wool_1_tablecloth",
            "hananacraft_light_gray_wool_1_tablecloth",
            "hananacraft_lime_wool_1_tablecloth",
            "hananacraft_magenta_wool_1_tablecloth",
            "hananacraft_orange_wool_1_tablecloth",
            "hananacraft_pink_wool_1_tablecloth",
            "hananacraft_purple_wool_1_tablecloth",
            "hananacraft_red_wool_1_tablecloth",
            "hananacraft_white_wool_1_tablecloth",
            "hananacraft_yellow_wool_1_tablecloth",
            "hananacraft_black_wool_2_tablecloth",
            "hananacraft_blue_wool_2_tablecloth",
            "hananacraft_brown_wool_2_tablecloth",
            "hananacraft_cyan_wool_2_tablecloth",
            "hananacraft_gray_wool_2_tablecloth",
            "hananacraft_green_wool_2_tablecloth",
            "hananacraft_light_blue_wool_2_tablecloth",
            "hananacraft_light_gray_wool_2_tablecloth",
            "hananacraft_lime_wool_2_tablecloth",
            "hananacraft_magenta_wool_2_tablecloth",
            "hananacraft_orange_wool_2_tablecloth",
            "hananacraft_pink_wool_2_tablecloth",
            "hananacraft_purple_wool_2_tablecloth",
            "hananacraft_red_wool_2_tablecloth",
            "hananacraft_white_wool_2_tablecloth",
            "hananacraft_yellow_wool_2_tablecloth",
            "hananacraft_brown_wool_3_tablecloth",
            "hananacraft_green_wool_3_tablecloth",
            "hananacraft_red_wool_3_tablecloth",
            "hananacraft_brown_wool_4_tablecloth",
            "hananacraft_brown_wool_5_tablecloth",
            "hananacraft_green_wool_4_tablecloth",
            "hananacraft_green_wool_5_tablecloth",
            "hananacraft_red_wool_4_tablecloth",
            "hananacraft_red_wool_5_tablecloth",
            "hananacraft_iron_ingot_1_goldtap",
            "hananacraft_iron_ingot_1_silvertap",
            "hananacraft_iron_ingot_1_steeltap",
            "hananacraft_iron_ingot_2_goldtap",
            "hananacraft_iron_ingot_2_silvertap",
            "hananacraft_iron_ingot_2_steeltap",
            "hananacraft_iron_ingot_3_goldtap",
            "hananacraft_iron_ingot_3_silvertap",
            "hananacraft_iron_ingot_3_steeltap",
            "hananacraft_leather_boots_1_shoes",
            "hananacraft_leather_boots_2_shoes",
            "hananacraft_leather_boots_3_shoes",
            // END GENERATED IMPORTED IDS
    };

    private void registerImportedPacks() {
        for (String id : IMPORTED_IDS) {
            DeferredBlock<Block> block = BLOCKS.register(id, () -> new ModelShapeBlock(id, SHARED_BLOCK_PROPS));
            ITEMS.register(id, () -> new BlockItem(block.get(), SHARED_ITEM_PROPS));
        }
        registerImportedTab("ghoulcraft_furniture", "Ghoulcraft Furniture");
        registerImportedTab("ghoulcraft_garden", "Ghoulcraft Garden");
        registerImportedTab("garden_breeze", "Garden Breeze");
        registerImportedTab("hananacraft", "Hananacraft");
    }

    private void registerImportedTab(String pack, String title) {
        CREATIVE_TABS.register(pack, () -> CreativeModeTab.builder()
                .title(Component.literal(title))
                .icon(() -> Items.STICK.getDefaultInstance())
                .build());
    }

    private void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        String tab = event.getTabKey().location().getPath();
        if (!event.getTabKey().location().getNamespace().equals(MODID)) return;
        if (!tab.equals("blocks") && !tab.equals("ghoulcraft_furniture")
                && !tab.equals("ghoulcraft_garden") && !tab.equals("garden_breeze")
                && !tab.equals("hananacraft")) return;
        for (var entry : ITEMS.getEntries()) {
            String id = entry.getId().getPath();
            boolean imported = id.startsWith("ghoulcraft_furniture_")
                    || id.startsWith("ghoulcraft_garden_")
                    || id.startsWith("garden_breeze_") || id.startsWith("hananacraft_");
            if (tab.equals("blocks") ? !imported : id.startsWith(tab + "_")) {
                event.accept(entry.get());
            }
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
