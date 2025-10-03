package com.food_in_wild.block.blockentity;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.StoveBlock;
import com.food_in_wild.item.BarbecueItem;
import com.food_in_wild.item.nbt.BarbecueComponent;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtInt;
import net.minecraft.nbt.NbtList;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class StoveBlockEntity extends BlockEntity implements SidedInventory {
    protected DefaultedList<ItemStack> inventory = DefaultedList.ofSize(3, ItemStack.EMPTY);
    public int burningTime = 0;
    public int[] nextStageCountdown = {0, 0, 0};
    public StoveBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.STOVE, pos, state);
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
    public ItemStack removeStack(int slot) {
        ItemStack removed = inventory.get(slot);
        inventory.set(slot, ItemStack.EMPTY);
        markDirty();
        return removed;
    }

    @Override
    public int[] getAvailableSlots(Direction side) {
        int[] arr = {0, 1, 2};
        return arr;
    }

    @Override
    public boolean canInsert(int slot, ItemStack stack, @Nullable Direction dir) {
        return !(inventory.get(slot).getCount() >= 1) && (stack.getItem() instanceof BarbecueItem);
    }

    @Override
    public boolean canExtract(int slot, ItemStack stack, Direction dir) {
        return false;
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        super.readNbt(nbt, registryLookup);
        Inventories.readNbt(nbt, inventory, registryLookup);
        this.burningTime = nbt.getInt("BurningTime");

        if (nbt.contains("NextStageCountdown", NbtElement.LIST_TYPE)) {
            NbtList list = nbt.getList("NextStageCountdown", NbtElement.INT_TYPE);
            for (int i = 0; i < Math.min(list.size(), nextStageCountdown.length); i++) {
                nextStageCountdown[i] = list.getInt(i);
            }
        }
        Inventories.readNbt(nbt, inventory, registryLookup);
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        Inventories.writeNbt(nbt, inventory, registryLookup);
        nbt.putInt("BurningTime", this.burningTime);

        NbtList list = new NbtList();
        for (int val : nextStageCountdown) {
            list.add(NbtInt.of(val));
        }
        nbt.put("NextStageCountdown", list);
        super.writeNbt(nbt, registryLookup);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt(RegistryWrapper.WrapperLookup registryLookup) {
        NbtCompound nbtCompound = new NbtCompound();
        Inventories.writeNbt(nbtCompound, this.inventory, true, registryLookup);
        return nbtCompound;
    }

    public void appendBurningTime(int time) {
        this.burningTime += time;
    }

    public static void tick(World world, BlockPos pos, BlockState state, StoveBlockEntity be) {
        if (world.isClient) return;
        if (be.burningTime > 0) {
            be.burningTime --;
            if (be.burningTime <= 0) {
                world.setBlockState(pos, state.with(StoveBlock.LIT, false));
            }
            for (int i = 0; i < be.size(); i++) {
                ItemStack stack = be.getStack(i);
                if (!stack.isEmpty()) {
                    BarbecueItem barbecueItem = (BarbecueItem)stack.getItem();
                    be.nextStageCountdown[i] --;
                    if (be.nextStageCountdown[i] <= 0) {
                        be.nextStageCountdown[i] = barbecueItem.getMaxCookTime() / 4;
                        BarbecueComponent oldComponent = BarbecueItem.getComponent(stack);
                        BarbecueComponent newComponent = new BarbecueComponent(Math.min(3, oldComponent.cookStage() + 1), 
                            oldComponent.salted(), oldComponent.chili(), oldComponent.oiled());
                        BarbecueItem.setComponent(stack, newComponent);
                        markDirty(world, pos, state);
                    }
                }
            }
        }
    }
}