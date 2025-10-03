package com.food_in_wild.item;

import com.food_in_wild.block.AloesBlock;
import com.food_in_wild.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class AloesLeavesItem extends Item {
    public AloesLeavesItem(Item.Settings settings) {
        super(settings.food(new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(0.2f)
            .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0), 0.5f)
            .statusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 300, 0), 1.0f)
            .build()));
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        BlockPos above = pos.up();
        if (!world.isClient && world.getBlockState(above).isAir()) {
            Block block = world.getBlockState(pos).getBlock();
            if (block.getDefaultState().isIn(BlockTags.SAND) || block.getDefaultState().isOf(Blocks.GRAVEL) || block.getDefaultState().isOf(Blocks.COARSE_DIRT)) {
                BlockState setblock = ModBlocks.ALOES_BLOCK.getDefaultState().with(AloesBlock.STAGE, 0);
                world.setBlockState(above, setblock);
                if (!context.getPlayer().isCreative()) {context.getStack().decrement(1);}
                world.playSound(null, above.getX(), above.getY(), above.getZ(), SoundEvents.BLOCK_WOOL_PLACE, SoundCategory.BLOCKS);
                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        if (entity instanceof LivingEntity livingEntity && user.isSneaking()) {
            livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, 300, 0), user);
            if (user.getWorld().getRandom().nextInt(2) == 0) {
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.POISON, 100, 0), user);
            }
            if (!user.isCreative()) {stack.decrement(1);}
            user.getWorld().playSound(user, livingEntity.getBlockPos().getX(), livingEntity.getBlockPos().getY(), livingEntity.getBlockPos().getZ(), 
                SoundEvents.BLOCK_WOOL_PLACE, SoundCategory.PLAYERS);
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }
}
