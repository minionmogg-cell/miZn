package com.personal.mizunocraft;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;

/** Placeable bed frame; its inserted bed lives in a block entity. */
public final class BedFrameItem extends BlockItem {
    public BedFrameItem(Block frameBlock, Properties properties) {
        super(frameBlock, properties);
    }
}
