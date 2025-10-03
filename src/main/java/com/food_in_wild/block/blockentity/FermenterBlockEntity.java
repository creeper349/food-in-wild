package com.food_in_wild.block.blockentity;

import java.util.ArrayList;
import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.modrecipes.FermenterRecipe;
import com.food_in_wild.block.modrecipes.RecipeManager;
import com.food_in_wild.block.screenhandlers.FermenterScreenHandler;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.LootableContainerBlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class FermenterBlockEntity extends LootableContainerBlockEntity implements SidedInventory, ExtendedScreenHandlerFactory<BlockPos> {

    private static final int INPUT_SLOTS = 6;
    private static final int OUTPUT_SLOT = 6;
    public static final int DEFAULT_FERMENTING_TIME = 10000;
    protected DefaultedList<ItemStack> inventory = DefaultedList.ofSize(7, ItemStack.EMPTY);
    public int fermentTime = 0;
    public int maxFermentTime = 0;
    public float currentExperience = 0.0f;
    public @Nullable FermenterRecipe currentRecipe = null;
    public final PropertyDelegate propertyDelegate = new PropertyDelegate() {
        @Override
        public int get(int index) { return switch (index) { case 0 -> fermentTime; case 1 -> maxFermentTime; default -> 0; }; }
        @Override
        public void set(int index, int value) { if (index == 0) {fermentTime = value;} else {maxFermentTime = value;} }
        @Override
        public int size() { return 2; }
    };

    public FermenterBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.FERMENTER, pos, state);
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
        return new FermenterScreenHandler(syncId, playerInventory, this.pos);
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
       markDirty();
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
        return (slot >= 0 && slot < INPUT_SLOTS);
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
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.writeNbt(nbt, inventory, registryLookup);
        super.writeNbt(nbt, registryLookup);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayerEntity player) {
       return pos;
    }

    @Override
    public Text getDisplayName() {
        return Text.translatable("block.food-in-wild.fermenter");
    }

    @Override
    public ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity player) {
        return new FermenterScreenHandler(syncId, inv, this.pos);
    }

    public float getExperience() {
        return this.currentExperience;
    }

    public void setExperience(float xp) {
        this.currentExperience = xp;
    }

    public static void tick(World world, BlockPos pos, BlockState state, FermenterBlockEntity be) {
        if (world.isClient) return;
        if (be.fermentTime > 0) {
            be.fermentTime--;
            be.maxFermentTime = be.currentRecipe.getTime();
            if (be.fermentTime <= 0 && be.currentRecipe != null) {
                if (!be.currentRecipe.matches(be)) {
                    be.currentRecipe = null;
                    be.maxFermentTime = 0;
                    be.markDirty();
                    return;
                }
                ItemStack output = be.currentRecipe.getOutput();
                ItemStack currentoutput = be.inventory.get(OUTPUT_SLOT);
                if (!currentoutput.isEmpty() && (
                    !currentoutput.isOf(output.getItem()) ||
                    currentoutput.getCount() + output.getCount() > currentoutput.getMaxCount())) {
                    be.fermentTime = 1;
                    return;
                }
                List<Ingredient> required = be.currentRecipe.getInput();
                List<Integer> matchedSlots = new ArrayList<>();
                for (Ingredient ingredient : required) {
                    for (int i = 0; i < INPUT_SLOTS; i++) {
                        if (matchedSlots.contains(i)) continue;
                        ItemStack input = be.inventory.get(i);
                        if (!input.isEmpty() && ingredient.test(input)) {
                            matchedSlots.add(i);
                            break;
                        }
                    }
                }
                if (currentoutput.isEmpty()) {
                    be.inventory.set(OUTPUT_SLOT, output.copy());
                } else {
                    currentoutput.increment(output.getCount());
                }
                for (int i : matchedSlots) {
                    ItemStack decrementstack = be.inventory.get(i);
                    decrementstack.decrement(1);
                }
                ItemStack remainder = be.currentRecipe.getRemainder();
                if (!remainder.isEmpty()) {
                    ItemEntity itemEntity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, remainder);
                    world.spawnEntity(itemEntity);
                }
                world.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.BLOCK_BREWING_STAND_BREW, SoundCategory.BLOCKS);
                be.currentExperience += be.currentRecipe.getExperience();
                if (world instanceof ServerWorld serverWorld) {
                    serverWorld.spawnParticles(ParticleTypes.SMOKE, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, 5, 0.3, 0.5, 0.3, 0.0);
                }
                be.currentRecipe = null;
                be.maxFermentTime = 0;
                be.markDirty();
            }
            return;
        }
        ItemStack currentOutput = be.inventory.get(OUTPUT_SLOT);
        if (!currentOutput.isEmpty() && currentOutput.getCount() >= currentOutput.getMaxCount()) {
            return; 
        }
        FermenterRecipe match = RecipeManager.findFermenterMatchingRecipe(be);
        if (match != null) {
            be.fermentTime = match.getTime();
            be.currentRecipe = match;
            be.markDirty();
        }
    }
}