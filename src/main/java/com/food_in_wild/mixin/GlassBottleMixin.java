package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;

import com.food_in_wild.block.HangingBottleBlock;
import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.block.bottleblocks.GlassBottleRegister;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.GlassBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

@Mixin(GlassBottleItem.class)
public abstract class GlassBottleMixin extends Item{
    public GlassBottleMixin(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos clickedPos = context.getBlockPos();
        BlockPos placePos = clickedPos.offset(context.getSide());
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        if (!world.isClient) {
            ItemPlacementContext placementcontext = new ItemPlacementContext(context);
            if (world.getBlockState(clickedPos).isIn(BlockTags.LOGS) && world.getBlockState(placePos).isReplaceable()) {
                world.setBlockState(placePos, ModBlocks.GLASS_BOTTLE_HANGING.getDefaultState().with(HangingBottleBlock.FACING, context.getSide().getOpposite()));
                world.playSound(null, placePos, SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS);
                if (!player.isCreative()) {
                    stack.decrement(1);
                }
                return ActionResult.SUCCESS;
            }
            if (world.getBlockState(placePos).canReplace(placementcontext)) {
                if (world.getBlockState(placePos.down()).isSideSolidFullSquare(world, placePos, Direction.UP)) {
                    BlockState bottleblockstate = GlassBottleRegister.GLASS_BOTTLE_BLOCK.getDefaultState();
                    world.setBlockState(placePos, bottleblockstate);
                    world.playSound(null, placePos, SoundEvents.BLOCK_GLASS_PLACE, SoundCategory.BLOCKS);
                    if (!player.isCreative()) {stack.decrement(1);}
                    return ActionResult.SUCCESS;
                }
            }
        }
        return ActionResult.PASS;
    }
}
