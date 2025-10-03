package com.food_in_wild.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

public class SpicyEffect extends StatusEffect {
    public SpicyEffect() {
        super(StatusEffectCategory.NEUTRAL, 0xB22222);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return (duration % 20 == 0);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        World world = entity.getWorld();
        if (world instanceof ServerWorld serverworld) {
            entity.damage(entity.getWorld().getDamageSources().onFire(), 0.001f);
            serverworld.spawnParticles(ParticleTypes.SPLASH, 
                entity.getX(), entity.getRandomBodyY(), entity.getZ(), 
                3, 0.3, 0.3, 0.3, 0.0);
        }
        return true;
    }
}