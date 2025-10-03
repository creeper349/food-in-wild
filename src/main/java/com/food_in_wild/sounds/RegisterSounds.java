package com.food_in_wild.sounds;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class RegisterSounds {
    public static final SoundEvent MORTAR_ADD_ITEM = registerSound("mortar_add_item");

    private static SoundEvent registerSound(String name) {
        Identifier id = Identifier.of("food-in-wild", name);
        SoundEvent sound = SoundEvent.of(id);
        Registry.register(Registries.SOUND_EVENT, id, sound);
        return sound;
    }

    public static void register() {}
}
