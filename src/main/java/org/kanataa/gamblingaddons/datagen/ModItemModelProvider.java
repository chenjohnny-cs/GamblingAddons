package org.kanataa.gamblingaddons.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.Items.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, GamblingAddons.MOD_ID, existingFileHelper);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated"))
                    .texture("layer0", ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID ,"item/" + item.getId().getPath()));
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.TIER1_CHIP);
        simpleItem(ModItems.TIER2_CHIP);
        simpleItem(ModItems.TIER3_CHIP);
        simpleItem(ModItems.TIER4_CHIP);
        simpleItem(ModItems.TIER5_CHIP);

        simpleItem(ModItems.TIER1_LOOT_TICKET);
    }
}
