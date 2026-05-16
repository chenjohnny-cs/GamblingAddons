package org.kanataa.gamblingaddons.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.Items.ModItems;
import org.kanataa.gamblingaddons.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenerator extends ItemTagsProvider {
    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, GamblingAddons.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(ModTags.Items.VALUE_CHIP)
                .add(ModItems.TIER1_CHIP.get(),
                        ModItems.TIER2_CHIP.get(),
                        ModItems.TIER3_CHIP.get(),
                        ModItems.TIER4_CHIP.get(),
                        ModItems.TIER5_CHIP.get());
    }
}
