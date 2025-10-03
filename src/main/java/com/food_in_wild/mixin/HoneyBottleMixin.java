package com.food_in_wild.mixin;

import org.spongepowered.asm.mixin.Mixin;

import com.food_in_wild.block.bottleblocks.GlassBottleRegister;

import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.HoneyBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

@Mixin(HoneyBottleItem.class)
public abstract class HoneyBottleMixin extends Item{
    public HoneyBottleMixin(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        BlockPos placePos = context.getBlockPos().offset(context.getSide());
        PlayerEntity player = context.getPlayer();
        ItemStack stack = context.getStack();
        if (!world.isClient) {
            ItemPlacementContext placementcontext = new ItemPlacementContext(context);
            if (world.getBlockState(placePos).canReplace(placementcontext)) {
                if (world.getBlockState(placePos.down()).isSideSolidFullSquare(world, placePos, Direction.UP)) {
                    BlockState bottleblockstate = GlassBottleRegister.HONEY_BOTTLE_BLOCK.getDefaultState();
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
