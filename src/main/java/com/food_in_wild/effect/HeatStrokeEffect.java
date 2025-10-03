package com.food_in_wild.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class HeatStrokeEffect extends StatusEffect {
    public HeatStrokeEffect() {
        super(StatusEffectCategory.HARMFUL, 0xDAA520);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (!entity.hasStatusEffect(StatusEffects.NAUSEA)) {
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 200, 0), entity);
        }
        if (entity.getRandom().nextInt(300) == 0) {
            entity.damage(entity.getWorld().getDamageSources().generic(), 1.0f);
        }
        return true;
    }
}
