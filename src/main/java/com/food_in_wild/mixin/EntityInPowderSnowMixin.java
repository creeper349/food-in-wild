package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.food_in_wild.effect.ModEffects;

import net.minecraft.entity.LivingEntity;

@Mixin(LivingEntity.class)
public class EntityInPowderSnowMixin {
    @Inject(method = "canFreeze", at = @At("HEAD"), cancellable = true)
    private void canBeDamagedByPowderSnow(CallbackInfoReturnable<Boolean> cir) {
        if (((LivingEntity)(Object)this).hasStatusEffect(ModEffects.WARMTH)) {
            cir.setReturnValue(false);
        }
    }
}