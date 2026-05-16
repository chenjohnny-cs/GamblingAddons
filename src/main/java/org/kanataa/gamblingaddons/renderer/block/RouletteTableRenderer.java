package org.kanataa.gamblingaddons.renderer.block;

import net.minecraft.world.level.block.entity.BlockEntityType;
import org.kanataa.gamblingaddons.blocks.entity.RouletteTableEntity;
import org.kanataa.gamblingaddons.client.model.block.RouletteTableModel;
import software.bernie.geckolib.renderer.GeoBlockRenderer;

public class RouletteTableRenderer extends GeoBlockRenderer<RouletteTableEntity> {
    public RouletteTableRenderer() {
        super(new RouletteTableModel());
    }
}
