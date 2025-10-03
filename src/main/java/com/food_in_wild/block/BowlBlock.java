package com.food_in_wild.block;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.blockentity.BowlBlockEntity;
import com.food_in_wild.block.blockentity.BowlBlockEntity.BowlRecipe;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class BowlBlock extends BlockWithEntity {
    public static final MapCodec<BowlBlock> CODEC = createCodec(BowlBlock::new);
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
    protected static final VoxelShape SHAPE;
    public MapCodec<BowlBlock> getCodec() {
        return CODEC;
    }

    public BowlBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(FACING, Direction.NORTH));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new BowlBlockEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return (BlockState)this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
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
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return (BlockState)state.with(FACING, rotation.rotate((Direction)state.get(FACING)));
    }

   @Override
    protected BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation((Direction)state.get(FACING)));
    }

    @Override
    public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        BlockEntity blockEntity = world.getBlockEntity(pos);
        if (blockEntity instanceof Inventory) {
            ItemScatterer.spawn(world, pos, (Inventory) blockEntity);
            world.updateComparators(pos, this);
        }
        super.onBreak(world, pos, state, player);
        return state;
    }

    @Override
    protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
        BowlBlockEntity bowlEntity = (BowlBlockEntity) world.getBlockEntity(pos);
        BowlRecipe recipe = BowlBlockEntity.BowlRecipe.match(bowlEntity);
        if (recipe != null && (stack.isOf(recipe.tool) || recipe.tool == null)) {
            bowlEntity.clear();
            Block resultBlock = recipe.result;
            world.setBlockState(pos, resultBlock.getDefaultState());
            if (recipe.dropItem != null) {
                world.spawnEntity(new ItemEntity(world, pos.getX(), pos.getY(), pos.getZ(), new ItemStack(recipe.dropItem)));
            }
            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.HAPPY_VILLAGER, pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5, 5, 0.1, 0.1, 0.1, 0.1);
            }
            bowlEntity.markDirty();
            return ItemActionResult.SUCCESS;
        } else {
            if (!stack.isEmpty()) {
                return bowlEntity.insertItem(stack, player);
            } else {
                return bowlEntity.extractItem(stack, player);
            }
        }
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        BowlBlockEntity be = (BowlBlockEntity)world.getBlockEntity(pos);
        int output = 0;
        for (int i = 0; i < be.size(); i++) {
            if (!be.getStack(i).isEmpty()) {
                output = Math.min(15, output + 5);
            }
        }
        return output;
    }

    static {
        VoxelShape base = VoxelShapes.cuboid(0.0, 0.0, 0.0, 1.0, 0.0625, 1.0);
        VoxelShape side1 = VoxelShapes.cuboid(0.0, 0.0625, 0.0, 0.0625, 0.1875, 1.0);
        VoxelShape side2 = VoxelShapes.cuboid(0.9375, 0.0625, 0.0, 1.0, 0.1875, 1.0);
        VoxelShape side3 = VoxelShapes.cuboid(0.0, 0.0625, 0.0, 1.0, 0.1875, 0.0625);
        VoxelShape side4 = VoxelShapes.cuboid(0.0, 0.0625, 0.9375, 1.0, 0.1875, 1.0);
        
        SHAPE = VoxelShapes.union(base, side1, side2, side3, side4);
    }
};