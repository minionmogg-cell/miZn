package com.personal.freshcit;

import com.mojang.blaze3d.platform.NativeImage;
import java.nio.file.Path;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** Opt-in CI screenshot and actual inventory-icon visibility checks. */
@EventBusSubscriber(modid = FreshCitAddon.MODID, value = Dist.CLIENT)
public final class ClientPreview {
    private static final List<String> IDS = List.of("firewood_1", "firewood_2", "firewood_3", "tripod_1", "tripod_1a", "pot_1", "leaf_pile_1", "leaf_pile_1a", "leaf_pile_1b");
    private static boolean opened, captured;
    private static int ticks;
    @SubscribeEvent public static void tick(ClientTickEvent.Post event) throws Exception {
        if (!Boolean.getBoolean("freshcitaddon.preview")) return;
        var mc = Minecraft.getInstance();
        if (!opened && mc.screen != null && mc.getOverlay() == null && ++ticks > 20) {
            opened = true;
            mc.setScreen(new PreviewScreen());
        }
        if (mc.screen instanceof PreviewScreen screen && screen.frames >= 5 && !captured) {
            captured = true;
            try (NativeImage image = Screenshot.takeScreenshot(mc.getMainRenderTarget())) {
                double scale = (double) image.getWidth() / screen.width;
                for (int index = 6; index < IDS.size(); index++) {
                    int x = (int) ((20 + (index % 5) * 76) * scale);
                    int y = (int) ((22 + (index / 5) * 95) * scale);
                    int size = (int) (64 * scale);
                    int background = image.getPixelRGBA(x - 2, y - 2), visible = 0;
                    for (int yy = y; yy < y + size; yy++) for (int xx = x; xx < x + size; xx++) {
                        if (image.getPixelRGBA(xx, yy) != background) visible++;
                    }
                    if (visible < 100) throw new IllegalStateException("Empty leaf inventory icon: " + IDS.get(index));
                    org.slf4j.LoggerFactory.getLogger(FreshCitAddon.MODID).info("LEAF_ICON_VERIFIED: {} {} visible pixels", IDS.get(index), visible);
                }
                image.writeToFile(Path.of("freshcit-0.2.0-preview.png"));
            }
            org.slf4j.LoggerFactory.getLogger(FreshCitAddon.MODID).info("FRESHCIT_PREVIEW_SAVED");
        }
    }
    private static final class PreviewScreen extends Screen {
        int frames;
        PreviewScreen() { super(Component.literal("FreshCIT 0.2.0")); }
        @Override public void render(GuiGraphics g, int mx, int my, float partial) {
            g.fill(0, 0, width, height, 0xff29211b);
            for (int i = 0; i < IDS.size(); i++) {
                int x = 20 + (i % 5) * 76, y = 22 + (i / 5) * 95;
                var stack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(FreshCitAddon.MODID, IDS.get(i))));
                g.pose().pushPose(); g.pose().translate(x, y, 0); g.pose().scale(4, 4, 1);
                g.renderItem(stack, 0, 0); g.pose().popPose();
                g.drawString(font, IDS.get(i), x, y + 69, 0xffffdf95, false);
            }
            frames++;
        }
    }
}
