package com.food_in_wild.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import com.food_in_wild.block.crops.ModCrops;
import com.food_in_wild.effect.ModEffects;

public class Ingredients {
    public static final Item DECAY_ESSENCE = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(-2)
            .saturationModifier(0.1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.WITHER, 300, 1), 1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.CORRUPTION, 600, 1), 1.0f)
            .build())
    );

    public static final Item SALT = new Item(new Item.Settings());
    public static final Item GINGER = new AliasedBlockItem(ModCrops.GINGER_BLOCK, new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 200, 0), 0.5f)
            .build()));

    public static final Item CHILI_PEPPER = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 200, 0), 1.0f)
            .build()));

    public static final Item CHILI_PEPPER_SEED = new AliasedBlockItem(ModCrops.CHILI_PEPPER_BLOCK, new Item.Settings());
    public static final Item RAPESEED = new AliasedBlockItem(ModCrops.RAPESEED_PLANT_BLOCK, new Item.Settings());
    public static final Item GARLIC = new AliasedBlockItem(ModCrops.GARLIC_BLOCK, new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 200, 0), 0.5f)
            .build()));

    public static final Item ONION = new AliasedBlockItem(ModCrops.ONION_BLOCK, new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 200, 0), 0.3f)
            .build()));

    public static final Item SUGAR_GARLIC = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.APPETITE_BOOST, 600, 0), 1.0f)
            .build()));

    public static final Item MINCED_GARLIC = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 100, 0), 0.5f)
            .snack()
            .build()));

    public static final Item CHILI_PEPPER_POWDER = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(1.0f)
            .statusEffect(new StatusEffectInstance(ModEffects.SPICY, 100, 0), 1.0f)
            .snack()
            .build()));

    public static final Item SALT_PORK = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(8)
            .saturationModifier(12.8f)
            .statusEffect(new StatusEffectInstance(ModEffects.APPETITE_BOOST, 600, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 300, 0), 1.0f)
            .build()));

    public static final Item CHEESE = new Item(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(1.0f)
            .build()));

    public static void registerIngredients() {
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:decay_essence"), DECAY_ESSENCE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(DECAY_ESSENCE);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:salt"), SALT);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(SALT);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:ginger"), GINGER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GINGER);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:chili_pepper"), CHILI_PEPPER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHILI_PEPPER);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:chili_pepper_seed"), CHILI_PEPPER_SEED);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(CHILI_PEPPER_SEED);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:rapeseed"), RAPESEED);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(RAPESEED);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:garlic"), GARLIC);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GARLIC);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:onion"), ONION);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(ONION);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:sugar_garlic"), SUGAR_GARLIC);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SUGAR_GARLIC);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:minced_garlic"), MINCED_GARLIC);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MINCED_GARLIC);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:chili_pepper_powder"), CHILI_PEPPER_POWDER);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHILI_PEPPER_POWDER);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:salt_pork"), SALT_PORK);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SALT_PORK);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:cheese"), CHEESE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHEESE);});
    }
}
