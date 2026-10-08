package com.personal.marcraft;
import java.util.Arrays;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
final class FurnitureRegistration {
    private static final DeferredRegister<BlockEntityType<?>> TILES=DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE,MarcraftAddon.MODID);
    static final DeferredHolder<BlockEntityType<?>,BlockEntityType<TrayBlockEntity>> TRAY=TILES.register("tray",()->
        BlockEntityType.Builder.of(TrayBlockEntity::new,Arrays.stream(new String[]{"tray_rack","tray_rack_dual_a","tray_rack_dual_b"})
        .map(id->BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(MarcraftAddon.MODID,id))).toArray(Block[]::new)).build(null));
    private static final DeferredRegister<EntityType<?>> ENTITIES=DeferredRegister.create(Registries.ENTITY_TYPE,MarcraftAddon.MODID);
    static final DeferredHolder<EntityType<?>,EntityType<DaybedSeatEntity>> SEAT=ENTITIES.register("daybed_seat",()->
        EntityType.Builder.<DaybedSeatEntity>of(DaybedSeatEntity::new,MobCategory.MISC).sized(.01F,.01F)
        .clientTrackingRange(8).updateInterval(20).noSave().noSummon().build("marcraftaddon:daybed_seat"));
    static void register(IEventBus bus){TILES.register(bus);ENTITIES.register(bus);bus.addListener(FurnitureNetwork::register);}
}
