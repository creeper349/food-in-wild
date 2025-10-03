package com.food_in_wild.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.particle.ParticleTypes;

import java.util.List;

public class FriendOfAnimalsEffect extends StatusEffect {
    public FriendOfAnimalsEffect() {
        super(StatusEffectCategory.NEUTRAL, 0xFF0000);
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

        if (world instanceof ServerWorld serverworld) {
            List<AnimalEntity> animals = serverworld.getEntitiesByClass(
                AnimalEntity.class,
                entity.getBoundingBox().expand(24.0),
                animal -> animal.isAlive() && animal != entity
            );

            if (animals == null) {
                return true;
            }
            AnimalEntity closestanimal = null;
            double closestdistance = Double.POSITIVE_INFINITY;
            for (AnimalEntity animalEntity : animals) {
                double distance = animalEntity.squaredDistanceTo(blockPos.getX(), blockPos.getY(), blockPos.getZ());
                if (distance < closestdistance) {
                    closestanimal = animalEntity;
                    closestdistance = distance;
                }
            
            closestanimal.addStatusEffect(
                new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0));
            serverworld.spawnParticles(ParticleTypes.HEART,
                closestanimal.getPos().x + 0.5, closestanimal.getPos().y + 1.0, closestanimal.getPos().z + 0.5,
                5,
                0.5, 0.5, 0.5,
                0.0);
            }
            
        }
        return true;
    }
}