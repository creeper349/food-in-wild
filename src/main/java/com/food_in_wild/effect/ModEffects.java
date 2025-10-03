package com.food_in_wild.effect;

import com.food_in_wild.effect.potion.CorruptionPotion;
import com.food_in_wild.effect.potion.HealthBonusPotion;
import com.food_in_wild.effect.potion.WitherPotion;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static final RegistryEntry<StatusEffect> MASTER_OF_UNDEAD =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:master_of_undead"),
            new MasterOfUndeadEffect()
        );

    public static final RegistryEntry<StatusEffect> AMBASSADOR_OF_NATURE =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:ambassador_of_nature"),
            new AmbassadorOfNatureEffect()
        );

    public static final RegistryEntry<StatusEffect> FRIEND_OF_ANIMALS =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:friend_of_animals"),
            new FriendOfAnimalsEffect()
        );

    public static final RegistryEntry<StatusEffect> CORRUPTION =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:corruption"),
            new CorruptionEffect()
        );

    public static final RegistryEntry<StatusEffect> HEALTH_BONUS =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:health_bonus"),
            new HealthBonusEffect()
        );

    public static final RegistryEntry<StatusEffect> SPICY =
        Registry.registerReference(
            Registries.STATUS_EFFECT,
            Identifier.of("food-in-wild:spicy"),
            new SpicyEffect()
        );

    public static final RegistryEntry<StatusEffect> APPETITE_BOOST =
        Registry.registerReference(
            Registries.STATUS_EFFECT, 
            Identifier.of("food-in-wild:appetite_boost"), 
            new AppetiteBoostEffect()
        );

    public static final RegistryEntry<StatusEffect> CHILL =
        Registry.registerReference(
            Registries.STATUS_EFFECT, 
            Identifier.of("food-in-wild:chill"), 
            new ChillEffect()
        );

    public static final RegistryEntry<StatusEffect> HEATSTROKE =
        Registry.registerReference(
            Registries.STATUS_EFFECT, 
            Identifier.of("food-in-wild:heatstroke"), 
            new HeatStrokeEffect()
        );

    public static final RegistryEntry<StatusEffect> COOL = register("cool", new StatusEffect(StatusEffectCategory.BENEFICIAL, 0x6495ED) {});
    public static final RegistryEntry<StatusEffect> WARMTH = register("warm", new StatusEffect(StatusEffectCategory.BENEFICIAL, 0xFFDEAD) {});

    private static RegistryEntry<StatusEffect> register(String id, StatusEffect effect) {
        return Registry.registerReference(Registries.STATUS_EFFECT, Identifier.of("food-in-wild", id), effect);
    }

    public static void RegisterEffects() {
        
        CorruptionPotion.registerpotion();
        HealthBonusPotion.registerpotion();
        WitherPotion.registerpotion();
    }
}
