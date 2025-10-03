package com.food_in_wild.block;

import com.food_in_wild.item.ModItems;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.tag.BlockTags;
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

public class MintBlock extends Block {
    public static final MapCodec<MintBlock> CODEC = createCodec(MintBlock::new);
    public static final IntProperty STAGE = IntProperty.of("stage", 0, 3);
    private static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    public MapCodec<MintBlock> getCodec() {
        return CODEC;
    }

    public MintBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(STAGE, 3));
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
        return SHAPE;
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int stage = state.get(STAGE);
        if (stage < 3) {
            Biome biome = world.getBiome(pos).value();
            float temp = biome.getTemperature();
            int light = world.getLightLevel(pos.up());
            boolean isRaining = world.isRaining();
            if (temp >= 0.2f && temp <= 1.2f) {
                int probinvert = 10 * (isRaining ? 1 : 2) * (light >= 8 ? 1 : 2);
                if (random.nextInt(probinvert) == 0) {
                    world.setBlockState(pos, state.with(STAGE, stage + 1));
                }
            }
        }
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        int stage = state.get(STAGE);
        if (stack.isOf(Items.BONE_MEAL) && stage < 3) {
            if (world instanceof ServerWorld && world.getRandom().nextInt(3) == 0) {
                world.setBlockState(pos, state.with(STAGE, stage + 1));
            }
            world.playSound(player, pos, SoundEvents.ITEM_BONE_MEAL_USE, SoundCategory.BLOCKS);
            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX(), pos.getY() + 0.5, pos.getZ(), 5, 0.3, 0.5, 0.3, 0.0);
            }
            stack.decrement(1);
            return ItemActionResult.SUCCESS;
        } else if (stack.isOf(ModItems.MINT) && stage < 3) {
            world.setBlockState(pos, state.with(STAGE, stage + 1));
            if (!player.isCreative()) {stack.decrement(1);}
            world.playSound(player, pos, SoundEvents.BLOCK_PINK_PETALS_PLACE, SoundCategory.BLOCKS);
            return ItemActionResult.SUCCESS;
        } else if (stage > 0) {
            world.setBlockState(pos, state.with(STAGE, stage - 1));
            ItemStack itemStack = new ItemStack(ModItems.MINT);
            if (!player.getInventory().insertStack(itemStack)) {
                player.dropItem(itemStack, false);
            }
            world.playSound(player, pos, SoundEvents.BLOCK_PINK_PETALS_BREAK, SoundCategory.BLOCKS);
            return ItemActionResult.SUCCESS;
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos blockPos = pos.down();
        BlockState downstate = world.getBlockState(blockPos);
        return downstate.isIn(BlockTags.DIRT) || downstate.isOf(Blocks.FARMLAND);
    }

    @Override
    protected BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
      return !state.canPlaceAt(world, pos) ? Blocks.AIR.getDefaultState() : super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
    }
}