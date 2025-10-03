package com.food_in_wild.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;

public class HealthBonusEffect extends StatusEffect{
    private static final Identifier HEALTHBONUS_ID = Identifier.of("food-in-wild:health_bonus");

    public HealthBonusEffect() {
        super(StatusEffectCategory.BENEFICIAL, 0xFFB6C1);
    }

    public static boolean ishealed = false;
    public static double delta = 0;

    @Override
    public void onApplied(AttributeContainer attributeContainer, int amplifier) {
        EntityAttributeInstance maxHealthAttr = 
            attributeContainer.getCustomInstance(EntityAttributes.GENERIC_MAX_HEALTH);

        delta = Math.pow(2.0, (double)amplifier + 2.0);
        EntityAttributeModifier modifier = new EntityAttributeModifier(
            HEALTHBONUS_ID, delta, EntityAttributeModifier.Operation.ADD_VALUE);
        maxHealthAttr.addPersistentModifier(modifier);
        ishealed = false;
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (!ishealed && delta != 0) {
            entity.setHealth((float) (entity.getHealth() + delta));
            ishealed = true;
        }
        return true;
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public void onRemoved(AttributeContainer attributeContainer) {
        EntityAttributeInstance maxHealthAttr = 
            attributeContainer.getCustomInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (maxHealthAttr != null && maxHealthAttr.getModifier(HEALTHBONUS_ID) != null) {
            maxHealthAttr.removeModifier(HEALTHBONUS_ID);
        }
    }
}