package com.food_in_wild.block.modrecipes;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;

public class MortarRecipe {

    private final Ingredient inputItem;
    private final ItemStack output;
    public MortarRecipe(Ingredient inputItem, ItemStack output) {
        this.inputItem = inputItem;
        this.output = output;
    }

    public boolean matches(Inventory input) {
        ItemStack currentInput = input.getStack(0);
        boolean bl = this.inputItem.test(currentInput);
        if (bl) return true; else return false;
    }

    public ItemStack getOutput() {
		return this.output.copy();
	}

    public Ingredient getInput() {
		return this.inputItem;
	}
}