package com.food_in_wild.block;

import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;

public class AloesBlock extends Block {
    public static final MapCodec<AloesBlock> CODEC = createCodec(AloesBlock::new);
    public static final IntProperty STAGE = IntProperty.of("stage", 0, 2);
    private static final VoxelShape[] SHAPE =
        new VoxelShape[] {Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 12.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};
    public MapCodec<AloesBlock> getCodec() {
        return CODEC;
    }

    public AloesBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(STAGE, 2));
    }

    public int getAge(BlockState state) {
        return state.get(STAGE);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return SHAPE[this.getAge(state)];
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int stage = state.get(STAGE);
        Biome biome = world.getBiome(pos).value();
        float temp = biome.getTemperature();
        int light = world.getLightLevel(pos.up());
        if (stage <= 1) {
            if (temp >= 0.8f && light >= 9) {
                if (random.nextInt(30) == 0) {
                    world.setBlockState(pos, state.with(STAGE, stage + 1));
                }
            }
        }
        if (temp <= 0.0f) {
            if (random.nextInt(10) == 0) {
                world.setBlockState(pos, Blocks.DEAD_BUSH.getDefaultState());
            }
        }
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.down();
        BlockState downstate = world.getBlockState(blockPos);
        return downstate.isIn(BlockTags.SAND) || downstate.isOf(Blocks.GRAVEL) || downstate.isOf(Blocks.COARSE_DIRT);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }
}