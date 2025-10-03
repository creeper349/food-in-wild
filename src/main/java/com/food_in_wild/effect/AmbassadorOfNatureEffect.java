package com.food_in_wild.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.Fertilizable;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvents;
import net.minecraft.sound.SoundCategory;

public class AmbassadorOfNatureEffect extends StatusEffect {
    public AmbassadorOfNatureEffect() {
        super(StatusEffectCategory.NEUTRAL, 0x008000);
    }
    
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        int interval = 60 / (Math.min(2, amplifier) + 1);
        return (duration % interval == 0);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        
        World world = entity.getWorld();
        BlockPos blockPos = entity.getBlockPos().down();
        BlockState state = world.getBlockState(blockPos);
        Block blockbelow = state.getBlock();

        if (blockbelow instanceof Fertilizable fertilizable) {
            if (fertilizable.isFertilizable(world, blockPos, state)) {
                if (world instanceof ServerWorld serverworld) {
                    if (fertilizable.canGrow(serverworld, serverworld.random, blockPos, state)) {
                        fertilizable.grow(serverworld, serverworld.random, blockPos, state);
                        serverworld.spawnParticles(ParticleTypes.HAPPY_VILLAGER,
                            blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5,
                             10, 
                             0.5, 0.5, 0.5, 
                             0.0);
                        serverworld.playSound(null, blockPos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS);
                    }
                }
            }
        }
        return true;
    }
}