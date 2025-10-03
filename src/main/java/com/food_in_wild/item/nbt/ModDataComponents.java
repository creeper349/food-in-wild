package com.food_in_wild.item.nbt;

import net.minecraft.component.ComponentType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModDataComponents {
    public static final ComponentType<BarbecueComponent> BARBECUE = Registry.register(
            Registries.DATA_COMPONENT_TYPE,
            Identifier.of("food-in-wild:barbecue"),
            ComponentType.<BarbecueComponent>builder()
                    .codec(BarbecueComponent.CODEC)
                    .packetCodec(BarbecueComponent.PACKET_CODEC)
                    .build()
    );

    public static void register() {
        
    }
}
