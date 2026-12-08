package net.dillon.enchantmenttransferring.recipe;

import net.dillon.enchantmenttransferring.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;

import java.util.concurrent.CompletableFuture;

/**
 * Generates all recipes for enchantment transferring.
 */
public class ModRecipeProvider extends FabricRecipeProvider {

    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                this.shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.ENCHANTMENT_TRANSFERRER, 1)
                        .define('B', Items.BOOK)
                        .define('L', Items.LAPIS_BLOCK)
                        .define('E', Items.ENCHANTING_TABLE)
                        .pattern(" B ")
                        .pattern(" L ")
                        .pattern(" E ")
                        .showNotification(true)
                        .unlockedBy("has_lapis_block", this.has(Items.LAPIS_BLOCK))
                        .save(this.output);
            }
        };
    }
}