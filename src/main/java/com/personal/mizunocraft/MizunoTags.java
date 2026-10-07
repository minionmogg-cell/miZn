package com.personal.mizunocraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

/** Player editable tags used by content frames. */
final class MizunoTags {
    private MizunoTags() { }
    static final TagKey<Item> DISPLAY_CONTENT = TagKey.create(
            Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, "display_content"));
}
