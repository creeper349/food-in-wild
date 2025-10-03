package com.food_in_wild.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockSetType;

import java.util.List;
import java.util.Optional;

import com.food_in_wild.block.blockentity.ModBlockEntities;
import com.food_in_wild.block.bottleblocks.GlassBottleRegister;
import com.food_in_wild.block.crops.ModCrops;
import com.food_in_wild.block.modrecipes.RecipeDeserializer;
import com.food_in_wild.block.screenhandlers.ModScreenHandlers;
import com.food_in_wild.block.template.ClusterLikeBlock;
import com.food_in_wild.block.template.ClusterLikeBlockItems;
import com.food_in_wild.block.template.SaladLikeBlocks;
import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.item.Ingredients;
import com.food_in_wild.item.ModItems;
import com.food_in_wild.worldgen.ModFeatures;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.FenceBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.MapColor;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.PressurePlateBlock;
import net.minecraft.block.SaplingBlock;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.WoodType;
import net.minecraft.block.AbstractBlock.OffsetType;
import net.minecraft.block.AbstractBlock.Settings;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class ModBlocks {
    public static final Block HERBAL_TANK = new Block(
        AbstractBlock.Settings.copy(Blocks.CAULDRON)
    );

    public static final Block LILY_FLOWER_BLOCK = new LilyFlowerBlock(
        AbstractBlock.Settings.create()
            .breakInstantly()
            .sounds(BlockSoundGroup.LILY_PAD)
            .mapColor(MapColor.PINK)
            .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block SALT_PAN = new SaltPanBlock(
        AbstractBlock.Settings.create()
        .strength(0.5f)
        .mapColor(MapColor.BLACK)
        .requiresTool()
    );

    public static final Block PRESSER_BASE = new PresserBaseBlock(
        AbstractBlock.Settings.create()
        .strength(1.0f)
        .requiresTool()
        .mapColor(MapColor.BLACK)
        .pistonBehavior(PistonBehavior.BLOCK)
    );

    public static final Block SALT_CRYSTAL_LANTERN = new Block(
        AbstractBlock.Settings.create()
        .strength(0.3f)
        .sounds(BlockSoundGroup.GLASS)
        .mapColor(MapColor.WHITE)
        .luminance((state) -> {return 15;})
    );

    public static final Block FERMENTER_BLOCK = new FermenterBlock(
        AbstractBlock.Settings.create()
        .strength(1.0f)
        .requiresTool()
        .mapColor(MapColor.PALE_YELLOW)
        .pistonBehavior(PistonBehavior.BLOCK)
    );

    public static final Block POT_BLOCK = new PotBlock(
        AbstractBlock.Settings.create()
        .strength(1.0f)
        .requiresTool()
        .sounds(BlockSoundGroup.COPPER)
        .mapColor(MapColor.ORANGE)
        .pistonBehavior(PistonBehavior.BLOCK)
    );

    public static final Block GINSENG_BLOCK = new GinsengBlock(
        AbstractBlock.Settings.create()
        .breakInstantly()
        .noCollision()
        .offset(OffsetType.XZ)
        .sounds(BlockSoundGroup.GRASS)
        .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block MINT_BLOCK = new MintBlock(
        AbstractBlock.Settings.create()
        .breakInstantly()
        .noCollision()
        .sounds(BlockSoundGroup.PINK_PETALS)
        .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block ALOES_BLOCK = new AloesBlock(
        AbstractBlock.Settings.create()
        .strength(0.1f)
        .noCollision()
        .sounds(BlockSoundGroup.WOOL)
        .mapColor(MapColor.DARK_GREEN)
        .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block BLUEBERRY = new BlueBerryBlock(
        AbstractBlock.Settings.create()
        .breakInstantly()
        .noCollision()
        .ticksRandomly()
        .sounds(BlockSoundGroup.CROP)
        .mapColor(MapColor.GREEN)
        .pistonBehavior(PistonBehavior.DESTROY)
    );

    public static final Block WOLFBERRY = new WolfberryBlock(
        AbstractBlock.Settings.create()
        .strength(1.0f)
        .noCollision()
        .ticksRandomly()
        .sounds(BlockSoundGroup.WOOD)
        .mapColor(MapColor.GREEN)
        .pistonBehavior(PistonBehavior.IGNORE)
    );

    public static final Block PACKED_CACTUS = new PackedCactusBlock(AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN));
    public static final Block PACKED_SUGAR_CANE = new PackedSugarCaneBlock(AbstractBlock.Settings.create().mapColor(MapColor.GREEN));
    public static final Block MORTAR_BLOCK = new MortarBlock(AbstractBlock.Settings.create());
    public static final Block STOVE_BLOCK = new StoveBlock(AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).luminance((state) -> {
        return (Boolean)state.get(StoveBlock.LIT) ? 15 : 0;}).requiresTool().strength(1.5f, 3.0f));
    public static final Block BOWL_BLOCK = new BowlBlock(AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).strength(0.3f).sounds(BlockSoundGroup.WOOD).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));

    public static final Block MINT_CANDY_BLOCK = new ClusterLikeBlock(AbstractBlock.Settings.create(),
        ModItems.MINT_CANDY, SoundEvents.BLOCK_STONE_PLACE, SoundEvents.BLOCK_STONE_BREAK, 
        new FoodComponent.Builder().nutrition(1).saturationModifier(0.2f).alwaysEdible().snack().statusEffect(new StatusEffectInstance(ModEffects.COOL, 3600, 0), 1.0f)
        .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 0), 1.0f).build(), 2.0);

    public static final Block ONION_BLOCK = new ClusterLikeBlock(AbstractBlock.Settings.create(),
        Ingredients.ONION, 4.0);

    public static final Block MAPLE_LOG = new PillarBlock(AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(2.0f).sounds(BlockSoundGroup.WOOD).burnable());
    public static final Block MAPLE_LEAVES = new LeavesBlock(AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).strength(0.2f).ticksRandomly().sounds(BlockSoundGroup.GRASS).allowsSpawning(Blocks::canSpawnOnLeaves)
        .nonOpaque().suffocates(Blocks::never).blockVision(Blocks::never).burnable().pistonBehavior(PistonBehavior.DESTROY).solidBlock(Blocks::never));

    public static final Block MAPLE_SAPLING = new SaplingBlock(new SaplingGenerator("food-in-wild:maple_sapling", Optional.empty(), Optional.of(ModFeatures.MAPLE_TREE), Optional.empty()), 
        AbstractBlock.Settings.copy(Blocks.OAK_SAPLING));

    public static final Block POTTED_GINSENG_PLANT = new FlowerPotBlock(GINSENG_BLOCK, AbstractBlock.Settings.create().breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    public static final Block POTTED_ALOES = new FlowerPotBlock(ALOES_BLOCK, AbstractBlock.Settings.create().breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
    public static final Block POTTED_MAPLE_SAPLING = new FlowerPotBlock(MAPLE_SAPLING, AbstractBlock.Settings.create().breakInstantly().nonOpaque().pistonBehavior(PistonBehavior.DESTROY));

    public static final Block SEAGRASS_SALAD = new SaladLikeBlocks(AbstractBlock.Settings.create(), List.of(new StatusEffectInstance(StatusEffects.WATER_BREATHING, 3600, 0)), 6, 7.2f);
    public static final Block CARROT_SALAD = new SaladLikeBlocks(AbstractBlock.Settings.create(), List.of(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0)), 9, 10.6f);
    public static final Block FRUIT_SALAD = new SaladLikeBlocks(AbstractBlock.Settings.create(), List.of(new StatusEffectInstance(StatusEffects.REGENERATION, 300, 0)), 8, 9.6f);

    public static final Block GLASS_BOTTLE_HANGING = new HangingBottleBlock(AbstractBlock.Settings.copy(GlassBottleRegister.GLASS_BOTTLE_BLOCK));

    public static final Block RICE_FIELD = new RiceFieldBlock(AbstractBlock.Settings.create().mapColor(MapColor.DIRT_BROWN).strength(0.5f).sounds(BlockSoundGroup.GRAVEL));
    public static final Block STONE_FRAGMENT_BLOCK = new StoneFragmentBlock(AbstractBlock.Settings.create().mapColor(MapColor.STONE_GRAY).strength(0.1f).noCollision().sounds(BlockSoundGroup.STONE));

    public static final Block MAPLE_PLANKS = new Block(AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).strength(2.0f, 3.0f).instrument(NoteBlockInstrument.BASS).sounds(BlockSoundGroup.WOOD).burnable());
    public static final Block MAPLE_TRAPDOOR = new TrapdoorBlock(BlockSetType.OAK, AbstractBlock.Settings.create().mapColor(MapColor.OAK_TAN).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static final Block MAPLE_DOOR = new DoorBlock(BlockSetType.OAK, AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static final Block MAPLE_FENCE_GATE = new FenceGateBlock(WoodType.OAK, AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable());
    public static final Block MAPLE_FENCE = new FenceBlock(AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD));
    public static final Block MAPLE_STAIRS = new StairsBlock(MAPLE_PLANKS.getDefaultState(), Settings.copy(MAPLE_PLANKS));
    public static final Block MAPLE_SLAB = new SlabBlock(AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).burnable().sounds(BlockSoundGroup.WOOD));
    public static final Block MAPLE_BUTTON = new ButtonBlock(BlockSetType.OAK, 30, AbstractBlock.Settings.create().noCollision().strength(0.5F).pistonBehavior(PistonBehavior.DESTROY));
    public static final Block MAPLE_PRESSURE_PLATE = new PressurePlateBlock(BlockSetType.OAK, AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static final Block STRIPPED_MAPLE_LOG = new PillarBlock(AbstractBlock.Settings.copy(MAPLE_LOG));

    public static void registerModBlocks() {
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:herbal_tank"), HERBAL_TANK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:lily_flower"), LILY_FLOWER_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:salt_pan"), SALT_PAN);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:presser_base"), PRESSER_BASE);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:salt_crystal_lantern"), SALT_CRYSTAL_LANTERN);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:fermenter"), FERMENTER_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:packed_cactus"), PACKED_CACTUS);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:packed_sugar_cane"), PACKED_SUGAR_CANE);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:mortar"), MORTAR_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:ginseng_plant"), GINSENG_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:mint"), MINT_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:mint_candy"), MINT_CANDY_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:potted_ginseng_plant"), POTTED_GINSENG_PLANT);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:onion_block"), ONION_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:aloes"), ALOES_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:potted_aloes"), POTTED_ALOES);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:stove"), STOVE_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_log"), MAPLE_LOG);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_leaves"), MAPLE_LEAVES);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_sapling"), MAPLE_SAPLING);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:potted_maple_sapling"), POTTED_MAPLE_SAPLING);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:bowl_block"), BOWL_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:seagrass_salad"), SEAGRASS_SALAD);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:carrot_salad"), CARROT_SALAD);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:fruit_salad"), FRUIT_SALAD);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:blueberry"), BLUEBERRY);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:glass_bottle_hanging"), GLASS_BOTTLE_HANGING);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:rice_field"), RICE_FIELD);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:wolfberry_bush"), WOLFBERRY);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:pot"), POT_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:stone_fragment"), STONE_FRAGMENT_BLOCK);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_planks"), MAPLE_PLANKS);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_trapdoor"), MAPLE_TRAPDOOR);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_door"), MAPLE_DOOR);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_fence_gate"), MAPLE_FENCE_GATE);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_fence"), MAPLE_FENCE);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_stairs"), MAPLE_STAIRS);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_slab"), MAPLE_SLAB);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_button"), MAPLE_BUTTON);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:maple_pressure_plate"), MAPLE_PRESSURE_PLATE);
        Registry.register(Registries.BLOCK, Identifier.of("food-in-wild:stripped_maple_log"), STRIPPED_MAPLE_LOG);
        ModCrops.register();
        ModBlockEntities.register();
        ModScreenHandlers.register();
        GlassBottleRegister.register();
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            System.out.println("(food-in-wild) Server started, loading fermenter recipes...");
            RecipeDeserializer.loadRecipes(server);
        });
        CompostingChanceRegistry.INSTANCE.add(ModItems.GINSENG, 0.65f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.MINT, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(ModBlockItems.GINSENG_ITEM, 0.8f);
        CompostingChanceRegistry.INSTANCE.add(ModBlockItems.ALOES, 0.8f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.ALOES_LEAVES, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(ModBlockItems.MAPLE_SAPLING_ITEM, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(ModBlockItems.MAPLE_LEAVES_ITEM, 0.3f);
        CompostingChanceRegistry.INSTANCE.add(ModItems.BLUEBERRY, 0.3f);
        ClusterLikeBlockItems.register(ModItems.MINT_CANDY, (ClusterLikeBlock)MINT_CANDY_BLOCK);
        ClusterLikeBlockItems.register(Ingredients.ONION, (ClusterLikeBlock)ONION_BLOCK);
    }
}
