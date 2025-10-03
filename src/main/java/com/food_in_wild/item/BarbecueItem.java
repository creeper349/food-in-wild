package com.food_in_wild.item;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.food_in_wild.item.nbt.BarbecueComponent;
import com.food_in_wild.item.nbt.ModDataComponents;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.world.World;

public class BarbecueItem extends Item {

    public static final String NBT_COOK_TIME = "cookTime";
    public static final String NBT_SALTED = "salted";
    public static final String NBT_CHILI = "chili";
    public static final String NBT_OILED = "oiled";

    protected final int maxCookTime;
    protected final Map<StatusEffectInstance, Float> effects;
    protected final int baseNutrition;
    protected final float baseSaturation;
    protected final boolean hasGlint;
    protected final int cookingNutritionModifier;
    protected final float saltSaturationModifier;
    protected final float oilSaturationModifier;
    protected final float chiliSaturationModifier;

    public BarbecueItem(Settings settings, int maxCookTime, Map<StatusEffectInstance, Float> effects,
        int baseNutrition, float baseSaturation, boolean hasGlint,
        int cookingNutritionModifier, float saltSaturationModifier, float oilSaturationModifier, float chiliSaturationModifier) {
        super(settings.maxCount(64));
        this.maxCookTime = maxCookTime;
        this.effects = effects;
        this.baseNutrition = baseNutrition;
        this.baseSaturation = baseSaturation;
        this.hasGlint = hasGlint;
        this.cookingNutritionModifier = cookingNutritionModifier;
        this.saltSaturationModifier = saltSaturationModifier;
        this.oilSaturationModifier = oilSaturationModifier;
        this.chiliSaturationModifier = chiliSaturationModifier;
    }

    public static BarbecueComponent getComponent(ItemStack stack) {
        return stack.get(ModDataComponents.BARBECUE) != null
                ? stack.get(ModDataComponents.BARBECUE)
                : BarbecueComponent.DEFAULT;
    }

    public static void setComponent(ItemStack stack, BarbecueComponent component) {
        stack.set(ModDataComponents.BARBECUE, component);
    }

    private int getCurrentNutrition(int cookStage) {
        return this.baseNutrition + this.cookingNutritionModifier * cookStage;
    }

    private float getCurrentSaturation(boolean salted, boolean chili, boolean oiled) {
        return this.baseSaturation + (salted ? 0.0f : saltSaturationModifier) + 
            (chili ? 0.0f : chiliSaturationModifier) + (oiled ? 0.0f : oilSaturationModifier);
    }
    
    @Override
    public boolean hasGlint(ItemStack stack) {
        return this.hasGlint;
    }

    private FoodComponent getFoodComponent(ItemStack stack) {
        BarbecueComponent itemComponent = getComponent(stack);
        int nutrition = getCurrentNutrition(itemComponent.cookStage());
        float saturation = getCurrentSaturation(itemComponent.salted(), itemComponent.chili(), itemComponent.oiled());

        return new FoodComponent.Builder()
            .nutrition(nutrition)
            .saturationModifier(saturation)
            .build();
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.EAT;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        FoodComponent foodComponent = getFoodComponent(itemStack);
        if (foodComponent != null) {
            if (user.canConsume(foodComponent.canAlwaysEat())) {
                user.setCurrentHand(hand);
                return TypedActionResult.consume(itemStack);
            } else {
                return TypedActionResult.fail(itemStack);
            }
        } else {
            return TypedActionResult.pass(user.getStackInHand(hand));
        }
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        BarbecueComponent itemComponent = getComponent(stack);
        FoodComponent food = getFoodComponent(stack);
        user.eatFood(world, stack, food);

        if (!world.isClient && itemComponent.cookStage() == 3) {
            for (Map.Entry<StatusEffectInstance, Float> entry : effects.entrySet()) {
                StatusEffectInstance effect = entry.getKey();
                float probability = entry.getValue();
                if (world.getRandom().nextFloat() < probability) {
                    user.addStatusEffect(new StatusEffectInstance(effect));
                }
            }
        }
        if (user instanceof PlayerEntity player) {
            if (!player.getAbilities().creativeMode) {
                player.getInventory().insertStack(new ItemStack(Items.STICK));
            }
        }
        return stack;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        BarbecueComponent itemComponent = getComponent(stack);
        tooltip.add(Text.translatable("tooltip.food-in-wild.barbecue_cookstage", itemComponent.cookStage()).formatted(Formatting.GRAY));
        if (itemComponent.chili()) {tooltip.add(Text.translatable("tooltip.food-in-wild.barbecue_chili").formatted(Formatting.GRAY));}
        if (itemComponent.salted()) {tooltip.add(Text.translatable("tooltip.food-in-wild.barbecue_salted").formatted(Formatting.GRAY));}
        if (itemComponent.oiled()) {tooltip.add(Text.translatable("tooltip.food-in-wild.barbecue_oiled").formatted(Formatting.GRAY));}
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        FoodComponent foodComponent = getFoodComponent(stack);
        return foodComponent.getEatTicks();
    }

    public int getMaxCookTime() {
        return this.maxCookTime;
    }

    public int getBaseNutrition() {
        return this.baseNutrition;
    }

    public float getBaseSaturation() {
        return this.baseSaturation;
    }

    public static class Builder {
        private int maxCookTime = 400;
        private Map<StatusEffectInstance, Float> effectsMap = new HashMap<>();
        private int baseNutrition = 8;
        private float baseSaturation = 8.0f;
        private int cookingNutritionModifier = 1;
        private float saltSaturationModifier = 0.5f;
        private float chiliSaturationModifier = 0.5f;
        private float oilSaturationModifier = 4.0f;
        private boolean hasGlint = false;

        public Builder() {
        }
        
        public Builder maxCookTime(int maxCookTime) {
            this.maxCookTime = maxCookTime;
            return this;
        }

        public Builder baseNutriton(int baseNutrition) {
            this.baseNutrition = baseNutrition;
            return this;
        }

        public Builder baseSaturation(float baseSaturation) {
            this.baseSaturation = baseSaturation;
            return this;
        }

        public Builder cookingNutritionModifier(int cookingNutritionModifier) {
            this.cookingNutritionModifier = cookingNutritionModifier;
            return this;
        }

        public Builder saltSaturationModifier(float saltSaturationModifier) {
            this.saltSaturationModifier = saltSaturationModifier;
            return this;
        }

        public Builder chiliSaturationModifier(float chiliSaturationModifier) {
            this.chiliSaturationModifier = chiliSaturationModifier;
            return this;
        }

        public Builder oilSaturationModifier(float oilSaturationModifier) {
            this.oilSaturationModifier = oilSaturationModifier;
            return this;
        }

        public Builder hasGlint() {
            this.hasGlint = true;
            return this;
        }

        public Builder StatusEffect(StatusEffectInstance effect, float probability) {
            this.effectsMap.put(effect, probability);
            return this;
        }

        public BarbecueItem build() {
            return new BarbecueItem(new Item.Settings(), this.maxCookTime, this.effectsMap, this.baseNutrition, this.baseSaturation, 
                this.hasGlint, this.cookingNutritionModifier, this.saltSaturationModifier, this.oilSaturationModifier, this.chiliSaturationModifier);
        }
    }
}