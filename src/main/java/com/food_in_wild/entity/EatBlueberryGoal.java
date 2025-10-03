package com.food_in_wild.entity;

import com.food_in_wild.block.BlueBerryBlock;
import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.block.WolfberryBlock;
import com.food_in_wild.item.ModItems;

import net.minecraft.block.BlockState;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.ai.goal.MoveToTargetPosGoal;
import net.minecraft.entity.passive.FoxEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldView;

public class EatBlueberryGoal extends MoveToTargetPosGoal {
    protected int timer;
    protected FoxEntity fox;
    public EatBlueberryGoal(final FoxEntity foxEntity, final double speed, final int range, final int maxYDifference) {
        super(foxEntity, speed, range, maxYDifference);
        this.fox = foxEntity;
    }

    @Override
    protected boolean isTargetPos(WorldView world, BlockPos pos) {
        BlockState blockState = world.getBlockState(pos);
        return ((blockState.isOf(ModBlocks.BLUEBERRY) && (Integer)blockState.get(BlueBerryBlock.AGE) == 5))
          || ((blockState.isOf(ModBlocks.WOLFBERRY) && (Integer)blockState.get(WolfberryBlock.STAGE) == 2));
    }

    @Override
    public double getDesiredDistanceToTarget() {
        return 2.0;
    }

    @Override
    public boolean shouldResetPath() {
        return this.tryingTime % 100 == 0;
    }

    @Override
    public void tick() {
        if (this.hasReached()) {
            if (this.timer >= 40) {
                this.eatBerries();
            } else {
                ++this.timer;
            }
        } else if (!this.hasReached() && this.fox.getWorld().getRandom().nextFloat() < 0.05F) {
            this.fox.playSound(SoundEvents.ENTITY_FOX_SNIFF, 1.0F, 1.0F);
        }

        super.tick();
    }

    protected void eatBerries() {
        if (this.fox.getWorld().getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) {
            BlockState blockState = this.fox.getWorld().getBlockState(this.targetPos);

            if (blockState.isOf(ModBlocks.BLUEBERRY)) {
                this.pickBlueberry(blockState);
            } else if (blockState.isOf(ModBlocks.WOLFBERRY)) {
                ((WolfberryBlock)blockState.getBlock()).dropBerries(blockState, this.fox.getWorld(), targetPos);
            }
        }
    }

    private void pickBlueberry(BlockState state) {
        int age = (Integer)state.get(BlueBerryBlock.AGE);
        if (age == 5) {
            this.fox.getWorld().setBlockState(this.targetPos, state.with(BlueBerryBlock.AGE, 2));
            this.fox.getWorld().playSound(this.fox, this.targetPos, SoundEvents.BLOCK_SWEET_BERRY_BUSH_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, 1.0F);
            ItemStack itemStack = new ItemStack(ModItems.BLUEBERRY, this.fox.getWorld().getRandom().nextInt(3) + 1);
            this.fox.getWorld().spawnEntity(new ItemEntity(this.fox.getWorld(), this.fox.getX(), this.fox.getY(), this.fox.getZ(), itemStack));
        }
    }

    @Override
    public boolean canStart() {
        return !this.fox.isSleeping() && super.canStart();
    }

    @Override
    public void start() {
        this.timer = 0;
        this.fox.setSitting(false);
        super.start();
    }
}
