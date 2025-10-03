package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.food_in_wild.entity.VillagerBabyTemptGoal;
import com.food_in_wild.item.ModItems;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.goal.GoalSelector;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.recipe.Ingredient;
import net.minecraft.world.World;

@Mixin(VillagerEntity.class)
public class VillagerMintCandyMixin {
    
    @Inject(method = "<init>", at = @At("TAIL"))
    public void onConstructed(EntityType<? extends VillagerEntity> entityType, World world, CallbackInfo ci) {
        Ingredient mintCandy = Ingredient.ofItems(ModItems.MINT_CANDY);
        VillagerEntity villager = (VillagerEntity)(Object)this;
        GoalSelector goalSelector = ((GoalAccessor) villager).getGoalSelector();
        goalSelector.add(10, new VillagerBabyTemptGoal((PathAwareEntity)(Object)this, 0.6, mintCandy, false));
    }
}