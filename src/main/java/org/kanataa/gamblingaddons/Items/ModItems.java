package org.kanataa.gamblingaddons.Items;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.Items.custom.PrizeTicketItem;
import org.kanataa.gamblingaddons.Items.custom.RouletteTableItem;
import org.kanataa.gamblingaddons.blocks.ModBlocks;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, GamblingAddons.MOD_ID);

    public static final RegistryObject<Item> TIER1_LOOT_TICKET = ITEMS.register("t1lootticket",
            () -> new PrizeTicketItem(new Item.Properties().durability(100)));

    public static final RegistryObject<Item> TIER1_CHIP = ITEMS.register("tier1chip",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TIER2_CHIP = ITEMS.register("tier2chip",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TIER3_CHIP = ITEMS.register("tier3chip",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TIER4_CHIP = ITEMS.register("tier4chip",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> TIER5_CHIP = ITEMS.register("tier5chip",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<BlockItem> ROULETTE_TABLE = ITEMS.register("roulette_table",
            () -> new RouletteTableItem(ModBlocks.ROULETTE_TABLE.get(), new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
