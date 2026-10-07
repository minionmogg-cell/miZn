package com.personal.mizunocraft;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

final class DecorWorkbenchNetwork {
    public record Select(ResourceLocation block) implements CustomPacketPayload {
        public static final Type<Select> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(MizunoCraft.MODID, "decor_select"));
        public static final StreamCodec<RegistryFriendlyByteBuf, Select> CODEC = StreamCodec.composite(ResourceLocation.STREAM_CODEC, Select::block, Select::new);
        @Override public Type<Select> type() { return TYPE; }
    }
    static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(Select.TYPE, Select.CODEC, (payload, context) -> context.enqueueWork(() -> {
            if (context.player() instanceof ServerPlayer player && player.containerMenu instanceof DecorWorkbenchMenu menu)
                menu.craft(player, payload.block());
        }));
    }
}
