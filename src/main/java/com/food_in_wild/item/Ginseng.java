package com.food_in_wild.item;

import com.food_in_wild.block.GinsengBlock;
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

public class Ginseng extends Item {
    public Ginseng(Item.Settings settings) {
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
                int light = world.getLightLevel(above);
                if (light >= 6 && light <= 12) {
                    BlockState setblock = ModBlocks.GINSENG_BLOCK.getDefaultState().with(GinsengBlock.STAGE, 0);
                    world.setBlockState(above, setblock);
                    context.getStack().decrement(1);
                    world.playSound(null, above.getX(), above.getY(), above.getZ(), SoundEvents.BLOCK_GRASS_PLACE, SoundCategory.BLOCKS);
                    return ActionResult.SUCCESS;
                }
            }
        }
        return ActionResult.PASS;
    }
}
