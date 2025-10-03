package com.food_in_wild;

import net.minecraft.block.Block;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.biome.Biome;

public class ModTags {
    public static final TagKey<Biome> SPAWN_ALOES = ofBiome("spawn_aloes");
    public static final TagKey<Biome> SPAWN_BLUEBERRY = ofBiome("spawn_blueberry");
    public static final TagKey<Biome> SPAWN_WOLFBERRY = ofBiome("spawn_wolfberry");
    public static final TagKey<Biome> SPAWN_GINSENG = ofBiome("spawn_ginseng");
    public static final TagKey<Biome> SPAWN_MINT = ofBiome("spawn_mint");
    public static final TagKey<Biome> SPAWN_STONE_FRAGMENT = ofBiome("spawn_stone_fragment");
    public static final TagKey<Block> MAPLE_LOGS = ofBlock("maple_logs");

    public static void register() {}

    private static TagKey<Biome> ofBiome(String id) {
        return TagKey.of(RegistryKeys.BIOME, Identifier.of(FoodInWild.MOD_ID, id));
    }

    private static TagKey<Block> ofBlock(String id) {
        return TagKey.of(RegistryKeys.BLOCK, Identifier.of(FoodInWild.MOD_ID, id));
    }
}
