package com.food_in_wild.block.bottleblocks;

import java.util.function.Supplier;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class GlassBottleContent extends GlassBottleBlock {
    
    private final Supplier<ItemStack> itemContentSupplier;
    public GlassBottleContent(Supplier<ItemStack> itemContentSupplier) {
        super();
        this.itemContentSupplier = itemContentSupplier;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        ItemStack stack = player.getMainHandStack();
        if (stack.isOf(Items.GLASS_BOTTLE)) {
            BlockState bottleblockstate = GlassBottleRegister.GLASS_BOTTLE_BLOCK.getDefaultState();
            world.setBlockState(pos, bottleblockstate);
            world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_EMPTY, SoundCategory.BLOCKS);
            if (!player.isCreative()) {
                stack.decrement(1);
                ItemStack content = this.itemContentSupplier.get();
                if (!player.getInventory().insertStack(content)) {
                    player.dropItem(content, false);
                }
            }
        }
        return ActionResult.SUCCESS;
    }
}