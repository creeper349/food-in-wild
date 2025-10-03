package com.food_in_wild;

import com.food_in_wild.item.ModItems;
import com.food_in_wild.sounds.RegisterSounds;
import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.block.ModBlockItems;
import com.food_in_wild.villager.ModVillagers;
import com.food_in_wild.worldgen.ModBiomes;
import com.food_in_wild.worldgen.ModFeatures;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FoodInWild implements ModInitializer {
	public static final String MOD_ID = "food-in-wild";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.registerAllItems();
		ModBlocks.registerModBlocks();
		ModBlockItems.registerModBlockItems();
		ModVillagers.registerPOIs();
		ModVillagers.registerTrades();
		ModEffects.RegisterEffects();
        RegisterSounds.register();
        ModFeatures.register();
        ModBiomes.register();
        ModTags.register();

	}
}