package com.food_in_wild.entity;

import java.util.function.Predicate;

import net.minecraft.entity.ai.goal.TemptGoal;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;

public class VillagerBabyTemptGoal extends TemptGoal {

    public VillagerBabyTemptGoal(PathAwareEntity entity, double speed, Predicate<ItemStack> foodPredicate, boolean canBeScared) {
        super(entity, speed, foodPredicate, canBeScared);
    }

    @Override
    public boolean canStart() {
        VillagerEntity villager = (VillagerEntity)this.mob;
        if (!villager.isBaby()) {
            return false;
        }
        return super.canStart();
    }
}
