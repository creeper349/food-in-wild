package com.food_in_wild.worldgen;

import com.food_in_wild.ModTags;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.PlacedFeature;

public class ModFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_TREE =
            RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of("food-in-wild", "maple_tree"));
    public static final RegistryKey<PlacedFeature> MAPLE_TREE_PLACED =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild", "maple_tree"));

    public static void register() {
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_GINSENG),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:ginseng_patch")));
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_MINT),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:mint_patch")));
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_ALOES),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:aloes_patch")));
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(BiomeKeys.FOREST),
                GenerationStep.Feature.VEGETAL_DECORATION, MAPLE_TREE_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_BLUEBERRY),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:blueberry_patch")));
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_WOLFBERRY),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:wolfberry_patch")));
        BiomeModifications.addFeature(BiomeSelectors.tag(ModTags.SPAWN_STONE_FRAGMENT),
                GenerationStep.Feature.VEGETAL_DECORATION, RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of("food-in-wild:stone_fragment_patch")));
    }
}