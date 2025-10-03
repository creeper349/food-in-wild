package com.food_in_wild.entity;

import java.util.UUID;

public interface PlayerNewAttrTracker {
    boolean isOnMintCandyCooldown(UUID id, long time, long cooldown);
    void recordMintCandyInteraction(UUID id, long time);
    float getBodyTemp();
    void setBodyTemp(float temp);
}
