package com.food_in_wild.effect.potion;

import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.item.Ingredients;
import net.minecraft.potion.Potion;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class CorruptionPotion {
    public static final Potion CORRUPTION_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:corruption"),
            new Potion(new StatusEffectInstance(ModEffects.CORRUPTION, 20 * 5 * 60, 0)));

    public static final Potion LONG_CORRUPTION_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:long_corruption"),
            new Potion(new StatusEffectInstance(ModEffects.CORRUPTION, 20 * 12 * 60, 0)));

    public static final Potion STRONG_CORRUPTION_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:strong_corruption"),
            new Potion(new StatusEffectInstance(ModEffects.CORRUPTION, 20 * 3 * 60, 1)));

    public static void registerpotion() {

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, 
                Ingredient.ofItems(Ingredients.DECAY_ESSENCE), 
                Registries.POTION.getEntry(CORRUPTION_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(CORRUPTION_POTION), 
                Ingredient.ofItems(Items.REDSTONE), 
                Registries.POTION.getEntry(LONG_CORRUPTION_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(CORRUPTION_POTION), 
                Ingredient.ofItems(Items.GLOWSTONE_DUST), 
                Registries.POTION.getEntry(STRONG_CORRUPTION_POTION));
        });
    }
}