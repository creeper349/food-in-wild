package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.food_in_wild.entity.EatBlueberryGoal;

import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.entity.passive.FoxEntity;

@Mixin(FoxEntity.class)
public class FoxEatGoalMixin {
    @Inject(method = "initGoals", at = @At("TAIL"))
    private void addGoals(CallbackInfo ci) {
        FoxEntity fox = (FoxEntity)(Object)this;
        GoalSelector goalSelector = ((GoalAccessor) fox).getGoalSelector();
        goalSelector.add(10, new EatBlueberryGoal(fox, 1.0D, 16, 4));
    }
}