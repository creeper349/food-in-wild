package com.food_in_wild.block.screenhandlers;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;

public class ModScreenHandlers {
    public static final ScreenHandlerType<FermenterScreenHandler> FERMENTER_HANDLER =
        new ExtendedScreenHandlerType<>(FermenterScreenHandler::new, BlockPos.PACKET_CODEC.cast());
    public static final ScreenHandlerType<PotScreenHandler> POT_HANDLER =
        new ExtendedScreenHandlerType<>(PotScreenHandler::new, BlockPos.PACKET_CODEC.cast());
    public static void register() {
        Registry.register(Registries.SCREEN_HANDLER, Identifier.of("food-in-wild:fermenter_handler"), FERMENTER_HANDLER);
        Registry.register(Registries.SCREEN_HANDLER, Identifier.of("food-in-wild:pot_handler"), POT_HANDLER);
    }
}