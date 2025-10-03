package com.food_in_wild.block;

import java.util.HashSet;
import java.util.Set;
import java.util.Stack;

import com.food_in_wild.item.BottledItem;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class HangingBottleBlock extends Block {
    public static final MapCodec<HangingBottleBlock> CODEC = createCodec(HangingBottleBlock::new);
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
    public static final EnumProperty<HangingBottleFluids> FLUID = EnumProperty.of("fluid", HangingBottleFluids.class);
    public static final IntProperty FILL = IntProperty.of("fill", 0, 2);
    private static final VoxelShape SHAPE = Block.createCuboidShape(4.0, 3.0, 4.0, 12.0, 13.0, 12.0);
    private static final int SEARCH_MAX_BLOCKS = 100;
    public MapCodec<HangingBottleBlock> getCodec() {
        return CODEC;
    }

    public HangingBottleBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(FACING, Direction.NORTH).with(FILL, 0).with(FLUID, HangingBottleFluids.PURIFIED_WATER));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, FILL, FLUID});
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return (BlockState)this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return (BlockState)state.with(FACING, rotation.rotate((Direction)state.get(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.get(FACING)));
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
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        Direction facing = state.get(FACING);
        BlockPos targetPos = pos.offset(facing);
        BlockState targetState = world.getBlockState(targetPos);
        Block targetBlock = targetState.getBlock();
        if (random.nextInt(10) == 0) {
            if (isTreeHealthy(targetState, world, targetPos)) {
                world.setBlockState(pos, state.with(FILL, Math.min(state.get(FILL) + 1, 2)).with(FLUID, targetBlock == ModBlocks.MAPLE_LOG ? HangingBottleFluids.MAPLE_SYRUP : HangingBottleFluids.PURIFIED_WATER));
            }
        }
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (state.isOf(this) && !player.isCreative()) {
            ItemEntity entity;
            if (state.get(FLUID) == HangingBottleFluids.MAPLE_SYRUP && state.get(FILL) == 2) {
                entity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, new ItemStack(BottledItem.MAPLE_SYRUP_BOTTLE));
            } else if (state.get(FLUID) == HangingBottleFluids.PURIFIED_WATER && state.get(FILL) == 2) {
                entity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, new ItemStack(BottledItem.PURIFIED_WATER_BOTTLE));
            } else {
                entity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, new ItemStack(Items.GLASS_BOTTLE));
            }
            world.spawnEntity(entity);
        }
        super.onBreak(world, pos, state, player);
        return state;
    }

    public boolean isTreeHealthy(BlockState state, World world, BlockPos pos) {
        boolean hasLeaves = false, touchDirt = false;
        if (state.isIn(BlockTags.LOGS) && !world.isClient) {
            Stack<BlockPos> posStack = new Stack<>();
            Set<BlockPos> visited = new HashSet<>();
            posStack.push(pos);
            while (!posStack.isEmpty()) {
                BlockPos currentPos = posStack.pop();
                if (visited.contains(currentPos)) continue;
                visited.add(currentPos);
                if (visited.size() > SEARCH_MAX_BLOCKS) break;
                BlockState currentState = world.getBlockState(currentPos);
                if (currentState.isIn(BlockTags.LOGS)) {
                    for (Direction direction : Direction.values()) {
                        BlockPos neighborPos = currentPos.offset(direction);
                        if (!visited.contains(neighborPos)) {
                            if (world.getBlockState(neighborPos).isIn(BlockTags.LOGS)) {
                                posStack.push(neighborPos);
                            } else if (world.getBlockState(neighborPos).isIn(BlockTags.LEAVES)) {
                                hasLeaves = true;
                            } else if (world.getBlockState(neighborPos).isIn(BlockTags.DIRT)) {
                                if (currentState.get(PillarBlock.AXIS) == direction.getAxis()) {
                                    touchDirt = true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return touchDirt && hasLeaves;
    }

    public enum HangingBottleFluids implements StringIdentifiable {
        PURIFIED_WATER("purified_water"),
        MAPLE_SYRUP("maple_syrup");

        private final String name;

        HangingBottleFluids(String name) {
            this.name = name;
        }

        @Override
        public String asString() {
            return name;
        }
    }
}
