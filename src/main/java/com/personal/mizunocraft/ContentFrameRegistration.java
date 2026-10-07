package com.personal.mizunocraft;

import java.util.ArrayList;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

final class ContentFrameRegistration {
    private static final DeferredRegister<BlockEntityType<?>> TYPES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, MizunoCraft.MODID);
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<ContentFrameBlockEntity>> TYPE =
            TYPES.register("content_frame", () -> BlockEntityType.Builder.of(ContentFrameBlockEntity::new, blocks()).build(null));

    private static Block[] blocks() {
        var result = new ArrayList<Block>();
        for (var entry : BuiltInRegistries.BLOCK) {
            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(entry);
            if (id.getNamespace().equals(MizunoCraft.MODID) && (ContentFrameIds.contains(id.getPath()) || ContentFrameIds.bed(id.getPath()))) result.add(entry);
        }
        return result.toArray(Block[]::new);
    }

    static void register(IEventBus bus) { TYPES.register(bus); }
}
