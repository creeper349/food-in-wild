package com.food_in_wild.block;

import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.minecraft.item.ItemGroups;

public class ModBlockItems {
    public static final BlockItem HERBAL_TANK_ITEM = new BlockItem(
        ModBlocks.HERBAL_TANK, new Item.Settings());

    public static final BlockItem LILY_FLOWER_ITEM = new BlockItem(
        ModBlocks.LILY_FLOWER_BLOCK, new Item.Settings());

    public static final BlockItem SALT_PAN_ITEM = new BlockItem(
        ModBlocks.SALT_PAN, new Item.Settings());

    public static final BlockItem PRESSER_BASE = new BlockItem(
        ModBlocks.PRESSER_BASE, new Item.Settings());

    public static final BlockItem SALT_CRYSTAL_LANTERN = new BlockItem(
        ModBlocks.SALT_CRYSTAL_LANTERN, new Item.Settings());

    public static final BlockItem FERMENTER_ITEM = new BlockItem(
        ModBlocks.FERMENTER_BLOCK, new Item.Settings());

    public static final BlockItem PACKED_CACTUS_ITEM = new BlockItem(
        ModBlocks.PACKED_CACTUS, new Item.Settings());

    public static final BlockItem PACKED_SUGAR_CANE_ITEM = new BlockItem(
        ModBlocks.PACKED_SUGAR_CANE, new Item.Settings());

    public static final BlockItem MORTAR_ITEM = new BlockItem(
        ModBlocks.MORTAR_BLOCK, new Item.Settings());

    public static final BlockItem GINSENG_ITEM = new BlockItem(
        ModBlocks.GINSENG_BLOCK, new Item.Settings());

    public static final BlockItem ALOES = new BlockItem(
        ModBlocks.ALOES_BLOCK, new Item.Settings());
    
    public static final BlockItem STOVE_ITEM = new BlockItem(
        ModBlocks.STOVE_BLOCK, new Item.Settings());

    public static final BlockItem MAPLE_LOG_ITEM = new BlockItem(
        ModBlocks.MAPLE_LOG, new Item.Settings());

    public static final BlockItem MAPLE_LEAVES_ITEM = new BlockItem(
        ModBlocks.MAPLE_LEAVES, new Item.Settings());

    public static final BlockItem MAPLE_SAPLING_ITEM = new BlockItem(
        ModBlocks.MAPLE_SAPLING, new Item.Settings());

    public static final BlockItem SEAGRASS_SALAD = new BlockItem(
        ModBlocks.SEAGRASS_SALAD, new Item.Settings());

    public static final BlockItem CARROT_SALAD = new BlockItem(
        ModBlocks.CARROT_SALAD, new Item.Settings());

    public static final BlockItem FRUIT_SALAD = new BlockItem(
        ModBlocks.FRUIT_SALAD, new Item.Settings());

    public static final BlockItem RICE_FIELD_ITEM = new BlockItem(
        ModBlocks.RICE_FIELD, new Item.Settings());

    public static final BlockItem WOLFBERRY_ITEM = new BlockItem(
        ModBlocks.WOLFBERRY, new Item.Settings());

    public static final BlockItem POT_ITEM = new BlockItem(
        ModBlocks.POT_BLOCK, new Item.Settings());

    public static final BlockItem STONE_FRAGMENT = new BlockItem(
        ModBlocks.STONE_FRAGMENT_BLOCK, new Item.Settings().maxCount(16));

