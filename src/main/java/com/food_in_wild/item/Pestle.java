package com.food_in_wild.item;

import net.minecraft.block.Block;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ToolItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class Pestle extends ToolItem {
    public static final TagKey<Block> MINEABLE_PESTLE = TagKey.of(RegistryKeys.BLOCK, Identifier.of("food-in-wild:mineable/pestle"));
    public Pestle(Settings settings) {
        super(ToolMaterials.STONE, 
            settings.attributeModifiers(createAttributeModifiers(ToolMaterials.STONE, 4, -2.8f))
                .component(DataComponentTypes.TOOL, ToolMaterials.STONE.createComponent(MINEABLE_PESTLE)));
    }

    public static AttributeModifiersComponent createAttributeModifiers(ToolMaterial material, int baseAttackDamage, float attackSpeed) {
        return AttributeModifiersComponent.builder()
            .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 
                new EntityAttributeModifier(BASE_ATTACK_DAMAGE_MODIFIER_ID, 
                    (double)((float)baseAttackDamage + material.getAttackDamage()), Operation.ADD_VALUE), 
                    AttributeModifierSlot.MAINHAND)
            .add(EntityAttributes.GENERIC_ATTACK_SPEED, 
                new EntityAttributeModifier(BASE_ATTACK_SPEED_MODIFIER_ID, 
                    (double)attackSpeed, Operation.ADD_VALUE), 
                    AttributeModifierSlot.MAINHAND)
            .build();
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        return true;
    }
}
