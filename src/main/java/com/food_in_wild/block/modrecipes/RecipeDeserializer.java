package com.food_in_wild.block.modrecipes;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.resource.Resource;
import net.minecraft.resource.ResourceManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.Identifier;

public class RecipeDeserializer {
    public static FermenterRecipe readFermenterRecipe(JsonObject json) {
        JsonArray ingredientsJson = json.getAsJsonArray("ingredients");
        List<Ingredient> ingredients = new ArrayList<>();
        for (JsonElement element : ingredientsJson) {
            ingredients.add(ingredientFromJson((JsonObject)element));
        }
        JsonObject resultJson = json.getAsJsonObject("result");
        Item resultItem = Registries.ITEM.get(Identifier.of(resultJson.get("item").getAsString()));
        int count = resultJson.has("count") ? resultJson.get("count").getAsInt() : 1;
        ItemStack output = new ItemStack(resultItem, count);
        JsonObject remainderJson = json.getAsJsonObject("remainder");
        ItemStack remainder = ItemStack.EMPTY;
        if (remainderJson != null) {
            Item remainderItem = Registries.ITEM.get(Identifier.of(remainderJson.get("item").getAsString()));
            int remaindercount = remainderJson.has("count") ? remainderJson.get("count").getAsInt() : 1;
            remainder = new ItemStack(remainderItem, remaindercount);
        }
        int fermentTime = json.get("time").getAsInt();
        float experience = json.get("experience").getAsFloat();
        return new FermenterRecipe(ingredients, output, remainder, fermentTime, experience);
    }

    public static MortarRecipe readMortarRecipe(JsonObject json) {
        Ingredient ingredients = ingredientFromJson(json.getAsJsonObject("ingredient"));
        JsonObject resultJson = json.getAsJsonObject("result");
        Item resultItem = Registries.ITEM.get(Identifier.of(resultJson.get("item").getAsString()));
        int count = resultJson.has("count") ? resultJson.get("count").getAsInt() : 1;
        ItemStack output = new ItemStack(resultItem, count);
        return new MortarRecipe(ingredients, output);
    }

    public static PotCookingRecipe readPotCookingRecipe(JsonObject json) {
        JsonArray ingredientsJson = json.getAsJsonArray("ingredients");
        List<Ingredient> ingredients = new ArrayList<>();
        for (JsonElement element : ingredientsJson) {
            ingredients.add(ingredientFromJson((JsonObject)element));
        }
        JsonObject resultJson = json.getAsJsonObject("result");
        Item resultItem = Registries.ITEM.get(Identifier.of(resultJson.get("item").getAsString()));
        int count = resultJson.has("count") ? resultJson.get("count").getAsInt() : 1;
        ItemStack output = new ItemStack(resultItem, count);
        JsonObject containerJson = json.getAsJsonObject("container");
        Optional<Item> container = Optional.empty();
        if (containerJson != null) {
            container = Optional.of(Registries.ITEM.get(Identifier.of(containerJson.get("item").getAsString())));
        }
        int waterConsume = json.get("water").getAsInt();
        int cookingTime = json.get("time").getAsInt();
        float experience = json.get("experience").getAsFloat();
        return new PotCookingRecipe(ingredients, output, container, waterConsume, cookingTime, experience);
    }

    public static Ingredient ingredientFromJson(JsonObject json) {
        String itemId = json.get("item").getAsString();
        Item item = Registries.ITEM.get(Identifier.of(itemId));
        if (item == Items.AIR) throw new IllegalArgumentException("Unknown item: " + itemId);
        return Ingredient.ofItems(item);
    }

    private enum Type {
        FERMENTING, GRINDING, POTCOOKING
    }

    private static void loadOneTypeRecipe(Map<Identifier, Resource> resources, Type type) {
        for (Map.Entry<Identifier, Resource> entry : resources.entrySet()) {
            Identifier id = entry.getKey();
            try (InputStream stream = entry.getValue().getInputStream()) {
                JsonObject json = JsonParser.parseReader(new InputStreamReader(stream)).getAsJsonObject();
                if (type == Type.FERMENTING) {
                    FermenterRecipe recipe = readFermenterRecipe(json);
                    RecipeManager.registerFermenting(recipe);
                } else if (type == Type.GRINDING) {
                    MortarRecipe recipe = readMortarRecipe(json);
                    RecipeManager.registerGrinding(recipe);
                } else if (type == Type.POTCOOKING) {
                    PotCookingRecipe recipe = readPotCookingRecipe(json);
                    RecipeManager.registerPotCooking(recipe);
                }
                System.out.println("(food-in-wild) loaded recipe " + id);
                } catch (Exception e) {
                System.err.println("(food-in-wild) Error loading recipe " + id + ": " + e.getMessage());
            }
        }
    }

    public static void loadRecipes(MinecraftServer server) {
        ResourceManager resourceManager = server.getResourceManager();
        RecipeManager.clear();
        loadOneTypeRecipe(resourceManager.findResources("modrecipes/fermenter", id -> id.getPath().endsWith(".json")), Type.FERMENTING);
        loadOneTypeRecipe(resourceManager.findResources("modrecipes/mortar", id -> id.getPath().endsWith(".json")), Type.GRINDING);
        loadOneTypeRecipe(resourceManager.findResources("modrecipes/pot_cooking", id -> id.getPath().endsWith(".json")), Type.POTCOOKING);
    }
}