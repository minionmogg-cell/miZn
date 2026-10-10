package com.personal.hearthwild.client;

import com.personal.hearthwild.FatCatEntity;
import com.personal.hearthwild.HearthCowEntity;
import com.personal.hearthwild.Hearthwild;
import com.personal.hearthwild.HearthwildEntities;
import com.personal.hearthwild.ShibaEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

@EventBusSubscriber(modid=Hearthwild.MOD_ID,bus=EventBusSubscriber.Bus.MOD,value=Dist.CLIENT)
public final class HearthwildRenderers {
 private HearthwildRenderers(){}
 @SubscribeEvent public static void register(EntityRenderersEvent.RegisterRenderers e){e.registerEntityRenderer(HearthwildEntities.SHIBA.get(), ShibaRenderer::new);e.registerEntityRenderer(HearthwildEntities.COW.get(), CowRenderer::new);e.registerEntityRenderer(HearthwildEntities.CAT.get(), CatRenderer::new);}
 private static final class ShibaRenderer extends GeoEntityRenderer<ShibaEntity>{ShibaRenderer(EntityRendererProvider.Context c){super(c,new ShibaModel());}}
 private static final class CowRenderer extends GeoEntityRenderer<HearthCowEntity>{CowRenderer(EntityRendererProvider.Context c){super(c,new CowModel());}}
 private static final class CatRenderer extends GeoEntityRenderer<FatCatEntity>{CatRenderer(EntityRendererProvider.Context c){super(c,new CatModel());}}
 private abstract static class BaseModel<T extends GeoEntity> extends GeoModel<T>{private final String geo,texture,animation;BaseModel(String g,String t,String a){geo=g;texture=t;animation=a;}public ResourceLocation getModelResource(T o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"geo/"+geo+".geo.json");}public ResourceLocation getTextureResource(T o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"textures/entity/"+texture+".png");}public ResourceLocation getAnimationResource(T o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"animations/"+animation+".rp_anim.json");}}
 private static final class ShibaModel extends BaseModel<ShibaEntity>{ShibaModel(){super("shiba","shiba","shiba");}}
 private static final class CowModel extends BaseModel<HearthCowEntity>{CowModel(){super("boba_cow","boba_cow","boba_cow");} @Override public ResourceLocation getTextureResource(HearthCowEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"textures/entity/"+o.texture()+".png");} @Override public ResourceLocation getModelResource(HearthCowEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"geo/"+o.texture()+".geo.json");} @Override public ResourceLocation getAnimationResource(HearthCowEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"animations/"+o.texture()+".rp_anim.json");}}
 private static final class CatModel extends BaseModel<FatCatEntity>{CatModel(){super("fat_cat","black","fat_cat");} @Override public ResourceLocation getTextureResource(FatCatEntity o){return ResourceLocation.fromNamespaceAndPath(Hearthwild.MOD_ID,"textures/entity/"+o.breed().name().toLowerCase(java.util.Locale.ROOT)+".png");}}
}
