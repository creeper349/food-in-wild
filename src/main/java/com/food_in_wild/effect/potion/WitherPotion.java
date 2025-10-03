package com.food_in_wild.effect.potion;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class WitherPotion {
    public static final Potion WITHER_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:wither"),
            new Potion(new StatusEffectInstance(StatusEffects.WITHER, 20 * 3 * 60, 0)));

    public static final Potion LONG_WITHER_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:long_wither"),
            new Potion(new StatusEffectInstance(StatusEffects.WITHER, 20 * 8 * 60, 0)));

    public static final Potion STRONG_WITHER_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:strong_wither"),
            new Potion(new StatusEffectInstance(StatusEffects.WITHER, 20 * 90, 1)));

    

    public static void registerpotion() {

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, 
                Ingredient.ofItems(Items.WITHER_ROSE), 
                Registries.POTION.getEntry(WITHER_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(WITHER_POTION), 
                Ingredient.ofItems(Items.REDSTONE), 
                Registries.POTION.getEntry(LONG_WITHER_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(WITHER_POTION), 
                Ingredient.ofItems(Items.GLOWSTONE_DUST), 
                Registries.POTION.getEntry(STRONG_WITHER_POTION));
        });
    }
}