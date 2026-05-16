package org.kanataa.gamblingaddons.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.blocks.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {

    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, GamblingAddons.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ROULETTE_TABLE.get(),
                        ModBlocks.PRIZE_COUNTER.get());

        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.ROULETTE_TABLE.get(),
                        ModBlocks.PRIZE_COUNTER.get());
    }
}
