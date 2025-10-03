package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.food_in_wild.block.ModBlocks;

import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Direction;

@Mixin(ItemStack.class)
public class BowlBlockPlaceMixin {

    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    public void putPortableClusterItems(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        if (context.getStack().getItem() == Items.BOWL && context.getPlayer().isSneaking()) {
            context.getWorld().playSound(context.getPlayer(), context.getBlockPos(), SoundEvents.BLOCK_WOOD_PLACE, SoundCategory.BLOCKS);
            if (context.getWorld() instanceof ServerWorld serverWorld && context.getSide() == Direction.UP) {
                    serverWorld.setBlockState(context.getBlockPos().up(), ModBlocks.BOWL_BLOCK.getPlacementState(new ItemPlacementContext(context)));
                    if (!context.getPlayer().isCreative()) {
                        context.getStack().decrement(1);
                    }
                    cir.setReturnValue(ActionResult.SUCCESS);
                
            }
        }
    }
}