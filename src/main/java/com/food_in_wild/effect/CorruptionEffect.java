package com.food_in_wild.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.util.Identifier;

public class CorruptionEffect extends StatusEffect{
    private static final Identifier CORRUPTION_ID = Identifier.of("food-in-wild:corruption");
    public CorruptionEffect() {
        super(StatusEffectCategory.HARMFUL, 0x556B2F);
    }

    @Override
    public boolean applyUpdateEffect(LivingEntity entity, int amplifier) {
        var maxHealthAttr = entity.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
        if (maxHealthAttr == null) return false;

        double base = maxHealthAttr.getBaseValue();
        double target = Math.max(4.0, base / (2.0 + amplifier));
        double delta = target - base;

        if (maxHealthAttr.getModifier(CORRUPTION_ID) != null) {
            maxHealthAttr.removeModifier(CORRUPTION_ID);
        }

        EntityAttributeModifier modifier = new EntityAttributeModifier(
            CORRUPTION_ID, delta, EntityAttributeModifier.Operation.ADD_VALUE);
        maxHealthAttr.addPersistentModifier(modifier);
        
        if (entity.getHealth() > target) {
            entity.setHealth((float)target);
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
        if (maxHealthAttr != null && maxHealthAttr.getModifier(CORRUPTION_ID) != null) {
            maxHealthAttr.removeModifier(CORRUPTION_ID);
        }
    }
}
