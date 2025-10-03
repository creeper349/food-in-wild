package com.food_in_wild.block.modrecipes;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class RecipeManager {
    private static final List<FermenterRecipe> FERMENTER_RECIPES = new ArrayList<>();
    private static final List<MortarRecipe> MORTAR_RECIPES = new ArrayList<>();
    private static final List<PotCookingRecipe> POT_COOKING_RECIPES = new ArrayList<>();
    public static void registerFermenting(FermenterRecipe recipe) {
        FERMENTER_RECIPES.add(recipe);
    }
    public static void registerGrinding(MortarRecipe recipe) {
        MORTAR_RECIPES.add(recipe);
    }
    public static void registerPotCooking(PotCookingRecipe recipe) {
        POT_COOKING_RECIPES.add(recipe);
    }

    public static FermenterRecipe findFermenterMatchingRecipe(Inventory inventory) {
        for (FermenterRecipe recipe : FERMENTER_RECIPES) {
            if (recipe.matches(inventory)) {
                return recipe;
            }
        }
        return null;
    }

    public static MortarRecipe findGrindingMatchingRecipe(Inventory inventory) {
        for (MortarRecipe recipe : MORTAR_RECIPES) {
            if (recipe.matches(inventory)) {
                return recipe;
            }
        }
        return null;
    }

    public static PotCookingRecipe findPotCookingMatchingRecipe(Inventory inventory) {
        for (PotCookingRecipe recipe : POT_COOKING_RECIPES) {
            if (recipe.matches(inventory)) {
                return recipe;
            }
        }
        return null;
    }

    public static Item getContainer(ItemStack output) {
        for (PotCookingRecipe recipe : POT_COOKING_RECIPES) {
            if (ItemStack.areItemsEqual(output, recipe.getOutput())) {
                return recipe.container().get();
            }
        }
        return null;
    }

    public static void clear() {
        FERMENTER_RECIPES.clear();
        MORTAR_RECIPES.clear();
        POT_COOKING_RECIPES.clear();
    }
}
