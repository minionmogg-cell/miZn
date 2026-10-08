package com.personal.freshcit;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

final class CropFrameRegistration {
    private static final DeferredRegister<BlockEntityType<?>> TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, FreshCitAddon.MODID);
    static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CropFrameBlockEntity>> TYPE = TYPES.register("crop_frame",
        () -> BlockEntityType.Builder.of(CropFrameBlockEntity::new,
            BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(FreshCitAddon.MODID, "crop_frame_1"))).build(null));
    static void register(IEventBus bus) { TYPES.register(bus); }
}
