package com.food_in_wild.block.crops;

import com.food_in_wild.item.Ingredients;
import com.food_in_wild.item.ModItems;

import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModCrops {
    public static final Block GINGER_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.CARROTS),
        Ingredients.GINGER
    );

    public static final Block CHILI_PEPPER_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.BEETROOTS),
        Ingredients.CHILI_PEPPER
    );

    public static final Block RAPESEED_PLANT_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.WHEAT),
        Ingredients.RAPESEED
    );

    public static final Block GARLIC_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.CARROTS),
        Ingredients.GARLIC
    );

    public static final Block ONION_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.CARROTS),
        Ingredients.ONION
    );

    public static final Block CABBAGE_BLOCK = new AbstractModCropBlock(
        AbstractBlock.Settings.copy(Blocks.CARROTS),
        ModItems.CABBAGE_SEED
    );

    public static final Block RICE_BLOCK = new RiceBlock(
        AbstractBlock.Settings.copy(Blocks.WHEAT)
    );

    public static void register() {
        CompostingChanceRegistry.INSTANCE.add(Ingredients.GINGER, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(Ingredients.CHILI_PEPPER, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(Ingredients.CHILI_PEPPER_SEED, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(Ingredients.RAPESEED, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(Ingredients.GARLIC, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(Ingredients.ONION, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.CABBAGE_LEAVE, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.CABBAGE_SEED, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.RICE, 0.65f);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:ginger"), GINGER_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:chili_pepper"), CHILI_PEPPER_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:rapeseed_plant"), RAPESEED_PLANT_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:garlic"), GARLIC_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:onion"), ONION_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:cabbage"), CABBAGE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:rice"), RICE_BLOCK);
    }
}
