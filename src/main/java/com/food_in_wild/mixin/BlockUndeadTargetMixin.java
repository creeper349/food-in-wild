package com.food_in_wild.mixin;

import com.food_in_wild.effect.ModEffects;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.registry.tag.EntityTypeTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(LivingEntity.class)
public class BlockUndeadTargetMixin {

    @ModifyVariable(method = "damage", at = @At("HEAD"), argsOnly = true)
    private float reduceUndeadDamage(float amount, DamageSource source) {
        LivingEntity target = (LivingEntity)(Object)this;

        StatusEffectInstance instance = target.getStatusEffect(ModEffects.MASTER_OF_UNDEAD);
        if (instance != null) {
            int amplifier = instance.getAmplifier();
            if (source.getAttacker() instanceof MobEntity attacker && attacker.getType().isIn(EntityTypeTags.UNDEAD)) {
                float factor = (float)Math.pow(2.0, amplifier);
                return amount / factor;
            }
        }
        return amount;
    }
}