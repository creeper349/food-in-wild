package com.food_in_wild.block.blockentity;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.block.StoveBlock;
import com.food_in_wild.block.modrecipes.PotCookingRecipe;
import com.food_in_wild.block.modrecipes.RecipeManager;
import com.food_in_wild.block.screenhandlers.PotScreenHandler;
import com.food_in_wild.item.BottledItem;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.LootableContainerBlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class PotBlockEntity extends LootableContainerBlockEntity implements SidedInventory, ExtendedScreenHandlerFactory<BlockPos> {

    public static final int INPUT_SLOTS = 8;
    public static final int RESULT_SLOT = 9;
    public static final int CONTAINER_SLOT = 10;
    public static final int OUTPUT_SLOT = 11;
    public static final int WATER_SLOT = 12;
    public static final int DEFAULT_COOKING_TIME = 10000;
    protected DefaultedList<ItemStack> inventory = DefaultedList.ofSize(13, ItemStack.EMPTY);
    public int cookTime = 0;
    public int maxcookTime = 0;
    public float currentExperience = 0.0f;
    public int rawWaterPercent = 0;
    public int purifiedWaterPercent = 0;
    public @Nullable PotCookingRecipe currentRecipe = null;
    public final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) { return switch (index) { case 0 -> cookTime; case 1 -> maxcookTime; case 2 -> rawWaterPercent; case 3 -> purifiedWaterPercent; default -> 0; }; }
        @Override
        public void set(int index, int value) { if (index == 0) {cookTime = value;} else if (index == 1) {maxcookTime = value;} else if (index == 2) {rawWaterPercent = value;} else if (index == 3) {purifiedWaterPercent = value;} }
        @Override
        public int size() { return 4; }
    };

    public PotBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.POT, pos, state);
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
    protected ScreenHandler createScreenHandler(int syncId, PlayerInventory playerInventory) {
        return new PotScreenHandler(syncId, playerInventory, this.pos);
    }

    @Override
    public BlockEntityUpdateS2CPacket toUpdatePacket() {
        return BlockEntityUpdateS2CPacket.create(this);
    }

    @Override
    protected DefaultedList<ItemStack> getHeldStacks() {
        return this.inventory;
    }

    @Override
    protected void setHeldStacks(DefaultedList<ItemStack> inventory) {
       this.inventory = inventory;
    }

    @Override
    protected Text getContainerName() {
        return Text.translatable(getCachedState().getBlock().getTranslationKey());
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
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        return (slot == OUTPUT_SLOT);
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, Direction dir) {
        return (slot >= 0 && slot <= INPUT_SLOTS && dir == Direction.UP) || (slot == WATER_SLOT && (dir == Direction.WEST || dir == Direction.EAST)) || (slot == CONTAINER_SLOT && (dir == Direction.NORTH || dir == Direction.SOUTH));
    }

    @Override
    public int[] getAvailableSlots(Direction side) {
        int[] slots = new int[inventory.size()];
        for (int i = 0; i < slots.length; i++) slots[i] = i;
        return slots;
    }

    @Override
    public ItemStack removeStack(int slot) {
        ItemStack removed = inventory.get(slot);
        inventory.set(slot, ItemStack.EMPTY);
        markDirty();
        return removed;
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Inventories.readNbt(nbt, inventory, registryLookup);
        rawWaterPercent = nbt.getInt("RawWater");
        purifiedWaterPercent = nbt.getInt("PurifiedWater");
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.writeNbt(nbt, inventory, registryLookup);
        nbt.putInt("RawWater", rawWaterPercent);
        nbt.putInt("PurifiedWater", purifiedWaterPercent);
        super.writeNbt(nbt, registryLookup);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayerEntity player) {
       return pos;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.food-in-wild.pot");
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity player) {
        return new PotScreenHandler(syncId, inv, this.pos);
    }

    public float getExperience() {
        return this.currentExperience;
    }

    public void setExperience(float xp) {
        this.currentExperience = xp;
    }

    public static void tick(World world, BlockPos pos, BlockState state, PotBlockEntity be) {
        BlockState stateDown = world.getBlockState(pos.down());
        boolean isHeated = stateDown.isOf(ModBlocks.STOVE_BLOCK) && stateDown.get(StoveBlock.LIT) == true;
        if (isHeated) {
            if (be.rawWaterPercent > 0 && be.purifiedWaterPercent < 100 && world.getTime() % 10 == 0) {
                be.rawWaterPercent--;
                be.purifiedWaterPercent++;
            }
            if (be.currentRecipe != null) {
                if (be.currentRecipe.getOutput().getItem().equals(be.getStack(RESULT_SLOT).getItem()) || be.getStack(RESULT_SLOT).isEmpty()) {
                    if (!be.currentRecipe.matches(be)) {
                        be.currentRecipe = null;
                        be.cookTime = 0;
                        be.maxcookTime = 0;
                    } else if (be.cookTime < be.maxcookTime) {
                        be.cookTime++;
                    } else if (be.cookTime >= be.maxcookTime) {
                        ItemStack output = new ItemStack(be.currentRecipe.getOutput().getItem(), (be.getStack(RESULT_SLOT).isEmpty() ? 0 : be.getStack(RESULT_SLOT).getCount()) + be.currentRecipe.getOutput().getCount());
                        be.inventory.set(RESULT_SLOT, output);
                        be.currentExperience += be.currentRecipe.getExperience();
                        for (int i = 0; i <= INPUT_SLOTS; i++) {
                            be.inventory.set(i, be.inventory.get(i).getCount() > 1 ? new ItemStack(be.inventory.get(i).getItem(), be.inventory.get(i).getCount() - 1) : ItemStack.EMPTY);
                        }
                        be.currentRecipe = null;
                    }
                }
            }
            if (be.currentRecipe == null) {
                be.cookTime = 0;
                if (be.inventory.get(RESULT_SLOT).getCount() < be.inventory.get(RESULT_SLOT).getMaxCount()) {
                    PotCookingRecipe recipe = RecipeManager.findPotCookingMatchingRecipe(be);
                    if (recipe != null && (recipe.getOutput().getItem() == be.inventory.get(RESULT_SLOT).getItem() || be.inventory.get(RESULT_SLOT).isEmpty())) {
                        System.out.println("found recipe: " + recipe);
                        if (be.purifiedWaterPercent >= recipe.getWaterConsume()) {
                            be.currentRecipe = recipe;
                            be.maxcookTime = recipe.getCookTime();
                            be.cookTime = 0;
                            be.purifiedWaterPercent -= recipe.getWaterConsume();
                        }
                    }
                }
            }
            be.markDirty();
        }
        if (be.getStack(WATER_SLOT).getItem() == Items.GLASS_BOTTLE && be.getStack(WATER_SLOT).getCount() == 1 && be.purifiedWaterPercent >= 10) {
            be.setStack(WATER_SLOT, new ItemStack(BottledItem.PURIFIED_WATER_BOTTLE));
            be.purifiedWaterPercent -= 10;
            be.markDirty();
        }
        if (!be.getStack(RESULT_SLOT).isEmpty() && !be.getStack(CONTAINER_SLOT).isEmpty()) {
            ItemStack container = be.getStack(CONTAINER_SLOT);
            ItemStack result = be.getStack(RESULT_SLOT);
            Item recipeContainer = RecipeManager.getContainer(result);
            if (recipeContainer.equals(container.getItem()) && (result.getItem() == be.getStack(OUTPUT_SLOT).getItem() || be.getStack(OUTPUT_SLOT).isEmpty())) {
                if (result.getCount() <= container.getCount()) {
                    be.setStack(OUTPUT_SLOT, new ItemStack(result.getItem(), result.getCount() + be.getStack(OUTPUT_SLOT).getCount()));
                    be.setStack(RESULT_SLOT, ItemStack.EMPTY);
                    be.setStack(CONTAINER_SLOT, container.getCount() > 1 ? new ItemStack(container.getItem(), container.getCount() - 1) : ItemStack.EMPTY);
                } else {
                    be.setStack(OUTPUT_SLOT, new ItemStack(result.getItem(), container.getCount() + be.getStack(OUTPUT_SLOT).getCount()));
                    be.setStack(RESULT_SLOT, new ItemStack(result.getItem(), result.getCount() - container.getCount()));
                    be.setStack(CONTAINER_SLOT, ItemStack.EMPTY);
                }
            }
            be.markDirty();
        }
    }
}