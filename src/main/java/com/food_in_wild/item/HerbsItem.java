package com.food_in_wild.item;

import com.food_in_wild.effect.ModEffects;

import java.util.List;

import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.World;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

public class HerbsItem extends EdibleItemWithContainer{

    private final HerbsEffectModifier effectmodifier;
    private final int nutrition;
    private final float saturation;
    private final int maxcount;
    private final String tooltipkey;

    public static enum EffectModifier {
        ADD,
        REMOVE,
        RESISTANT
    }

    public static class HerbsEffectModifier {

        private final RegistryEntry<StatusEffect> effect;
        private final EffectModifier modifier;
        private final int duration;
        private final int amplifier;
        private final float chance;

        public HerbsEffectModifier(RegistryEntry<StatusEffect> effect, EffectModifier modifier,
            int duration, int amplifier, float chance) {
                this.effect = effect;
                this.modifier = modifier;
                this.duration = duration;
                this.amplifier = amplifier;
                this.chance = chance;
            }

        public HerbsEffectModifier(RegistryEntry<StatusEffect> effect, EffectModifier modifier) {
            this(effect, modifier, 600, 0, 1.0f);
        }
    }

    public HerbsItem(Settings settings, HerbsEffectModifier effectmodifier, int nutrition,
        float saturation, int maxcount, String tooltipkey) {
        super(Items.BOWL, settings.food(createFoodComponent(effectmodifier, nutrition, saturation))
            .maxCount(maxcount));
        this.effectmodifier = effectmodifier;
        this.nutrition = nutrition;
        this.saturation = saturation;
        this.maxcount = maxcount;
        this.tooltipkey = tooltipkey;
    }

    public HerbsItem(HerbsEffectModifier effectModifier, String tooltipkey) {
        this(new Item.Settings(), effectModifier, 4, 0.6f, 16, tooltipkey);
    }

    private static FoodComponent createFoodComponent(HerbsEffectModifier effectmodifier,
        int nutrition, float saturation) {
        FoodComponent.Builder _builder = new FoodComponent.Builder()
            .nutrition(nutrition)
            .saturationModifier(saturation)
            .snack()
            .alwaysEdible();
        if (effectmodifier.modifier == EffectModifier.ADD) {
            _builder.statusEffect(new StatusEffectInstance(effectmodifier.effect, 
                effectmodifier.duration, effectmodifier.amplifier), effectmodifier.chance);
        }

        return _builder.build();
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable(this.tooltipkey).setStyle(Style.EMPTY.withColor(0x2E8B57)));
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        super.finishUsing(stack, world, user);

        if (world instanceof ServerWorld) {
            if (this.effectmodifier.modifier == EffectModifier.REMOVE) {
                if (user.hasStatusEffect(this.effectmodifier.effect)) {
                    user.removeStatusEffect(this.effectmodifier.effect);
                }
            }
        }
        return stack;
    }

    public static final Item ROSE_HERB = new HerbsItem(new HerbsEffectModifier(StatusEffects.WITHER, EffectModifier.REMOVE), "tooltip.food-in-wild.rose_herb");
    public static final Item PITCHER_HERB = new HerbsItem(new HerbsEffectModifier(StatusEffects.MINING_FATIGUE, EffectModifier.REMOVE),"tooltip.food-in-wild.pitcher_herb");
    public static final Item DANDELION_HERB = new HerbsItem(new HerbsEffectModifier(StatusEffects.POISON, EffectModifier.REMOVE),"tooltip.food-in-wild.dandelion_herb");
    public static final Item TORCHFLOWER_HERB = new HerbsItem(new HerbsEffectModifier(ModEffects.AMBASSADOR_OF_NATURE, EffectModifier.ADD),"tooltip.food-in-wild.torchflower_herb");
    public static final Item CHERRY_HERB = new HerbsItem(new HerbsEffectModifier(ModEffects.FRIEND_OF_ANIMALS, EffectModifier.ADD),"tooltip.food-in-wild.cherry_herb");
    public static final Item BRIGHT_HERB = new HerbsItem(new HerbsEffectModifier(StatusEffects.DARKNESS, EffectModifier.REMOVE),"tooltip.food-in-wild.bright_herb");
    public static final Item MULTIFLOWER_SOUP = new HerbsItem(new HerbsEffectModifier(ModEffects.CORRUPTION, EffectModifier.REMOVE),"tooltip.food-in-wild.multiflower_herb");
    public static final Item LILY_FLOWER_TEA = new HerbsItem(new HerbsEffectModifier(StatusEffects.FIRE_RESISTANCE, EffectModifier.ADD),"tooltip.food-in-wild.lily_flower_tea");
    
    public static void RegisterHerbs() {
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:rose_herb"), ROSE_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(ROSE_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:pitcher_herb"), PITCHER_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(PITCHER_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:dandelion_herb"), DANDELION_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(DANDELION_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:torchflower_herb"), TORCHFLOWER_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(TORCHFLOWER_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:cherry_herb"), CHERRY_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(CHERRY_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:bright_herb"), BRIGHT_HERB);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(BRIGHT_HERB);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:multiflower_soup"), MULTIFLOWER_SOUP);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(MULTIFLOWER_SOUP);});
        Registry.register(Registries.ITEM, Identifier.of("food-in-wild:lily_flower_tea"), LILY_FLOWER_TEA);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {entries.add(LILY_FLOWER_TEA);});
    }
}