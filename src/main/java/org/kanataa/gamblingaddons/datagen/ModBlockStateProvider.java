package org.kanataa.gamblingaddons.datagen;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.blocks.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, GamblingAddons.MOD_ID, exFileHelper);
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.PRIZE_COUNTER);

        simpleBlock(ModBlocks.ROULETTE_TABLE.get(), models()
                .getBuilder("roulette_table")
                .parent(new ModelFile.UncheckedModelFile("builtin/entity")));
    }
}
