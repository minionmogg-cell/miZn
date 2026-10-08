package com.personal.marcraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
final class FurnitureNetwork {
    public record Use(BlockPos pos) implements CustomPacketPayload {
        static final Type<Use> TYPE=new Type<>(ResourceLocation.fromNamespaceAndPath(MarcraftAddon.MODID,"furniture_use"));
        static final StreamCodec<RegistryFriendlyByteBuf,Use> CODEC=StreamCodec.composite(BlockPos.STREAM_CODEC,Use::pos,Use::new);
        @Override public Type<Use> type(){return TYPE;}
    }
    static void register(RegisterPayloadHandlersEvent event){
        event.registrar("1").playToServer(Use.TYPE,Use.CODEC,(payload,context)->context.enqueueWork(()->{
            if(context.player() instanceof ServerPlayer player)FurnitureInteraction.request(player,payload.pos());
        }));
    }
}
