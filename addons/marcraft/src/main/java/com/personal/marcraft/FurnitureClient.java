package com.personal.marcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.personal.mizunocraft.ModelShapeBlock;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid=MarcraftAddon.MODID,bus=EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class FurnitureClient {
    @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers event){
        event.registerBlockEntityRenderer(FurnitureRegistration.TRAY.get(),TrayRenderer::new);
        event.registerEntityRenderer(FurnitureRegistration.SEAT.get(),InvisibleSeatRenderer::new);
    }
    @EventBusSubscriber(modid=MarcraftAddon.MODID,value=Dist.CLIENT)
    public static final class Input {
        @SubscribeEvent public static void use(InputEvent.InteractionKeyMappingTriggered event){
            var mc=Minecraft.getInstance();
            if(!event.isUseItem()||event.getHand()!=InteractionHand.MAIN_HAND||mc.player==null||mc.screen!=null)return;
            var target=FurnitureInteraction.pick(mc.player);if(target==null)return;
            event.setCanceled(true);event.setSwingHand(false);
            PacketDistributor.sendToServer(new FurnitureNetwork.Use(target.pos()));
            mc.player.swing(InteractionHand.MAIN_HAND);
        }
    }
    static final class TrayRenderer implements BlockEntityRenderer<TrayBlockEntity> {
        private static final Map<BakedModel,Bounds> BOUNDS=new WeakHashMap<>();
        TrayRenderer(BlockEntityRendererProvider.Context context){}
        @Override public boolean shouldRenderOffScreen(TrayBlockEntity tray){return true;}
        @Override public void render(TrayBlockEntity tray,float partial,PoseStack pose,MultiBufferSource buffers,int light,int overlay){
            renderItems(tray,pose,buffers,light,overlay);
        }
        static void renderItems(TrayBlockEntity tray,PoseStack pose,MultiBufferSource buffers,int light,int overlay){
            var layout=FurnitureLayout.of(tray.getBlockState());var mc=Minecraft.getInstance();
            pose.pushPose();pose.translate(.5,.5,.5);
            pose.mulPose(Axis.YP.rotationDegrees(-tray.getBlockState().getValue(ModelShapeBlock.YAW)*45));
            pose.translate(-.5,-.5,-.5);
            for(int slot=0;slot<tray.size();slot++){
                var stack=tray.item(slot);if(stack.isEmpty())continue;
                var board=layout.boards()[slot/layout.boards()[0].columns()];var point=layout.point(slot).scale(1.0/16);
                var model=mc.getItemRenderer().getModel(stack,tray.getLevel(),null,0);
                boolean flat=!model.isGui3d();var bounds=BOUNDS.computeIfAbsent(model,TrayRenderer::measure);
                double width=board.part().box().getXsize()/board.columns()/16*.75;
                double depth=board.part().box().getZsize()/16*.75;
                double sx=bounds.max().x-bounds.min().x,sy=bounds.max().y-bounds.min().y,sz=bounds.max().z-bounds.min().z;
                float scale=(float)Math.min(width/Math.max(sx,.01),Math.min(depth/Math.max(flat?sy:sz,.01),.45/Math.max(flat?sz:sy,.01)));
                double bottom=flat?bounds.min().z:bounds.min().y;
                var centre=bounds.min().add(bounds.max()).scale(.5);
                pose.pushPose();pose.translate(point.x,point.y,point.z);
                pose.mulPose(Axis.XP.rotationDegrees((float)board.part().angle()));
                pose.translate(0,.012-bottom*scale,0);
                if(flat)pose.mulPose(Axis.XP.rotationDegrees(-90));
                pose.scale(scale,scale,scale);pose.translate(-centre.x,-(flat?centre.y:0),-(flat?0:centre.z));
                // NONE avoids large pack-authored GUI/fixed transforms; preserve the actual item mesh/components.
                mc.getItemRenderer().renderStatic(stack,ItemDisplayContext.NONE,light,overlay,pose,buffers,tray.getLevel(),slot);
                pose.popPose();
            }
            pose.popPose();
        }
        private record Bounds(Vec3 min,Vec3 max){}
        private static Bounds measure(BakedModel model){
            double[] min={Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY,Double.POSITIVE_INFINITY};
            double[] max={Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY,Double.NEGATIVE_INFINITY};
            for(int face=0;face<7;face++)for(var quad:model.getQuads(null,face==6?null:Direction.values()[face],RandomSource.create(0))){
                int[] data=quad.getVertices();int stride=data.length/4;
                for(int vertex=0;vertex<4;vertex++)for(int axis=0;axis<3;axis++){
                    float coordinate=Float.intBitsToFloat(data[vertex*stride+axis])-.5f;
                    min[axis]=Math.min(min[axis],coordinate);max[axis]=Math.max(max[axis],coordinate);
                }
            }
            if(!Double.isFinite(min[0]))return new Bounds(new Vec3(-.5,-.5,-.5),new Vec3(.5,.5,.5));
            return new Bounds(new Vec3(min[0],min[1],min[2]),new Vec3(max[0],max[1],max[2]));
        }
    }
    private static final class InvisibleSeatRenderer extends EntityRenderer<DaybedSeatEntity>{
        InvisibleSeatRenderer(EntityRendererProvider.Context context){super(context);}
        @Override public void render(DaybedSeatEntity entity,float yaw,float partial,PoseStack poses,MultiBufferSource buffers,int light){}
        @Override public ResourceLocation getTextureLocation(DaybedSeatEntity entity){return ResourceLocation.withDefaultNamespace("textures/misc/white.png");}
    }
}
