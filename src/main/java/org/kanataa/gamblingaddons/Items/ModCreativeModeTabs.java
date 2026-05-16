package org.kanataa.gamblingaddons.Items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.blocks.ModBlocks;
public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GamblingAddons.MOD_ID);

    public static final RegistryObject<CreativeModeTab> GamblingAddonsTab = CREATIVE_MODE_TABS.register("gamblingaddonstab", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.TIER1_LOOT_TICKET.get()))
            .title(Component.translatable("creativetab.gamblingaddonstab"))
            .displayItems((itemDisplayParameters, output) -> {
                output.accept(ModItems.TIER1_LOOT_TICKET.get());

                output.accept(ModItems.TIER1_CHIP.get());
                output.accept(ModItems.TIER2_CHIP.get());
                output.accept(ModItems.TIER3_CHIP.get());
                output.accept(ModItems.TIER4_CHIP.get());
                output.accept(ModItems.TIER5_CHIP.get());
                output.accept(ModItems.ROULETTE_TABLE.get());

                output.accept(ModBlocks.PRIZE_COUNTER.get());
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
