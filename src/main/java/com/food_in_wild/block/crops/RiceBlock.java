package com.food_in_wild.block.crops;

import com.food_in_wild.block.ModBlocks;
import com.food_in_wild.block.RiceFieldBlock;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;

public class RiceBlock extends Block {
    public static final MapCodec<RiceBlock> CODEC = createCodec(RiceBlock::new);
    protected static final IntProperty AGE = IntProperty.of("age", 0, 4);
    private static final VoxelShape[] AGE_TO_SHAPE =
        new VoxelShape[] {Block.createCuboidShape(0.0, -4.0, 0.0, 16.0, 2.0, 16.0),
        Block.createCuboidShape(0.0, -4.0, 0.0, 16.0, 8.0, 16.0),
        Block.createCuboidShape(0.0, -4.0, 0.0, 16.0, 12.0, 16.0),
        Block.createCuboidShape(0.0, -4.0, 0.0, 16.0, 16.0, 16.0),
        Block.createCuboidShape(0.0, -4.0, 0.0, 16.0, 16.0, 16.0)};
    public MapCodec<RiceBlock> getCodec() {
        return CODEC;
    }

    public RiceBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(AGE, 0));
    }

    public int getAge(BlockState state) {
        return state.get(AGE);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return AGE_TO_SHAPE[this.getAge(state)];
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int age = state.get(AGE);
        Biome biome = world.getBiome(pos).value();
        float temp = biome.getTemperature();
        int light = world.getLightLevel(pos.up());
        if (age < 4 && temp >= 0.8f && light >= 9) {
            if (random.nextInt(6) == 0) {
                world.setBlockState(pos, state.with(AGE, age + 1));
            }
        }
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.down();
        BlockState downstate = world.getBlockState(blockPos);
        return downstate.isOf(ModBlocks.RICE_FIELD) && downstate.get(RiceFieldBlock.MOISTURE);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        return !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        if (stack.isOf(Items.BONE_MEAL) && this.getAge(state) < 4) {
            if (world instanceof ServerWorld serverWorld) {
                serverWorld.setBlockState(pos, state.with(AGE, state.get(AGE) + 1));
                serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 5, 0.5, 0.5, 0.5, 0.0);
            }
            world.playSound(player, pos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS);
            if (!player.isCreative()) {stack.decrement(1);}
            return ItemActionResult.SUCCESS;
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}