package com.food_in_wild.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.HungerManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.LivingEntity;

public class AppetiteBoostEffect extends StatusEffect {
    public AppetiteBoostEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xFFE4C4);
    }
    
    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        int interval = 20 / (Math.min(2, amplifier) + 1);
        return (duration % interval == 0);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity instanceof PlayerEntity player) {
            HungerManager hm = player.getHungerManager();
            if (hm.getFoodLevel() > 6 && player.getHealth() <= player.getMaxHealth() - 1.0) {
                player.heal(1.0f);
                hm.addExhaustion(6.0f);
            }
            return true;
        }
        return false;
    }
}