package com.personal.marcraft;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.math.Axis;
import java.nio.file.Path;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/** Opt-in CI visual check compares actual empty/full item renderer pixels. */
@EventBusSubscriber(modid=MarcraftAddon.MODID,value=Dist.CLIENT)
public final class FurniturePreview {
    private static boolean opened,captured;
    private static int ticks;
    private static NativeImage empty;
    @SubscribeEvent public static void tick(ClientTickEvent.Post event)throws Exception{
        if(!Boolean.getBoolean("marcraftaddon.preview"))return;
        var mc=Minecraft.getInstance();
        if(!opened&&mc.screen!=null&&mc.getOverlay()==null&&++ticks>20){opened=true;mc.setScreen(new PreviewScreen());}
        if(!(mc.screen instanceof PreviewScreen screen)||screen.frames<5||captured)return;
        if(empty==null){empty=Screenshot.takeScreenshot(mc.getMainRenderTarget());screen.fill();screen.frames=0;return;}
        try(var full=Screenshot.takeScreenshot(mc.getMainRenderTarget())){
            for(int column=0;column<3;column++){
                int changed=0;
                for(int y=0;y<full.getHeight();y++)for(int x=column*full.getWidth()/3;x<(column+1)*full.getWidth()/3;x++)
                    if(full.getPixelRGBA(x,y)!=empty.getPixelRGBA(x,y))changed++;
                if(changed<100)throw new IllegalStateException("Tray items not visibly rendered: "+column+" pixels="+changed);
                org.slf4j.LoggerFactory.getLogger(MarcraftAddon.MODID).info("TRAY_RENDER_VERIFIED: {} {} changed pixels",column,changed);
            }
            full.writeToFile(Path.of("marcraft-0.2.0-preview.png"));empty.close();empty=null;captured=true;
        }
        org.slf4j.LoggerFactory.getLogger(MarcraftAddon.MODID).info("MARCRAFT_PREVIEW_SAVED");
    }
    private static final class PreviewScreen extends Screen{
        int frames;
        final String[] ids={"tray_rack","tray_rack_dual_a","tray_rack_dual_b"};
        final TrayBlockEntity[] trays=new TrayBlockEntity[3];
        PreviewScreen(){super(Component.literal("Marcraft 0.2.0"));
            for(int i=0;i<3;i++)trays[i]=new TrayBlockEntity(BlockPos.ZERO,BuiltInRegistries.BLOCK.get(ResourceLocation.fromNamespaceAndPath(MarcraftAddon.MODID,ids[i])).defaultBlockState());
        }
        void fill(){
            var examples=new net.minecraft.world.item.Item[]{Items.BREAD,Items.LEATHER_BOOTS,Items.APPLE,Items.DIAMOND,Items.CARROT,Items.IRON_SWORD,Items.OAK_PLANKS,Items.POTION,Items.REDSTONE,Items.GLASS,Items.CHEST,Items.TORCH};
            for(var tray:trays)for(int slot=0;slot<tray.size();slot++)tray.insert(slot,new ItemStack(examples[slot%examples.length]),true);
        }
        @Override public void render(GuiGraphics g,int mx,int my,float partial){
            g.fill(0,0,width,height,0xff29211b);g.drawString(font,"Marcraft 0.2.0: 4 / 12 / 12 places",12,8,0xffffdf95,false);
            var mc=Minecraft.getInstance();
            for(int i=0;i<3;i++){
                var pose=g.pose();pose.pushPose();pose.translate(width*(i+.5)/3,height-38,150);
                pose.scale(57,-57,57);pose.mulPose(Axis.XP.rotationDegrees(18));pose.mulPose(Axis.YP.rotationDegrees(-150));pose.translate(-.5,0,-.5);
                var buffers=mc.renderBuffers().bufferSource();
                mc.getBlockRenderer().renderSingleBlock(trays[i].getBlockState(),pose,buffers,LightTexture.FULL_BRIGHT,OverlayTexture.NO_OVERLAY);
                FurnitureClient.TrayRenderer.renderItems(trays[i],pose,buffers,LightTexture.FULL_BRIGHT,OverlayTexture.NO_OVERLAY);
                buffers.endBatch();pose.popPose();g.drawString(font,ids[i],(int)(width*(i+.5)/3)-52,height-22,0xffffdf95,false);
            }
            frames++;
        }
    }
}
