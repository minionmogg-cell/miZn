package com.personal.mizunocraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
@EventBusSubscriber(modid=MizunoCraft.MODID,bus=EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class DecorWorkbenchClient {
    @SubscribeEvent public static void screens(RegisterMenuScreensEvent event) {
        event.register(DecorWorkbenchRegistration.MENU.get(),DecorWorkbenchScreen::new);
    }
}
