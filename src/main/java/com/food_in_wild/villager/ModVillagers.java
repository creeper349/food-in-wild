package com.food_in_wild.villager;

import com.food_in_wild.block.ModBlocks;
import com.google.common.collect.ImmutableSet;
import com.food_in_wild.item.HerbsItem;

import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradedItem;
import net.minecraft.village.VillagerProfession;
import net.minecraft.world.poi.PointOfInterestType;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.fabricmc.fabric.mixin.content.registry.GiveGiftsToHeroTaskAccessor;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.object.builder.v1.world.poi.PointOfInterestHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

public class ModVillagers {
    public static final PointOfInterestType HERBAL_TANK_POI = PointOfInterestHelper.register(
        Identifier.of("food-in-wild:herbal_tank_poi"),
        1, 1, 
        ModBlocks.HERBAL_TANK.getStateManager().getStates());

    public static final RegistryKey<PointOfInterestType> HERBAL_TANK_POI_KEY = 
        RegistryKey.of(RegistryKeys.POINT_OF_INTEREST_TYPE, Identifier.of("food-in-wild:herbal_tank_poi"));

    public static final VillagerProfession HERBALIST = Registry.register(
            Registries.VILLAGER_PROFESSION,
            Identifier.of("food-in-wild:herbalist"),
            new VillagerProfession(
                "herbalist", 
                registryEntry -> registryEntry.matchesKey(HERBAL_TANK_POI_KEY),
                registryEntry -> registryEntry.matchesKey(HERBAL_TANK_POI_KEY),
                ImmutableSet.of(), ImmutableSet.of(), 
                SoundEvents.ITEM_BOTTLE_FILL
            )
        );

    public static void registerPOIs() {
        
    }

    public static void registerTrades() {

        GiveGiftsToHeroTaskAccessor.fabric_getGifts().put(HERBALIST,
            RegistryKey.of(RegistryKeys.LOOT_TABLE, 
                Identifier.of("food-in-wild:gameplay/hero_of_the_village/herbalist_gift")));

        TradeOfferHelper.registerVillagerOffers(HERBALIST, 1, factories -> {
            factories.add((entity, random) -> new TradeOffer(new TradedItem(Items.BOWL, 24), 
                new ItemStack(Items.EMERALD, 1), 16, 2, 0.03f));
            factories.add((entity, random) -> {
                int roll = random.nextInt(2);
                if (roll == 0) {
                    return new TradeOffer(new TradedItem(Items.EMERALD, 1), 
                        new ItemStack(HerbsItem.DANDELION_HERB, 1), 16, 2, 0.03f);
                } else {
                    return new TradeOffer(new TradedItem(Items.ROSE_BUSH, 9), 
                        new ItemStack(Items.EMERALD, 1), 12, 4, 0.03f);
                }
           });
        });

        TradeOfferHelper.registerVillagerOffers(HERBALIST, 2, factories -> {
            factories.add((entity, random) -> new TradeOffer(new TradedItem(Items.POPPY, 14), 
                new ItemStack(Items.EMERALD, 1), 16, 4, 0.03f));
            factories.add((entity, random) -> {
                int roll = random.nextInt(2);
                if (roll == 0) {
                    return new TradeOffer(new TradedItem(Items.EMERALD, 1), 
                        new ItemStack(HerbsItem.ROSE_HERB, 1), 12, 4, 0.03f);
                } else {
                    return new TradeOffer(new TradedItem(Items.EMERALD, 1), 
                        new ItemStack(HerbsItem.CHERRY_HERB, 1), 12, 4, 0.03f);
                }
           });
        });

        TradeOfferHelper.registerVillagerOffers(HERBALIST, 3, factories -> {
            factories.add((entity, random) -> new TradeOffer(new TradedItem(Items.EMERALD, 2), 
                new ItemStack(HerbsItem.PITCHER_HERB, 1), 8, 6, 0.03f));
            factories.add((entity, random) -> {
                int roll = random.nextInt(2);
                if (roll == 0) {
                    return new TradeOffer(new TradedItem(Items.PITCHER_PLANT, 4), 
                        new ItemStack(Items.EMERALD, 1), 16, 6, 0.03f);
                } else {
                    return new TradeOffer(new TradedItem(Items.EMERALD, 1), 
                        new ItemStack(HerbsItem.BRIGHT_HERB, 1), 12, 6, 0.03f);
                }
           });
        });
    }
}