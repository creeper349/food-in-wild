package com.food_in_wild.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

public class Stews {

    public static final Item CACTUS_STEW = new EdibleItemWithContainer(Items.BOWL,
        new Item.Settings()
            .food(new FoodComponent.Builder()
                    .nutrition(6)
                    .saturationModifier(6.0f)
                    .build())
            .maxCount(16)
    );

    public static final Item DANDELION_CACTUS_STEW = new EdibleItemWithContainer(Items.BOWL,
        new Item.Settings()
            .food(new FoodComponent.Builder()
                .nutrition(6)
                .saturationModifier(6.0f)
                .statusEffect(new StatusEffectInstance(StatusEffects.SATURATION, 7, 0), 1.0f)
                .build())
            .maxCount(16)
    );

    public static void registerStews() {
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:cactus_stew"), CACTUS_STEW);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CACTUS_STEW);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:dandelion_cactus_stew"), DANDELION_CACTUS_STEW);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(DANDELION_CACTUS_STEW);});
    };
}