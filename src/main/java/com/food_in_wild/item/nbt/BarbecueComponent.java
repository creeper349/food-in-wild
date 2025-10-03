package com.food_in_wild.item.nbt;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record BarbecueComponent(
    int cookStage, // cookStage can be 0, 1, 2, 3
    boolean salted,
    boolean chili,
    boolean oiled
    ) {
    public static final BarbecueComponent DEFAULT =
        new BarbecueComponent(0, false, false, false);

    public static final Codec<BarbecueComponent> CODEC = 
         RecordCodecBuilder.create(inst -> inst.group(
            Codec.INT.optionalFieldOf("cookStage", 0).forGetter(BarbecueComponent::cookStage),
            Codec.BOOL.optionalFieldOf("salted", false).forGetter(BarbecueComponent::salted),
            Codec.BOOL.optionalFieldOf("chili", false).forGetter(BarbecueComponent::chili),
            Codec.BOOL.optionalFieldOf("oiled", false).forGetter(BarbecueComponent::oiled)
        ).apply(inst, BarbecueComponent::new));

    public static final PacketCodec<RegistryByteBuf, BarbecueComponent> PACKET_CODEC = PacketCodec.tuple(
        PacketCodecs.VAR_INT, BarbecueComponent::cookStage, 
        PacketCodecs.BOOL, BarbecueComponent::salted,
        PacketCodecs.BOOL, BarbecueComponent::chili,
        PacketCodecs.BOOL, BarbecueComponent::oiled,
        BarbecueComponent::new);
}