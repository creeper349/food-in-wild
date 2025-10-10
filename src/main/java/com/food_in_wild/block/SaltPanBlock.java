package com.food_in_wild.block;

import com.food_in_wild.item.Ingredients;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.ItemEntity;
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
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;

public class SaltPanBlock extends Block {
    public static final MapCodec<SaltPanBlock> CODEC = createCodec(SaltPanBlock::new);
    public static final IntProperty STAGE = IntProperty.of("stage", 0, 3);
    protected static final VoxelShape SHAPE;
    public MapCodec<SaltPanBlock> getCodec() {
      return CODEC;
    }
    public SaltPanBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(STAGE, 0));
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
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int stage = state.get(STAGE);
        if (stage > 0 && stage < 3) {
            Biome biome = world.getBiome(pos).value();
            float temperature = biome.getTemperature();
            if (random.nextInt((int)(25 - 10 * temperature)) == 0) {
                world.setBlockState(pos, state.with(STAGE, stage + 1));
                world.playSound(null, pos, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS);
                world.spawnParticles(ParticleTypes.SMOKE, 
                pos.getX(), pos.getY() + 1.0, pos.getZ(), 8,
                0.3, 1.0, 0.3, 0.0);
            }
        }
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        int stage = state.get(STAGE);
        if (player.getStackInHand(hand).isOf(Items.WATER_BUCKET) && stage == 0) {
            world.setBlockState(pos, state.with(STAGE, 1));
            if (!player.isCreative()) {
                player.setStackInHand(hand, Items.BUCKET.getDefaultStack());
            }
            world.playSound(null, pos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS);
            return ItemActionResult.SUCCESS;
        } else {
            if (stage == 3) {
                world.setBlockState(pos, state.with(STAGE, 0));
                ItemStack drop = new ItemStack(Ingredients.SALT);
                ItemEntity entity = new ItemEntity(world, 
                    pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                    drop);
                world.spawnEntity(entity);
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_FRAME_REMOVE_ITEM, SoundCategory.BLOCKS);
                return ItemActionResult.SUCCESS;
            }
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    static {
        VoxelShape base = VoxelShapes.cuboid(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        VoxelShape side1 = VoxelShapes.cuboid(0.0, 0.0625, 0.0, 0.0625, 0.1875, 1.0);
        VoxelShape side2 = VoxelShapes.cuboid(0.9375, 0.0625, 0.0, 1.0, 0.1875, 1.0);
        VoxelShape side3 = VoxelShapes.cuboid(0.0, 0.0625, 0.0, 1.0, 0.1875, 0.0625);
        VoxelShape side4 = VoxelShapes.cuboid(0.0, 0.0625, 0.9375, 1.0, 0.1875, 1.0);
        
        SHAPE = VoxelShapes.union(base, side1, side2, side3, side4);
    }
}