package com.food_in_wild.block.screenhandlers;

import com.food_in_wild.block.blockentity.PotBlockEntity;

import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PropertyDelegate;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Position;

public class PotScreenHandler extends ScreenHandler {
    public final PotBlockEntity blockEntity;
    public final Inventory inventory;
    public final BlockPos pos;
    public final PropertyDelegate property;
    public PotScreenHandler(int syncId, PlayerInventory playerInventory, Inventory inventory, BlockPos pos) {
        super(ModScreenHandlers.POT_HANDLER, syncId);
        this.pos = pos;
        this.inventory = inventory;
        this.blockEntity = (PotBlockEntity)playerInventory.player.getWorld().getBlockEntity(pos);
        this.property = blockEntity.propertyDelegate;
        this.addProperties(property);
        inventory.onOpen(playerInventory.player);
        PotBlockEntity be = this.blockEntity;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                this.addSlot(new Slot(be, i * 3 + j, 65 + j * 18, 23 + i * 18));
            }
        }
        this.addSlot(new Slot(be, 9, 151, 23) {
            @Override public boolean canInsert(ItemStack stack) { return false;}
            @Override public boolean canTakeItems(PlayerEntity playerEntity) { return false;}
        });
        this.addSlot(new Slot(be, 10, 126, 59));
        this.addSlot(new Slot(be, 11, 151, 59) {
            @Override public boolean canInsert(ItemStack stack) { return false;}
        });
        this.addSlot(new Slot(be, 12, 41, 51));
        int m, l;
        for (m = 0; m < 3; ++m) {
            for (l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + m * 9 + 9, 8 + l * 18, 84 + m * 18));
            }
        }
        for (m = 0; m < 9; ++m) {
            this.addSlot(new Slot(playerInventory, m, 8 + m * 18, 142));
        }
    }

    public PotScreenHandler(int syncId, PlayerInventory playerInventory, BlockPos pos) {
        this(syncId, playerInventory, new SimpleInventory(13), pos);
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return this.inventory.canPlayerUse(player);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        Slot slot = this.slots.get(index);
        if (!slot.hasStack()) {
            return ItemStack.EMPTY;
        }

        ItemStack newStack = slot.getStack();
        ItemStack originalStack = newStack.copy();

        int containerSize = 7;
        int inventoryStart = containerSize;
        int inventoryEnd = inventoryStart + 36;

        if (index < containerSize) {
            if (!this.insertItem(newStack, inventoryStart, inventoryEnd, true)) {
                return ItemStack.EMPTY;
            }
        } else {
            if (!this.insertItem(newStack, 0, 6, false)) {
                return ItemStack.EMPTY;
            }
       }

        if (newStack.isEmpty()) {
            slot.setStack(ItemStack.EMPTY);
        } else {
            slot.markDirty();
        }

        return originalStack;
    }

    @Override
    public ScreenHandlerType<?> getType() {
        return ModScreenHandlers.POT_HANDLER;
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.inventory.onClose(player);
    }

    @Override
    public void onSlotClick(int slotIndex, int button, SlotActionType actionType, PlayerEntity player) {
        super.onSlotClick(slotIndex, button, actionType, player);
        if (slotIndex == 11) {
            float xp = this.blockEntity.getExperience();
            if (xp >= 1.0f) {
                Position pos = player.getPos();
                ExperienceOrbEntity entity = new ExperienceOrbEntity(player.getWorld(), pos.getX(), pos.getY(), pos.getZ(), (int)Math.floor((double)xp));
                if (player.getWorld() instanceof ServerWorld serverWorld) {
                    serverWorld.spawnEntity(entity);
                }
                this.blockEntity.setExperience((float)((double)xp - Math.floor(xp)));
            }
        }
    }

    public int getScaledProgress() {
        int progress = property.get(0);
        int barWidth = 24;
        int max = property.get(1);
        return (max == 0) ? 0 : progress * barWidth / max;
    }

    public BlockPos getPos() {
        return pos;
    }
}
