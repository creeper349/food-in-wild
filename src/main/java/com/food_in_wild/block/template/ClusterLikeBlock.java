package com.food_in_wild.block.template;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

public class ClusterLikeBlock extends Block {
    public static final IntProperty COUNT = IntProperty.of("count", 1, 4);
    public Item blockItem;
    public SoundEvent placesound;
    public SoundEvent breaksound;
    public FoodComponent food;
    protected VoxelShape SHAPE;
    public ClusterLikeBlock(Settings settings, Item blockItem, SoundEvent placesound, SoundEvent breaksound, FoodComponent food, double height) {
        super(settings.nonOpaque().breakInstantly().blockVision((state, world, pos) -> false));
        this.blockItem = blockItem;
        this.placesound = placesound;
        this.breaksound = breaksound;
        this.food = food;
        SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, height, 16.0);
        this.setDefaultState(this.getStateManager().getDefaultState().with(COUNT, 1));
    }

    public ClusterLikeBlock(Settings settings, Item blockItem, double height) {
        this(settings, blockItem, SoundEvents.BLOCK_STONE_PLACE, SoundEvents.BLOCK_STONE_BREAK, null, height);
    }

    public ClusterLikeBlock(Settings settings, Item blockItem) {
        this(settings, blockItem, SoundEvents.BLOCK_STONE_PLACE, SoundEvents.BLOCK_STONE_BREAK, null, 4.0);
    }

    public int getCount(BlockState state) {
        return state.get(COUNT);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(COUNT);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (player.isSneaking()) {
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        int count = state.get(COUNT);
        if (stack.isOf(this.blockItem) && count < 4) {
            world.setBlockState(pos, state.with(COUNT, count + 1));
            if (!player.isCreative()) {
                stack.decrement(1);
            }
            world.playSound(player, pos, this.placesound, SoundCategory.BLOCKS);
            return ItemActionResult.SUCCESS;
        } else {
            if (this.food != null && player.canConsume(food.canAlwaysEat())) {
                player.getHungerManager().eat(food);
                world.playSound(player, pos, SoundEvents.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS);
            } else {
                ItemStack newStack = new ItemStack(this.blockItem);
                if (!player.getInventory().insertStack(newStack)) {
                    player.dropItem(newStack, false);
                }
                world.playSound(player, pos, this.breaksound, SoundCategory.BLOCKS);
            }
            if (count == 1) {
                world.setBlockState(pos, Blocks.AIR.getDefaultState());
            } else {
                world.setBlockState(pos, state.with(COUNT, count - 1));
            }
            return ItemActionResult.SUCCESS;
        }
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.down();
        BlockState downstate = world.getBlockState(blockPos);
        return downstate.isSideSolidFullSquare(world, blockPos, Direction.UP);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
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
    protected boolean canPathfindThrough(BlockState state, NavigationType type) {
        return false;
    }
}