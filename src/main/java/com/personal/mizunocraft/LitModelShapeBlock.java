package com.personal.mizunocraft;

import net.minecraft.world.level.block.state.BlockBehaviour;

/** Decorative lamp/lantern with vanilla full-bright light emission. */
public final class LitModelShapeBlock extends ModelShapeBlock {
    public LitModelShapeBlock(String id, BlockBehaviour.Properties properties) {
        super(id, properties.lightLevel(state -> 15));
    }
}
