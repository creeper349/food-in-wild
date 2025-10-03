package com.food_in_wild.block.template;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.item.Item;

public class ClusterLikeBlockItems {
    private static final Map<Item, ClusterLikeBlock> clusterBlockItems = new HashMap<>();

    public static void register(Item item, ClusterLikeBlock block) {
        clusterBlockItems.put(item, block);
    }

    public static ClusterLikeBlock getblock(Item item) {
        return clusterBlockItems.get(item);
    }

    public static void clear() {
        clusterBlockItems.clear();
    }
}
