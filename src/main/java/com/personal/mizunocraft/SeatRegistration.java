package com.personal.mizunocraft;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

final class SeatRegistration {
    private static final DeferredRegister<EntityType<?>> TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MizunoCraft.MODID);
    static final DeferredHolder<EntityType<?>, EntityType<SeatEntity>> SEAT = TYPES.register("seat", () ->
            EntityType.Builder.<SeatEntity>of(SeatEntity::new, MobCategory.MISC)
                    .sized(.01F, .01F).clientTrackingRange(8).updateInterval(20)
                    .noSave().noSummon().build("mizunocraft:seat"));
    static void register(IEventBus bus) { TYPES.register(bus); }
}
