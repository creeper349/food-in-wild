package com.food_in_wild.block.modrecipes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import com.food_in_wild.block.blockentity.PotBlockEntity;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;

public class PotCookingRecipe {

    private final List<Ingredient> inputItem;
    private final ItemStack output;
    private final Optional<Item> container;
    private final int waterConsume;
    private final int cookTime;
    private final float experience;
    public PotCookingRecipe(List<Ingredient> inputItem, ItemStack output, Optional<Item> container, int waterConsume, int cookTime, float experience) {
        this.inputItem = inputItem;
        this.output = output;
        this.container = container;
        this.waterConsume = waterConsume;
        this.cookTime = cookTime;
        this.experience = experience;
    }

    public boolean matches(Inventory input) {
        if (input.isEmpty() || input == null) {
            return false;
        }
        List<Item> inputItems = new ArrayList<>();
        List<Item> requiredItems = new ArrayList<>();
        for (int i = 0; i <= PotBlockEntity.INPUT_SLOTS; i++) {
            ItemStack stack = input.getStack(i);
            if (!stack.isEmpty()) {
                inputItems.add(stack.getItem());
            }
        }
        for (Ingredient ingredient : this.inputItem) {
            ItemStack[] stacks = ingredient.getMatchingStacks();
            if (stacks.length > 0) {
                requiredItems.add(stacks[0].getItem());
            }
        }
        Collections.sort(requiredItems, Comparator.comparing(item -> Registries.ITEM.getId(item).toString()));
        Collections.sort(inputItems, Comparator.comparing(item -> Registries.ITEM.getId(item).toString()));
        return inputItems.equals(requiredItems);
    }

    public ItemStack getOutput() {
		return this.output.copy();
	}

    public List<Ingredient> getInput() {
		return this.inputItem;
	}

    public Optional<Item> container() {
        return this.container;
    }

    public int getWaterConsume() {
        return this.waterConsume;
    }

    public int getCookTime() {
        return this.cookTime;
    }

    public float getExperience() {
        return this.experience;
    }
}