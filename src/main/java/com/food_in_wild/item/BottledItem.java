package com.food_in_wild.item;

import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import com.food_in_wild.block.bottleblocks.GlassBottleRegister;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.ItemUsageContext;

public class BottledItem extends EdibleItemWithContainer {
    private final Block bottleBlock;
    public BottledItem(Settings settings, Block bottleBlock) {
        super(Items.GLASS_BOTTLE, settings.maxCount(16).recipeRemainder(Items.GLASS_BOTTLE));
        this.bottleBlock = bottleBlock;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
      return UseAction.DRINK;
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos placePos = context.getBlockPos().offset(context.getSide());
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        if (!world.isClient) {
            ItemPlacementContext placementcontext = new ItemPlacementContext(context);
            if (world.getBlockState(placePos).canReplace(placementcontext)) {
                if (world.getBlockState(placePos.down()).isSideSolidFullSquare(world, placePos, Direction.UP)) {
                    BlockState bottleblockstate = this.bottleBlock.getDefaultState();
                    world.setBlockState(placePos, bottleblockstate);
                    world.playSound(null, placePos, SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS);
                    if (!player.isCreative()) {
                        stack.decrement(1);
                    }
                    return ActionResult.SUCCESS;
                }
            }
        }
        return ActionResult.PASS;
    }

    public static final Item OIL_BOTTLE = new BottledItem(new Item.Settings()
        .food(new FoodComponent.Builder()
            .nutrition(2)
            .saturationModifier(0.5f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0), 0.5f)
            .build()),
            GlassBottleRegister.OIL_BOTTLE_BLOCK);

    public static final Item VINEGAR_BOTTLE = new BottledItem(new Item.Settings(), GlassBottleRegister.VINEGAR_BOTTLE_BLOCK);
    public static final Item PURIFIED_WATER_BOTTLE = new BottledItem(new Item.Settings(), GlassBottleRegister.PURIFIED_WATER_BOTTLE_BLOCK) {
        @Override
        public int getMaxUseTime(ItemStack stack, LivingEntity user) {
            return 40;
        }
        @Override
        public UseAction getUseAction(ItemStack stack) {
            return UseAction.DRINK;
        }
        @Override
        public SoundEvent getDrinkSound() {
            return SoundEvents.ENTITY_GENERIC_DRINK;
        }
        @Override
        public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
            ItemStack itemStack = user.getStackInHand(hand);
            user.setStackInHand(hand, itemStack);
            return ItemUsage.consumeHeldItem(world, user, hand);
        }
        @Override
        public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
            if (!((PlayerEntity)user).isCreative()) stack.decrement(1);
            return super.finishUsing(stack, world, user);
        }
    };
    public static final Item MAPLE_SYRUP_BOTTLE = new BottledItem(new Item.Settings().food(new FoodComponent.Builder()
        .nutrition(2).saturationModifier(0.4f).statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 0), 1.0f).alwaysEdible().build()), GlassBottleRegister.MAPLE_SYRUP_BOTTLE_BLOCK);

    public static void register() {
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:oil_bottle"), OIL_BOTTLE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(OIL_BOTTLE);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:vinegar_bottle"), VINEGAR_BOTTLE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(VINEGAR_BOTTLE);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:purified_water_bottle"), PURIFIED_WATER_BOTTLE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(PURIFIED_WATER_BOTTLE);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:maple_syrup"), MAPLE_SYRUP_BOTTLE);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {entries.add(MAPLE_SYRUP_BOTTLE);});
        FuelRegistry.INSTANCE.add(OIL_BOTTLE, 5000);
    }
}
