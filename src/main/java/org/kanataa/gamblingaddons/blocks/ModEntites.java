package org.kanataa.gamblingaddons.blocks;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.blocks.entity.RouletteTableEntity;

public class ModEntites {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, GamblingAddons.MOD_ID);

    public static final RegistryObject<BlockEntityType<RouletteTableEntity>> ROULETTE_TABLE = BLOCK_ENTITIES.register("roulette_table",
            () -> BlockEntityType.Builder.of(RouletteTableEntity::new, ModBlocks.ROULETTE_TABLE.get()).build(null));

    public static void register(IEventBus eventBus) {
        BLOCK_ENTITIES.register(eventBus);
    }
}
