package com.personal.cherryhearth.registry;

import com.personal.cherryhearth.CherryHearth;
import com.personal.cherryhearth.blockentity.CabinetBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class CherryBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> TYPES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CherryHearth.MOD_ID);
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CabinetBlockEntity>> CABINET = TYPES.register("cabinet", () -> BlockEntityType.Builder.of(CabinetBlockEntity::new, CherryBlocks.CABINET.get()).build(null));
    private CherryBlockEntities() {}
    public static void register(IEventBus bus) { TYPES.register(bus); }
}
