package com.food_in_wild.block.blockentity;

import java.util.ArrayList;
import java.util.List;

import com.food_in_wild.FoodInWild;
import com.food_in_wild.item.BottledItem;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;

public class PseudoFluidType {
    protected static final List<PseudoFluidType> fluidTypes = new ArrayList<>();
    public PseudoFluidType(Identifier id, Item item) {
        this.id = id;
        this.item = item;
    }

    public final Identifier id;
    public final Item item;

    public Identifier getTextureID() {
        return Identifier.of(FoodInWild.MOD_ID, "textures/block/" + id.getPath() + ".png");
    }

    public Item getItem() {
        return item;
    }

    public static PseudoFluidType getFromItem(Item item) {
        for (PseudoFluidType type : fluidTypes) {
            if (type.getItem() == item) {
                return type;
            }
        }
        return null;
    }

    public static PseudoFluidType getFromID(String id) {
        for (PseudoFluidType type : fluidTypes) {
            if (type.id.toString().equals(id)) {
                return type;
            }
        }
        return null;
    }

    public static void register() {
        fluidTypes.add(new PseudoFluidType(Identifier.of("food-in-wild:oil"), BottledItem.OIL_BOTTLE));
        fluidTypes.add(new PseudoFluidType(Identifier.of("food-in-wild:honey"), Items.HONEY_BOTTLE));
        fluidTypes.add(new PseudoFluidType(Identifier.of("food-in-wild:vinegar"), BottledItem.VINEGAR_BOTTLE));
        fluidTypes.add(new PseudoFluidType(Identifier.of("food-in-wild:purified_water"), BottledItem.PURIFIED_WATER_BOTTLE));
    }
}