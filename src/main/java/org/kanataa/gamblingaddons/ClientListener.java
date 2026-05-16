package org.kanataa.gamblingaddons;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.kanataa.gamblingaddons.blocks.ModBlocks;
import org.kanataa.gamblingaddons.blocks.ModEntites;
import org.kanataa.gamblingaddons.renderer.block.RouletteTableRenderer;

@Mod.EventBusSubscriber(modid = GamblingAddons.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientListener {
    @SubscribeEvent
    public static void registerRenders(final EntityRenderersEvent.RegisterRenderers event) {
       event.registerBlockEntityRenderer(ModEntites.ROULETTE_TABLE.get(), pContext -> new RouletteTableRenderer());
    }

    @SubscribeEvent
    public static void registerRenderers(final FMLClientSetupEvent event) {
        ItemBlockRenderTypes.setRenderLayer(ModBlocks.ROULETTE_TABLE.get(), RenderType.cutout());
    }
}
