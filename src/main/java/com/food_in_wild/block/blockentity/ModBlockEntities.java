package com.food_in_wild.block.blockentity;

import com.food_in_wild.block.ModBlocks;

import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModBlockEntities {
    public static BlockEntityType<FermenterBlockEntity> FERMENTER;
    public static BlockEntityType<MortarBlockEntity> MORTAR;
    public static BlockEntityType<StoveBlockEntity> STOVE;
    public static BlockEntityType<BowlBlockEntity> BOWL;
    public static BlockEntityType<PotBlockEntity> POT;
    public static void register() {
        FERMENTER = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("food-in-wild:fermenter"), 
            BlockEntityType.Builder.<FermenterBlockEntity>create(FermenterBlockEntity::new, ModBlocks.FERMENTER_BLOCK).build());
        MORTAR = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("food-in-wild:mortar"), 
            BlockEntityType.Builder.<MortarBlockEntity>create(MortarBlockEntity::new, ModBlocks.MORTAR_BLOCK).build());
        STOVE = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("food-in-wild:stove"), 
            BlockEntityType.Builder.<StoveBlockEntity>create(StoveBlockEntity::new, ModBlocks.STOVE_BLOCK).build());
        BOWL = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("food-in-wild:bowl"), 
            BlockEntityType.Builder.<BowlBlockEntity>create(BowlBlockEntity::new, ModBlocks.BOWL_BLOCK).build());
        POT = Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of("food-in-wild:pot"), 
            BlockEntityType.Builder.<PotBlockEntity>create(PotBlockEntity::new, ModBlocks.POT_BLOCK).build());
        PseudoFluidType.register();
        BowlBlockEntity.BowlRecipe.registerRecipes();
    }
}