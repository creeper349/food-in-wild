package com.food_in_wild.mixin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.food_in_wild.effect.ModEffects;
import com.food_in_wild.entity.PlayerNewAttrTracker;

import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.biome.Biome;

@Mixin(PlayerEntity.class)
public class PlayerNewAttrMixin implements PlayerNewAttrTracker {

    private static final TrackedData<Float> BODY_TEMP =
        DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.FLOAT);

    private final Map<UUID, Long> mintCandyInteractionTimestamps = new HashMap<>();

    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void addBodyTempTracker(DataTracker.Builder builder, CallbackInfo ci) {
        builder.add(BODY_TEMP, 310.5f);
    }

    public float getBodyTemp() {
        return ((PlayerEntity)(Object)this).getDataTracker().get(BODY_TEMP);
    }

    public void setBodyTemp(float temp) {
        ((PlayerEntity)(Object)this).getDataTracker().set(BODY_TEMP, temp);
    }

    public void recordMintCandyInteraction(UUID villagerUuid, long currentTime) {
        mintCandyInteractionTimestamps.put(villagerUuid, currentTime);
    }

    public boolean isOnMintCandyCooldown(UUID villagerUuid, long currentTime, long cooldownTicks) {
        Long lastTime = mintCandyInteractionTimestamps.get(villagerUuid);
        return lastTime != null && currentTime - lastTime < cooldownTicks;
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void writeTemp(NbtCompound nbt, CallbackInfo ci) {
        nbt.putFloat("BodyTemp", getBodyTemp());
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void readTemp(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("BodyTemp")) {
            setBodyTemp(nbt.getFloat("BodyTemp"));
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void tick(CallbackInfo ci) {
        PlayerEntity player = (PlayerEntity)(Object)this;
        boolean isRain = player.getWorld().isRaining();
        boolean isInWater = player.isTouchingWater();
        BlockPos pos = player.getBlockPos();
        Biome biome = player.getWorld().getBiome(pos).value();
        float biomeTemp = biome.getTemperature();
        if (player.getRandom().nextInt(600) == 0) {
            float tempModifier = -0.00125f * (float)Math.max(pos.getY(), 0);
            float realTemp = biomeTemp - tempModifier;
            boolean isDay = player.getWorld().isDay();
            boolean skyVisible = player.getWorld().isSkyVisible(pos.up());
            int armorPieces = 0;
            for (ItemStack stack : player.getArmorItems()) {
                if (!stack.isEmpty()) {
                    armorPieces++;
                }
            }
            float bodytemp = getBodyTemp();
            if (realTemp > 0.9f) {
                if (!isRain && !isInWater) {
                    if (!player.hasStatusEffect(ModEffects.COOL)) {
                        bodytemp += 0.05f * (realTemp - 0.9f) * (isDay ? 1.0f : 0.0f) * (skyVisible ? 1.0f : 0.0f) 
                            + 0.01f * realTemp * (float)armorPieces;
                        setBodyTemp(bodytemp);
                    }
                }
            } else if (realTemp < 0.1f) {
                if (!player.hasStatusEffect(ModEffects.WARMTH)) {
                    bodytemp += 0.05f * (realTemp - 0.1f) + 0.05f * (realTemp - 0.1f) * (isDay ? 0.0f : 1.0f) + 
                        (float)player.getWorld().getLightLevel(pos) * 0.01f + (float)armorPieces * 0.05f;
                    setBodyTemp(bodytemp);
                }
            }
        }
        if (isRain || isInWater) {
            float bodytemp = getBodyTemp();
            if (biomeTemp < 0.2f) {
                bodytemp += 0.1f * (biomeTemp - 0.2f);
                setBodyTemp(bodytemp);
            } else {
                bodytemp -= (bodytemp - 310.5f) * 0.5f;
                setBodyTemp(bodytemp);
            }
        }
        if (getBodyTemp() > 311.5f) {
            if (!player.hasStatusEffect(ModEffects.COOL)) {
                if (!player.hasStatusEffect(ModEffects.HEATSTROKE)) {
                    player.setStatusEffect(new StatusEffectInstance(ModEffects.HEATSTROKE, 300, 0), player);
                }
            }
        }
        if (getBodyTemp() < 309.5f) {
            if (!player.hasStatusEffect(ModEffects.WARMTH)) {
                if (!player.hasStatusEffect(ModEffects.CHILL)) {
                    player.setStatusEffect(new StatusEffectInstance(ModEffects.CHILL, 300, 0), player);
                }
            }
        }
    }
}