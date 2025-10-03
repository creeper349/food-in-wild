package com.food_in_wild.item;

import com.food_in_wild.block.MintBlock;
import com.food_in_wild.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class Mint extends Item {
    public Mint(Item.Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos pos = context.getBlockPos();
        BlockPos above = pos.up();
        if (!world.isClient && world.getBlockState(above).isAir()) {
            Block block = world.getBlockState(pos).getBlock();
            if (block.getDefaultState().isIn(BlockTags.DIRT) || block.getDefaultState().isOf(Blocks.FARMLAND)) {
                BlockState setblock = ModBlocks.MINT_BLOCK.getDefaultState().with(MintBlock.STAGE, 0);
                world.setBlockState(above, setblock);
                if (!context.getPlayer().isCreative()) {context.getStack().decrement(1);}
                world.playSound(null, above.getX(), above.getY(), above.getZ(), SoundEvents.BLOCK_PINK_PETALS_PLACE, SoundCategory.BLOCKS);
                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }
}