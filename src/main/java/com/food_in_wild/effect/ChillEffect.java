package com.food_in_wild.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;

public class ChillEffect extends StatusEffect{
    public ChillEffect() {
        super(StatusEffectCategory.HARMFUL, 0xB0E0E6);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        StatusEffectInstance instance = entity.getStatusEffect(ModEffects.CHILL);
        if (instance != null) {
            int duration = instance.getDuration();
            if (duration > 1) {
                entity.setInPowderSnow(true);
            } else {
                entity.setInPowderSnow(false);
            }
            return true;
        }
        return false;
    }
}