package com.personal.cherryhearth.registry;

import com.personal.cherryhearth.CherryHearth;
import com.personal.cherryhearth.block.CabinetBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

public final class CherryBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(CherryHearth.MOD_ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CherryHearth.MOD_ID);
    public static final DeferredBlock<Block> CABINET = BLOCKS.register("cabinet", () -> new CabinetBlock(BlockBehaviour.Properties.of().strength(2.0F).sound(SoundType.WOOD)));
    public static final DeferredItem<BlockItem> CABINET_ITEM = ITEMS.register("cabinet", () -> new BlockItem(CABINET.get(), new Item.Properties()));
    private CherryBlocks() {}
    public static void register(IEventBus bus) { BLOCKS.register(bus); ITEMS.register(bus); }
}
