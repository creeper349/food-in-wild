package com.food_in_wild.item;

import java.util.UUID;

import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.entity.PlayerNewAttrTracker;

import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Vec3d;

public class MintCandy extends Item {
    public MintCandy(Item.Settings settings) {
        super(settings.food(new FoodComponent.Builder()
            .nutrition(1)
            .saturationModifier(0.2f)
            .alwaysEdible()
            .snack()
            .statusEffect(new StatusEffectInstance(ModEffects.COOL, 3600, 0), 1.0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 200, 0), 1.0f)
            .build()
        ));
    }

    static {

        UseEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (player.getStackInHand(hand).isOf(ModItems.MINT_CANDY)) {
                if (entity instanceof VillagerEntity villager) {
                    if (villager.isBaby()) {
                        UUID villagerID = villager.getUuid();
                        long currentTime = world.getTime();
                        if (player instanceof PlayerNewAttrTracker tracker) {
                            if (!tracker.isOnMintCandyCooldown(villagerID, currentTime, 24000)) {
                                if (villager.getWorld() instanceof ServerWorld serverWorld) {
                                    Vec3d pos = villager.getPos();
                                    serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, pos.x, pos.y, pos.z, 5, 0.3, 0.5, 0.3, 0.0);
                                }
                                villager.getWorld().playSound(villager, villager.getBlockPos(), SoundEvents.ENTITY_VILLAGER_CELEBRATE, SoundCategory.NEUTRAL, 1.0f, villager.getSoundPitch());
                                if (!player.isCreative()) {
                                    player.getStackInHand(hand).decrement(1);
                                }
                                villager.dropItem(Items.POPPY);
                                tracker.recordMintCandyInteraction(villagerID, currentTime);
                                return ActionResult.SUCCESS;
                            }
                        }
                    }
                }
            }
            return ActionResult.PASS;
        });
    }
}
