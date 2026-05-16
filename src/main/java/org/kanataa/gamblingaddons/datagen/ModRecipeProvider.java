package org.kanataa.gamblingaddons.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import org.kanataa.gamblingaddons.GamblingAddons;
import org.kanataa.gamblingaddons.Items.ModItems;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    protected static void oreSmelting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTIme, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.SMELTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTIme, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> pFinishedRecipeConsumer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup) {
        oreCooking(pFinishedRecipeConsumer, RecipeSerializer.BLASTING_RECIPE, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    protected static void oreCooking(Consumer<FinishedRecipe> pFinishedRecipeConsumer, RecipeSerializer<? extends AbstractCookingRecipe> pCookingSerializer, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup, String pRecipeName) {
        for(ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pCookingSerializer).group(pGroup).unlockedBy(getHasName(itemlike), has(itemlike)).save(pFinishedRecipeConsumer, GamblingAddons.MOD_ID + ":" +getItemName(pResult) + pRecipeName + "_" + getItemName(itemlike));
        }
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TIER2_CHIP.get())
                .pattern("SSS")
                .pattern("SS ")
                .pattern("   ")
                .define('S', ModItems.TIER1_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER1_CHIP.get()), has(ModItems.TIER1_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier1chipupgrade"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TIER3_CHIP.get())
                .pattern("SS ")
                .pattern("   ")
                .pattern("   ")
                .define('S', ModItems.TIER2_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER2_CHIP.get()), has(ModItems.TIER2_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier2chipupgrade"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TIER4_CHIP.get())
                .pattern("SSS")
                .pattern("SS ")
                .pattern("   ")
                .define('S', ModItems.TIER3_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER3_CHIP.get()), has(ModItems.TIER3_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier3chipupgrade"));

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TIER5_CHIP.get())
                .pattern("SS ")
                .pattern("   ")
                .pattern("   ")
                .define('S', ModItems.TIER4_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER4_CHIP.get()), has(ModItems.TIER4_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier4chipupgrade"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.TIER1_CHIP.get(), 5)
                .requires(ModItems.TIER2_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER2_CHIP.get()), has(ModItems.TIER2_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier2chipdowngrade"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.TIER2_CHIP.get(), 2)
                .requires(ModItems.TIER3_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER3_CHIP.get()), has(ModItems.TIER3_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier3chipdowngrade"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.TIER3_CHIP.get(), 5)
                .requires(ModItems.TIER4_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER4_CHIP.get()), has(ModItems.TIER4_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier4chipdowngrade"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.TIER4_CHIP.get(), 2)
                .requires(ModItems.TIER5_CHIP.get())
                .unlockedBy(getHasName(ModItems.TIER5_CHIP.get()), has(ModItems.TIER5_CHIP.get()))
                .save(pWriter, ResourceLocation.fromNamespaceAndPath(GamblingAddons.MOD_ID, "tier5chipdowngrade"));
    }
}
