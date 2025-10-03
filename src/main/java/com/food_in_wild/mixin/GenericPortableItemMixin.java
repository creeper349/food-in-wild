package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.food_in_wild.block.template.ClusterLikeBlock;
import com.food_in_wild.block.template.ClusterLikeBlockItems;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

@Mixin(ItemStack.class)
public class GenericPortableItemMixin {

    @Inject(method = "useOnBlock", at = @At("HEAD"), cancellable = true)
    public void putPortableClusterItems(ItemUsageContext context, CallbackInfoReturnable<ActionResult> cir) {
        ItemStack stack = context.getStack();
        Item item = stack.getItem();
        ClusterLikeBlock putblock = ClusterLikeBlockItems.getblock(item);
        if (putblock != null) {
            World world = context.getWorld();
            BlockPos pos = context.getBlockPos();
            BlockPos above = pos.up();
            if (!world.isClient && world.getBlockState(above).isReplaceable()) {
                Block block = world.getBlockState(pos).getBlock();
                if (block.getDefaultState().isSideSolidFullSquare(world, pos, Direction.UP)) {
                    BlockState setblock = putblock.getDefaultState();
                    world.setBlockState(above, setblock);
                    stack.decrement(1);
                    world.playSound(null, above.getX(), above.getY(), above.getZ(), SoundEvents.BLOCK_STONE_PLACE, SoundCategory.BLOCKS);
                    cir.setReturnValue(ActionResult.SUCCESS);
                }
            }
        }
    }
}
