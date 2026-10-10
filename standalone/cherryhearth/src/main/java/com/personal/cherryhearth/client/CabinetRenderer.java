package com.personal.cherryhearth.client;

import com.personal.cherryhearth.blockentity.CabinetBlockEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public final class CabinetRenderer extends GeoBlockRenderer<CabinetBlockEntity> {
    public CabinetRenderer() { super(new CabinetModel()); }
}
