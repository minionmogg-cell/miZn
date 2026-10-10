package com.personal.hearthwild.client;

import com.personal.hearthwild.FatCatEntity;
import com.personal.hearthwild.HearthCowEntity;
import com.personal.hearthwild.Hearthwild;
import com.personal.hearthwild.HearthwildEntities;
import com.personal.hearthwild.ShibaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.animatable.GeoEntity;

@EventBusSubscriber(modid=Hearthwild.MOD_ID,bus=EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class HearthwildRenderers {
 private HearthwildRenderers(){}
 @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers e){e.registerEntityRenderer(HearthwildEntities.SHIBA.get(), ShibaRenderer::new);e.registerEntityRenderer(HearthwildEntities.COW.get(), CowRenderer::new);e.registerEntityRenderer(HearthwildEntities.CAT.get(), CatRenderer::new);}
 private static final class ShibaRenderer extends GeoEntityRenderer<ShibaEntity>{ShibaRenderer(EntityRendererProvider.Context c){super(c,new Model("shiba","shiba"));}}
 private static final class CowRenderer extends GeoEntityRenderer<HearthCowEntity>{CowRenderer(EntityRendererProvider.Context c){super(c,new Model("boba_cow","boba_cow"));}}
 private static final class CatRenderer extends GeoEntityRenderer<FatCatEntity>{CatRenderer(EntityRendererProvider.Context c){super(c,new Model("fat_cat","black"));}}
 private static final class Model extends GeoModel<GeoEntity>{private final String geo,texture;Model(String g,String t){geo=g;texture=t;}public ResourceLocation getModelResource(GeoEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"geo/"+geo+".geo.json");}public ResourceLocation getTextureResource(GeoEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"textures/entity/"+texture+".png");}public ResourceLocation getAnimationResource(GeoEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"animations/"+geo+".rp_anim.json");}}
}
