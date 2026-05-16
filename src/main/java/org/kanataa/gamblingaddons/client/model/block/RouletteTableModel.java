package org.kanataa.gamblingaddons.client.model.block;

import net.minecraft.resources.ResourceLocation;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.blocks.entity.RouletteTableEntity;
import software.bernie.geckolib.model.GeoModel;

public class RouletteTableModel extends GeoModel<RouletteTableEntity> {
    private static final ResourceLocation model = new ResourceLocation(GamblingAddons.MOD_ID, "geo/block/roulette_table.geo.json");
    private static final ResourceLocation texture = new ResourceLocation(GamblingAddons.MOD_ID, "textures/block/roulette_table.png");

    @Override
    public ResourceLocation getModelResource(RouletteTableEntity rouletteTableEntity) {
        return model;
    }

    @Override
    public ResourceLocation getTextureResource(RouletteTableEntity rouletteTableEntity) {
        return texture;
    }

    @Override
    public ResourceLocation getAnimationResource(RouletteTableEntity rouletteTableEntity) {
        return null;
    }
}
