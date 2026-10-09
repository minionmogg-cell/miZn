package com.personal.mizunocraft;

import net.minecraft.world.level.block.state.BlockState;

/** Optional block hook used by the rotation key for addon-specific orientations. */
public interface RotatableBlock {
    BlockState rotateForKey(BlockState state, boolean diagonal);
}