    public static final BlockItem MAPLE_PLANKS_ITEM = new BlockItem(
        ModBlocks.MAPLE_PLANKS, new Item.Settings());
    public static final BlockItem MAPLE_TRAPDOOR_ITEM = new BlockItem(
        ModBlocks.MAPLE_TRAPDOOR, new Item.Settings());
    public static final BlockItem MAPLE_DOOR_ITEM = new BlockItem(
        ModBlocks.MAPLE_DOOR, new Item.Settings());
    public static final BlockItem MAPLE_FENCE_GATE_ITEM = new BlockItem(
        ModBlocks.MAPLE_FENCE_GATE, new Item.Settings());
    public static final BlockItem MAPLE_FENCE_ITEM = new BlockItem(
        ModBlocks.MAPLE_FENCE, new Item.Settings());
    public static final BlockItem MAPLE_STAIRS_ITEM = new BlockItem(
        ModBlocks.MAPLE_STAIRS, new Item.Settings());
    public static final BlockItem MAPLE_SLAB_ITEM = new BlockItem(
        ModBlocks.MAPLE_SLAB, new Item.Settings());
    public static final BlockItem MAPLE_BUTTON = new BlockItem(
        ModBlocks.MAPLE_BUTTON, new Item.Settings());
    public static final BlockItem MAPLE_PRESSURE_PLATE = new BlockItem(
        ModBlocks.MAPLE_PRESSURE_PLATE, new Item.Settings());
    public static final BlockItem STRIPPED_MAPLE_LOG_ITEM = new BlockItem(
        ModBlocks.STRIPPED_MAPLE_LOG, new Item.Settings());

    public static void registerModBlockItems() {

        CompostingChanceRegistry.INSTANCE.add(LILY_FLOWER_ITEM, 0.65f);
        FuelRegistry.INSTANCE.add(MAPLE_LOG_ITEM, 300);
        FuelRegistry.INSTANCE.add(MAPLE_SAPLING_ITEM, 100);
        StrippableBlockRegistry.register(ModBlocks.MAPLE_LOG, ModBlocks.STRIPPED_MAPLE_LOG);

        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:herbal_tank"), HERBAL_TANK_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(HERBAL_TANK_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:lily_flower"), LILY_FLOWER_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(LILY_FLOWER_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:salt_pan"), SALT_PAN_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(SALT_PAN_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:presser_base"), PRESSER_BASE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(PRESSER_BASE);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:salt_crystal_lantern"), SALT_CRYSTAL_LANTERN);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(SALT_CRYSTAL_LANTERN);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:fermenter"), FERMENTER_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(FERMENTER_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:packed_cactus"), PACKED_CACTUS_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(PACKED_CACTUS_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:packed_sugar_cane"), PACKED_SUGAR_CANE_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(PACKED_SUGAR_CANE_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:mortar"), MORTAR_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(MORTAR_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:ginseng_plant"), GINSENG_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(GINSENG_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:aloes"), ALOES);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(ALOES);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:stove"), STOVE_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(STOVE_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_log"), MAPLE_LOG_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(MAPLE_LOG_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_leaves"), MAPLE_LEAVES_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(MAPLE_LEAVES_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_sapling"), MAPLE_SAPLING_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(MAPLE_SAPLING_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:seagrass_salad"), SEAGRASS_SALAD);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(SEAGRASS_SALAD);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:carrot_salad"), CARROT_SALAD);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CARROT_SALAD);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:fruit_salad"), FRUIT_SALAD);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(FRUIT_SALAD);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:rice_field"), RICE_FIELD_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(RICE_FIELD_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:wolfberry_bush"), WOLFBERRY_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {entries.add(WOLFBERRY_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:pot"), POT_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(entries -> {entries.add(POT_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:stone_fragment"), STONE_FRAGMENT);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(STONE_FRAGMENT);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:stripped_maple_log"), STRIPPED_MAPLE_LOG_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_LOG_ITEM);});
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(STRIPPED_MAPLE_LOG_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_planks"), MAPLE_PLANKS_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_PLANKS_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_trapdoor"), MAPLE_TRAPDOOR_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_TRAPDOOR_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_door"), MAPLE_DOOR_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_DOOR_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_fence_gate"), MAPLE_FENCE_GATE_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_FENCE_GATE_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_fence"), MAPLE_FENCE_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_FENCE_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_stairs"), MAPLE_STAIRS_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_STAIRS_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_slab"), MAPLE_SLAB_ITEM);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_SLAB_ITEM);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_button"), MAPLE_BUTTON);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_BUTTON);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_pressure_plate"), MAPLE_PRESSURE_PLATE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {entries.add(MAPLE_PRESSURE_PLATE);});
    }
}
