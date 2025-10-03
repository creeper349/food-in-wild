package com.food_in_wild;

import com.food_in_wild.block.screenhandlers.ModScreenHandlers;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;

public class FoodInWildClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
	    BlockRenderRegistry.register();
        HandledScreens.register(ModScreenHandlers.FERMENTER_HANDLER, FermenterScreen::new);
        HandledScreens.register(ModScreenHandlers.POT_HANDLER, PotScreen::new);
    }
}