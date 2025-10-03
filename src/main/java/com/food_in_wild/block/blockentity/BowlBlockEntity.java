package com.food_in_wild.block.blockentity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.item.BottledItem;
import com.food_in_wild.item.Ingredients;
import com.food_in_wild.item.ModItems;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class BowlBlockEntity extends BlockEntity implements SidedInventory {
    protected DefaultedList<ItemStack> inventory = DefaultedList.ofSize(6, ItemStack.EMPTY);
    protected Set<PseudoFluidType> fluidTypes = new HashSet<>();
    public BowlBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BOWL, pos, state);
    }

    @Override
    public void setStack(int slot, ItemStack stack) {
        inventory.set(slot, stack);
        if (stack.getCount() > getMaxCountPerStack()) {
            stack.setCount(getMaxCountPerStack());
        }
        markDirty();
    }

    @Override
    public BlockEntityUpdateS2CPacket toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        return createNbt(registryLookup);
    }

    @Override
    public boolean canPlayerUse(PlayerEntity player) {
        return true;
    }

    @Override
    public ItemStack getStack(int slot) {
        return inventory.get(slot);
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : inventory) {
            if (!stack.isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack removeStack(int slot, int amount) {
        ItemStack stack = inventory.get(slot);
        if (stack.isEmpty() || amount <= 0) return ItemStack.EMPTY;
        ItemStack splitStack = stack.split(amount);
        if (stack.isEmpty()) {
        inventory.set(slot, ItemStack.EMPTY);
        }
        markDirty();
        return splitStack;
    }

    @Override
    public int size() {
        return inventory.size();
    }

    @Override
    public void clear() {
        inventory.clear();
        fluidTypes.clear();
    }

    @Override
    public ItemStack removeStack(int slot) {
        ItemStack removed = inventory.get(slot);
        inventory.set(slot, ItemStack.EMPTY);
        markDirty();
        return removed;
    }

    @Override
    public int[] getAvailableSlots(Direction side) {
        int[] arr = {0, 1, 2, 3};
        return arr;
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
        return !(inventory.get(slot).getCount() >= 1) && (!stack.isOf(Items.GLASS_BOTTLE));
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        return false;
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        NbtList listTag = nbt.getList("FluidTypes", NbtElement.STRING_TYPE);
        fluidTypes.clear();
        System.out.println(listTag);
        for (int i = 0; i < listTag.size(); i++) {
            fluidTypes.add(PseudoFluidType.getFromID(listTag.getString(i)));
            System.out.println("loaded:" + fluidTypes);
        }
        Inventories.readNbt(nbt, inventory, registryLookup);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.writeNbt(nbt, inventory, registryLookup);
        NbtList fluidList = new NbtList();
        for (PseudoFluidType fluid : fluidTypes) {
            fluidList.add(NbtString.of(fluid.id.toString()));
        }
        nbt.put("FluidTypes", fluidList);
        super.writeNbt(nbt, registryLookup);
    }

    public ItemActionResult insertItem(ItemStack stack, PlayerEntity player) {
        PseudoFluidType fluidType = PseudoFluidType.getFromItem(stack.getItem());
        if (fluidType != null && !this.fluidTypes.contains(fluidType)) {
            this.fluidTypes.add(fluidType);
            if (!player.isCreative()) {
                stack.decrement(1);
                player.giveItemStack(new ItemStack(Items.GLASS_BOTTLE));
            }
            markDirty();
            return ItemActionResult.SUCCESS;
        }
        for (int i = 0; i < inventory.size(); i++) {
            if (this.canInsert(i, stack, null)) {
                setStack(i, stack.copyWithCount(1));
                if (!player.isCreative()) {
                    stack.decrement(1);
                }
                markDirty();
                return ItemActionResult.SUCCESS;
            }
        }
        return extractItem(stack, player);
    }

    public ItemActionResult extractItem(ItemStack stack, PlayerEntity player) {
        if (stack.isOf(Items.GLASS_BOTTLE)) {
            if (this.fluidTypes.size() == 1) {
                PseudoFluidType fluidType = this.fluidTypes.iterator().next();
                ItemStack result = new ItemStack(fluidType.getItem());
                ItemEntity itemEntity = new ItemEntity(this.getWorld(), this.getPos().getX(), this.getPos().getY(), this.getPos().getZ(), result);
                if (!player.isCreative()) {stack.decrement(1);}
                this.getWorld().spawnEntity(itemEntity);
                this.fluidTypes.remove(fluidType);
                markDirty();
                return ItemActionResult.SUCCESS;
            }
        } else {
            for (int i = inventory.size() - 1; i >= 0; i--) {
                ItemStack slotStack = inventory.get(i);
                if (!slotStack.isEmpty()) {
                    ItemStack result = slotStack.copy();
                    result.setCount(1);
                    ItemEntity itemEntity = new ItemEntity(this.getWorld(), this.getPos().getX(), this.getPos().getY(), this.getPos().getZ(), result);
                    this.getWorld().spawnEntity(itemEntity);
                    this.removeStack(i, 1);
                    markDirty();
                    return ItemActionResult.SUCCESS;
                }
            }
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public Set<PseudoFluidType> getFluidTypes() {
        return this.fluidTypes;
    }

    public static final class BowlRecipe {
        public List<Item> ingredients;
        public Set<PseudoFluidType> ingredientFluids;
        public Block result;
        public Item tool;
        public Item dropItem;
        private static final List<BowlRecipe> registryTable = new ArrayList<>();

        public BowlRecipe(List<Item> ingredients, Set<PseudoFluidType> ingredientFluids, Item tool, Block result, Item dropItem) {
            this.ingredients = ingredients;
            this.ingredientFluids = ingredientFluids;
            this.tool = tool;
            this.result = result;
            this.dropItem = dropItem;
        }

        public static BowlRecipe match(BowlBlockEntity be) {
            for (BowlRecipe recipe : registryTable) {
                List<Item> invItems = be.inventory.stream()
                    .filter(stack -> !stack.isEmpty())
                    .map(ItemStack::getItem)
                    .toList();

                if (invItems.size() != recipe.ingredients.size()) {
                    continue;
                }

                List<Item> recipeItems = new ArrayList<>(recipe.ingredients);
                List<Item> invCopy = new ArrayList<>(invItems);

                Collections.sort(recipeItems, Comparator.comparing(item -> Registries.ITEM.getId(item).toString()));
                Collections.sort(invCopy, Comparator.comparing(item -> Registries.ITEM.getId(item).toString()));

                if (recipeItems.equals(invCopy) && recipe.ingredientFluids.equals(be.getFluidTypes())) {
                    return recipe;
                }
            }
            return null;
        }


        public static void registerRecipes() {
            registryTable.add(new BowlRecipe(
                List.of(Items.SEAGRASS, Items.SEAGRASS, Items.SEAGRASS, Ingredients.SALT, Ingredients.CHILI_PEPPER_POWDER, Ingredients.MINCED_GARLIC),
                Set.of(PseudoFluidType.getFromItem(BottledItem.VINEGAR_BOTTLE)),
                Items.STICK,
                ModBlocks.SEAGRASS_SALAD,
                null
            ));
            registryTable.add(new BowlRecipe(
                List.of(Items.CARROT, Items.CARROT, Items.CARROT, Ingredients.SALT, Ingredients.CHILI_PEPPER_POWDER, Ingredients.MINCED_GARLIC),
                Set.of(PseudoFluidType.getFromItem(BottledItem.VINEGAR_BOTTLE), PseudoFluidType.getFromItem(BottledItem.OIL_BOTTLE)),
                Items.STICK,
                ModBlocks.CARROT_SALAD,
                null
            ));
            registryTable.add(new BowlRecipe(
                List.of(ModItems.TOAST, ModItems.SWEET_BERRIES_JAM),
                Set.of(),
                null,
                ModBlocks.BOWL_BLOCK,
                ModItems.SWEET_BERRIES_JAM_TOAST
            ));
            registryTable.add(new BowlRecipe(
                List.of(ModItems.TOAST, ModItems.BLUEBERRY_JAM),
                Set.of(),
                null,
                ModBlocks.BOWL_BLOCK,
                ModItems.BLUEBERRY_JAM_TOAST
            ));
            registryTable.add(new BowlRecipe(
                List.of(ModItems.TOAST, Ingredients.CHEESE),
                Set.of(),
                null,
                ModBlocks.BOWL_BLOCK,
                ModItems.CHEESE_TOAST
            ));
            registryTable.add(new BowlRecipe(
                List.of(Items.MELON_SLICE, Items.APPLE, Items.SWEET_BERRIES, ModItems.BLUEBERRY, Items.SUGAR, Ingredients.CHEESE),
                Set.of(),
                Items.STICK,
                ModBlocks.FRUIT_SALAD,
                null
            ));
            registryTable.add(new BowlRecipe(
                List.of(ModItems.TOAST, ModItems.GLOW_BERRIES_JAM),
                Set.of(),
                null,
                ModBlocks.BOWL_BLOCK,
                ModItems.GLOW_BERRIES_JAM_TOAST
            ));
            registryTable.add(new BowlRecipe(
                List.of(ModItems.TOAST, ModItems.CABBAGE_LEAVE, Items.COOKED_BEEF, ModItems.TOAST),
                Set.of(),
                null,
                ModBlocks.BOWL_BLOCK,
                ModItems.SANDWICH
            ));
        }
    }
}