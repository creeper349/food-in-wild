package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;

import com.food_in_wild.block.ModBlockItems;
import com.food_in_wild.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.LilyPadBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

@Mixin(LilyPadBlock.class)
public abstract class LilyPadMixin extends Block {
    public LilyPadMixin(Settings settings) {
        super(settings);
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }
    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(150)==0) {
            boolean hasFlowerNearby = false;

            BlockPos.Mutable check = new BlockPos.Mutable();
            for (int dx = -3; dx <= 3 && !hasFlowerNearby; dx++) {
                for (int dz = -3; dz <= 3 && !hasFlowerNearby; dz++) {
                    check.set(pos.getX() + dx, pos.getY(), pos.getZ() + dz);
                    if (world.getBlockState(check).isOf(ModBlocks.LILY_FLOWER_BLOCK)) {
                        hasFlowerNearby = true;
                    }
                }
            }
            if (!hasFlowerNearby) {
                world.setBlockState(pos, ModBlocks.LILY_FLOWER_BLOCK.getDefaultState());
            }
        }
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (player.getMainHandStack().isOf(ModBlockItems.LILY_FLOWER_ITEM)) {
            world.setBlockState(pos, ModBlocks.LILY_FLOWER_BLOCK.getDefaultState());
            world.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_LILY_PAD_PLACE, SoundCategory.BLOCKS);
            if (!player.isCreative()) {
                player.getMainHandStack().decrement(1);
            }
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }
}