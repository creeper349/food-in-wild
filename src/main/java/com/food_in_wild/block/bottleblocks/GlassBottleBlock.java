package com.food_in_wild.block.bottleblocks;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;

import com.food_in_wild.item.BottledItem;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

public class GlassBottleBlock extends Block {

    private static final VoxelShape SHAPE = VoxelShapes.cuboid(0.25, 0.0, 0.25, 0.8125, 0.9375, 0.8125);
    
    public GlassBottleBlock() {
        super(AbstractBlock.Settings.create()
            .breakInstantly()
            .sounds(BlockSoundGroup.GLASS)
            .pistonBehavior(PistonBehavior.DESTROY));
    }

    @Override
    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        ItemStack stack = player.getMainHandStack();
        for (BottleBlockInfo bottle : BOTTLE_INFO.get()) {
            if (bottle.matcher.test(stack)) {
                world.setBlockState(pos, bottle.newBlockState);
                world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS);
                if (!player.isCreative()) {
                    stack.decrement(1);
                    if (!player.getInventory().insertStack(Items.GLASS_BOTTLE.getDefaultStack())) {
                        player.dropItem(Items.GLASS_BOTTLE.getDefaultStack(), false);
                    }
                }
                return ActionResult.SUCCESS;
            }
        }
        return ActionResult.PASS;
    }

    @Override
    public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        return world.getBlockState(pos.down()).isSideSolidFullSquare(world, pos.down(), Direction.UP);
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }

    private record BottleBlockInfo(
        Predicate<ItemStack> matcher,
        BlockState newBlockState
    ) {}

    private static final Supplier<List<BottleBlockInfo>> BOTTLE_INFO = () -> List.of(
        new BottleBlockInfo(stack -> stack.isOf(Items.POTION) && 
            ((PotionContentsComponent)stack.getOrDefault(DataComponentTypes.POTION_CONTENTS, 
                PotionContentsComponent.DEFAULT)).matches(Potions.WATER), 
            GlassBottleRegister.WATER_BOTTLE_BLOCK.getDefaultState()),
        new BottleBlockInfo(stack -> stack.isOf(BottledItem.OIL_BOTTLE), 
            GlassBottleRegister.OIL_BOTTLE_BLOCK.getDefaultState()),
        new BottleBlockInfo(stack -> stack.isOf(Items.HONEY_BOTTLE), 
            GlassBottleRegister.HONEY_BOTTLE_BLOCK.getDefaultState()),
        new BottleBlockInfo(stack -> stack.isOf(BottledItem.VINEGAR_BOTTLE), 
            GlassBottleRegister.VINEGAR_BOTTLE_BLOCK.getDefaultState()),
        new BottleBlockInfo(stack -> stack.isOf(BottledItem.PURIFIED_WATER_BOTTLE), 
            GlassBottleRegister.PURIFIED_WATER_BOTTLE_BLOCK.getDefaultState()),
        new BottleBlockInfo(stack -> stack.isOf(BottledItem.MAPLE_SYRUP_BOTTLE), 
            GlassBottleRegister.MAPLE_SYRUP_BOTTLE_BLOCK.getDefaultState())
    );
}