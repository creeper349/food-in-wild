package com.food_in_wild.block.bottleblocks;

import com.food_in_wild.item.BottledItem;

import net.minecraft.block.Block;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class GlassBottleRegister {
    public static final Block GLASS_BOTTLE_BLOCK = new GlassBottleBlock();
    public static final Block WATER_BOTTLE_BLOCK = new GlassBottleContent(() -> PotionContentsComponent.createStack(Items.POTION, Potions.WATER));
    public static final Block OIL_BOTTLE_BLOCK = new GlassBottleContent(() -> new ItemStack(BottledItem.OIL_BOTTLE));
    public static final Block HONEY_BOTTLE_BLOCK = new GlassBottleContent(() -> new ItemStack(Items.HONEY_BOTTLE));
    public static final Block VINEGAR_BOTTLE_BLOCK = new GlassBottleContent(() -> new ItemStack(BottledItem.VINEGAR_BOTTLE));
    public static final Block PURIFIED_WATER_BOTTLE_BLOCK = new GlassBottleContent(() -> new ItemStack(BottledItem.PURIFIED_WATER_BOTTLE));
    public static final Block MAPLE_SYRUP_BOTTLE_BLOCK = new GlassBottleContent(() -> new ItemStack(BottledItem.MAPLE_SYRUP_BOTTLE));

    public static void register() {
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:glass_bottle_block"), GLASS_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:water_bottle_block"), WATER_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:oil_bottle_block"), OIL_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:honey_bottle_block"), HONEY_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:vinegar_bottle_block"), VINEGAR_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:purified_water_bottle_block"), PURIFIED_WATER_BOTTLE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_syrup_bottle_block"), MAPLE_SYRUP_BOTTLE_BLOCK);
    }
}
