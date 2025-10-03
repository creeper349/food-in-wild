package com.food_in_wild.effect.potion;

import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.item.ModItems;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class HealthBonusPotion {
    public static final Potion HEALTH_BONUS_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:health_bonus"),
            new Potion(new StatusEffectInstance(ModEffects.HEALTH_BONUS, 20 * 5 * 60, 0)));

    public static final Potion LONG_HEALTH_BONUS_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:long_health_bonus"),
            new Potion(new StatusEffectInstance(ModEffects.HEALTH_BONUS, 20 * 12 * 60, 0)));

    public static final Potion STRONG_HEALTH_BONUS_POTION =
        Registry.register(Registries.POTION,
            Identifier.of("food-in-wild:strong_health_bonus"),
            new Potion(new StatusEffectInstance(ModEffects.HEALTH_BONUS, 20 * 3 * 60, 1)));

    public static void registerpotion() {

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.HEALING, 
                Ingredient.ofItems(ModItems.GINSENG), 
                Registries.POTION.getEntry(HEALTH_BONUS_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(HEALTH_BONUS_POTION), 
                Ingredient.ofItems(Items.REDSTONE), 
                Registries.POTION.getEntry(LONG_HEALTH_BONUS_POTION));
            builder.registerPotionRecipe(Registries.POTION.getEntry(HEALTH_BONUS_POTION), 
                Ingredient.ofItems(Items.GLOWSTONE_DUST), 
                Registries.POTION.getEntry(STRONG_HEALTH_BONUS_POTION));
        });
    }
}