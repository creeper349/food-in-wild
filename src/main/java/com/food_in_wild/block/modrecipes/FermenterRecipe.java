package com.food_in_wild.block.modrecipes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;

public class FermenterRecipe {
    public static final int INPUT_SLOTS = 6;

    private final List<Ingredient> inputItems;
    private final ItemStack output;
    private final ItemStack remainder;
    private final int time;
    private final float experience;
    public FermenterRecipe(List<Ingredient> inputItems, ItemStack output, ItemStack remainder, int time, float experience) {
        this.inputItems = inputItems;
        this.output = output;
        this.time = time;
        this.remainder = remainder;
        this.experience = experience;
    }

    public boolean matches(Inventory input) {
        List<ItemStack> inputsList = new ArrayList<>();
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getStack(i);
            if (!stack.isEmpty()) inputsList.add(stack.copy());
        }

        for (Ingredient ingredient : this.inputItems) {
            boolean matched = false;
            Iterator<ItemStack> it = inputsList.iterator();
            while (it.hasNext()) {
                ItemStack nstack = it.next();
                if (ingredient.test(nstack)) {
                    it.remove();
                    matched = true;
                    break;
                }
            }
            if (!matched) return false;
        }
        return true;
    }

    public int getTime() {
        return this.time;
    }

    public ItemStack getOutput() {
		return this.output.copy();
	}

    public List<Ingredient> getInput() {
		return this.inputItems;
	}

    public ItemStack getRemainder() {
        System.out.println(this.remainder);
        return this.remainder;
    }

    public float getExperience() {
        return this.experience;
    }
}