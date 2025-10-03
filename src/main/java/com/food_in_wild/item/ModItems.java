package com.food_in_wild.item;

import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.block.crops.ModCrops;
import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.item.nbt.ModDataComponents;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class ModItems {
    public static final Item PESTLE = new Pestle(new Item.Settings());
    public static final Item GINSENG = new Ginseng(new Item.Settings());
    public static final Item MINT = new Mint(new Item.Settings());
    public static final Item MINT_CANDY = new MintCandy(new Item.Settings());
    public static final Item ALOES_LEAVES = new AloesLeavesItem(new Item.Settings());
    public static final Item CHILI_PEPPER_SPRAY = new ChiliPepperSpray(new Item.Settings());
    public static final Item BLUEBERRY = new AliasedBlockItem(ModBlocks.BLUEBERRY, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.4f).statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 100, 0), 0.8f).build()));
    public static final Item CABBAGE_SEED = new AliasedBlockItem(ModCrops.CABBAGE_BLOCK, new Item.Settings());
    public static final Item CABBAGE_LEAVE = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.4f).build()));
    public static final Item SPICY_CABBAGE = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.4f).statusEffect(new StatusEffectInstance(ModEffects.APPETITE_BOOST, 400, 0), 1.0f).build()));
    public static final Item RICE = new AliasedBlockItem(ModCrops.RICE_BLOCK, new Item.Settings());
    public static final Item WOLFBERRY = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.2f).statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 100, 0), 0.8f).build()));
    public static final Item TOAST = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(5.0f).snack().build()));
    public static final Item SWEET_BERRIES_JAM = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.2f).snack().build()));
    public static final Item SWEET_BERRIES_JAM_TOAST = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(3).saturationModifier(6.0f).snack().build()));
    public static final Item BLUEBERRY_JAM = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.2f).snack().statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 100, 0), 0.8f).build()));
    public static final Item BLUEBERRY_JAM_TOAST = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(3).saturationModifier(6.0f).snack().statusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0), 1.0f).build()));
    public static final Item CHEESE_TOAST = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(5).saturationModifier(6.0f).snack().build()));
    public static final Item GLOW_BERRIES_JAM = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.2f).snack().build()));
    public static final Item GLOW_BERRIES_JAM_TOAST = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(3).saturationModifier(6.0f).snack().statusEffect(new StatusEffectInstance(StatusEffects.GLOWING, 300, 0), 1.0f).build()));
    public static final Item SANDWICH = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(12).saturationModifier(12.8f).build()));
    public static final Item COOKED_RICE = new EdibleItemWithContainer(Items.BOWL, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(5).saturationModifier(6.0f).build()).maxCount(16));
    public static final Item PUMPKIN_RICE = new EdibleItemWithContainer(Items.BOWL, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(8).saturationModifier(8.0f).build()).maxCount(16));
    public static final Item FRIED_RICE = new EdibleItemWithContainer(Items.BOWL, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(10).saturationModifier(8.0f).build()).maxCount(16));
    public static final Item FISH_SOUP = new EdibleItemWithContainer(Items.BOWL, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(10).saturationModifier(8.0f).statusEffect(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 300, 0), 1.0f).build()).maxCount(16));
    public static final Item CHICKEN_SOUP = new EdibleItemWithContainer(Items.BOWL, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(8).saturationModifier(8.0f).statusEffect(new StatusEffectInstance(ModEffects.HEALTH_BONUS, 3600, 0), 1.0f).build()).maxCount(16));
    public static final Item GINSENG_TEA = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(ModEffects.HEALTH_BONUS, 9600, 1), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item WOLFBERRY_TEA = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 600, 0), 1.0f)
        .statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 600, 0), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item MINT_TEA = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(1).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(ModEffects.COOL, 14400, 0), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item MAPLE_TEA = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(StatusEffects.HASTE, 3600, 0), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item GINGER_TEA = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(ModEffects.WARMTH, 14400, 0), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item ALOES_JUICE = new Drinks(Items.GLASS_BOTTLE, new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.5f).statusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 2400, 0), 1.0f).alwaysEdible().build()).maxCount(16));
    public static final Item PICKLED_GINGER = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(1.0f).statusEffect(new StatusEffectInstance(ModEffects.WARMTH, 9600, 0), 1.0f).alwaysEdible().build()));
    public static final Item ALOES_PORRIDGE = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(5).saturationModifier(6.0f).statusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 2400, 0), 1.0f).build()));
    public static final Item MAPLE_SYRUP_MUFFIN = new Item(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(6).saturationModifier(6.0f).build()));
    public static void registerAllItems() {
        Registry.register(Registries.ITEM, "food-in-wild:pestle", PESTLE);
        Registry.register(Registries.ITEM, "food-in-wild:ginseng", GINSENG);
        Registry.register(Registries.ITEM, "food-in-wild:mint", MINT);
        Registry.register(Registries.ITEM, "food-in-wild:mint_candy", MINT_CANDY);
        Registry.register(Registries.ITEM, "food-in-wild:aloes_leaves", ALOES_LEAVES);
        Registry.register(Registries.ITEM, "food-in-wild:chili_pepper_spray", CHILI_PEPPER_SPRAY);
        Registry.register(Registries.ITEM, "food-in-wild:blueberry", BLUEBERRY);
        Registry.register(Registries.ITEM, "food-in-wild:cabbage_seed", CABBAGE_SEED);
        Registry.register(Registries.ITEM, "food-in-wild:cabbage_leave", CABBAGE_LEAVE);
        Registry.register(Registries.ITEM, "food-in-wild:rice", RICE);
        Registry.register(Registries.ITEM, "food-in-wild:wolfberry", WOLFBERRY);
        Registry.register(Registries.ITEM, "food-in-wild:toast", TOAST);
        Registry.register(Registries.ITEM, "food-in-wild:sweet_berries_jam", SWEET_BERRIES_JAM);
        Registry.register(Registries.ITEM, "food-in-wild:sweet_berries_jam_toast", SWEET_BERRIES_JAM_TOAST);
        Registry.register(Registries.ITEM, "food-in-wild:blueberry_jam", BLUEBERRY_JAM);
        Registry.register(Registries.ITEM, "food-in-wild:blueberry_jam_toast", BLUEBERRY_JAM_TOAST);
        Registry.register(Registries.ITEM, "food-in-wild:cheese_toast", CHEESE_TOAST);
        Registry.register(Registries.ITEM, "food-in-wild:glow_berries_jam", GLOW_BERRIES_JAM);
        Registry.register(Registries.ITEM, "food-in-wild:glow_berries_jam_toast", GLOW_BERRIES_JAM_TOAST);
        Registry.register(Registries.ITEM, "food-in-wild:sandwich", SANDWICH);
        Registry.register(Registries.ITEM, "food-in-wild:cooked_rice", COOKED_RICE);
        Registry.register(Registries.ITEM, "food-in-wild:pumpkin_rice", PUMPKIN_RICE);
        Registry.register(Registries.ITEM, "food-in-wild:fried_rice", FRIED_RICE);
        Registry.register(Registries.ITEM, "food-in-wild:fish_soup", FISH_SOUP);
        Registry.register(Registries.ITEM, "food-in-wild:wolfberry_tea", WOLFBERRY_TEA);
        Registry.register(Registries.ITEM, "food-in-wild:ginseng_tea", GINSENG_TEA);
        Registry.register(Registries.ITEM, "food-in-wild:mint_tea", MINT_TEA);
        Registry.register(Registries.ITEM, "food-in-wild:ginger_tea", GINGER_TEA);
        Registry.register(Registries.ITEM, "food-in-wild:maple_tea", MAPLE_TEA);
        Registry.register(Registries.ITEM, "food-in-wild:pickled_ginger", PICKLED_GINGER);
        Registry.register(Registries.ITEM, "food-in-wild:aloes_juice", ALOES_JUICE);
        Registry.register(Registries.ITEM, "food-in-wild:chicken_soup", CHICKEN_SOUP);
        Registry.register(Registries.ITEM, "food-in-wild:aloes_porridge", ALOES_PORRIDGE);
        Registry.register(Registries.ITEM, "food-in-wild:maple_syrup_muffin", MAPLE_SYRUP_MUFFIN);
        Registry.register(Registries.ITEM, "food-in-wild:spicy_cabbage", SPICY_CABBAGE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {entries.add(PESTLE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(GINSENG);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(MINT);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MINT_CANDY);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(ALOES_LEAVES);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {entries.add(CHILI_PEPPER_SPRAY);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(BLUEBERRY);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(CABBAGE_SEED);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CABBAGE_LEAVE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SPICY_CABBAGE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(RICE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(WOLFBERRY);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(PICKLED_GINGER);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(TOAST);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SWEET_BERRIES_JAM);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SWEET_BERRIES_JAM_TOAST);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(BLUEBERRY_JAM);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(BLUEBERRY_JAM_TOAST);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHEESE_TOAST);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GLOW_BERRIES_JAM);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GLOW_BERRIES_JAM_TOAST);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SANDWICH);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MAPLE_SYRUP_MUFFIN);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(COOKED_RICE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(PUMPKIN_RICE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(FRIED_RICE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(ALOES_PORRIDGE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(FISH_SOUP);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(WOLFBERRY_TEA);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GINSENG_TEA);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MINT_TEA);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(GINGER_TEA);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MAPLE_TEA);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(ALOES_JUICE);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHICKEN_SOUP);});
        ModDataComponents.register();
        BarbecueItems.register();
        HerbsItem.RegisterHerbs();
        Ingredients.registerIngredients();
        Stews.registerStews();
        BottledItem.register();
    }
}
