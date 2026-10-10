package com.personal.cherryhearth.client;

import com.personal.cherryhearth.CherryHearth;
import com.personal.cherryhearth.blockentity.CabinetBlockEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public final class CabinetModel extends GeoModel<CabinetBlockEntity> {
    private static final ResourceLocation GEO = ResourceLocation.fromNamespaceAndPath(CherryHearth.MOD_ID, "geo/cabinet.geo.json");
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(CherryHearth.MOD_ID, "textures/block/cabinet.png");
    private static final ResourceLocation ANIMATION = ResourceLocation.fromNamespaceAndPath(CherryHearth.MOD_ID, "animations/cabinet.animation.json");
    @Override public ResourceLocation getModelResource(CabinetBlockEntity object) { return GEO; }
    @Override public ResourceLocation getTextureResource(CabinetBlockEntity object) { return TEXTURE; }
    @Override public ResourceLocation getAnimationResource(CabinetBlockEntity object) { return ANIMATION; }
}
