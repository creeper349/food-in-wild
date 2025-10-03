package com.food_in_wild.item;

import com.food_in_wild.effect.ModEffects;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class BarbecueItems {
    public static final Item GRILLED_UNDEAD_SKEWERS = new BarbecueItem.Builder()
        .maxCookTime(600)
        .baseNutriton(4)
        .cookingNutritionModifier(1)
        .baseSaturation(2.0f)
        .StatusEffect(new StatusEffectInstance(ModEffects.MASTER_OF_UNDEAD, 1200, 1), 1.0f)
        .build();
    public static final Item MUTTON_SKEWERS = new BarbecueItem.Builder()
        .maxCookTime(400)
        .baseNutriton(6)
        .cookingNutritionModifier(2)
        .baseSaturation(4.0f)
        .build();
    public static final Item GRILLED_GARLIC = new BarbecueItem.Builder()
        .maxCookTime(400)
        .baseNutriton(4)
        .cookingNutritionModifier(1)
        .baseSaturation(2.0f)
        .StatusEffect(new StatusEffectInstance(ModEffects.APPETITE_BOOST, 600, 0), 1.0f)
        .build();
    public static final Item GRILLED_ONION_PORKCHOP = new BarbecueItem.Builder()
        .maxCookTime(400)
        .baseNutriton(6)
        .cookingNutritionModifier(2)
        .baseSaturation(4.0f)
        .build();
    public static void register() {
        Registry.register(Registries.ITEM, "food-in-wild:grilled_undead_skewers", GRILLED_UNDEAD_SKEWERS);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GRILLED_UNDEAD_SKEWERS);});
        Registry.register(Registries.ITEM, "food-in-wild:mutton_skewers", MUTTON_SKEWERS);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MUTTON_SKEWERS);});
        Registry.register(Registries.ITEM, "food-in-wild:grilled_garlic", GRILLED_GARLIC);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GRILLED_GARLIC);});
        Registry.register(Registries.ITEM, "food-in-wild:grilled_onion_porkchop", GRILLED_ONION_PORKCHOP);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GRILLED_ONION_PORKCHOP);});
    }
}
