package com.food_in_wild.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EdibleItemWithContainer extends Item {

    private final Item container;

    public EdibleItemWithContainer(Item container, Settings settings) {
        super(settings.recipeRemainder(container));
        this.container = container;
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        super.finishUsing(stack, world, user);

        if (user instanceof PlayerEntity player) {
            if (!player.getAbilities().creativeMode) {
                player.getInventory().insertStack(new ItemStack(this.container));
            }
        }
        return stack;
    }
}