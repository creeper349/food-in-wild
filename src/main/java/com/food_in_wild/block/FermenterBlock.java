package com.food_in_wild.block;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.blockentity.FermenterBlockEntity;
import com.food_in_wild.block.blockentity.ModBlockEntities;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class FermenterBlock extends BlockWithEntity {
    protected static final VoxelShape SHAPE;
    public static final MapCodec<FermenterBlock> CODEC = createCodec(FermenterBlock::new);
    public MapCodec<FermenterBlock> getCodec() {
      return CODEC;
    }

    public FermenterBlock(Settings settings) {
        super(settings);
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new FermenterBlockEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.isClient) {
            return ActionResult.SUCCESS;
        }
        NamedScreenHandlerFactory factory = state.createScreenHandlerFactory(world, pos);
        if (factory != null) {
            player.openHandledScreen(factory);
            return ActionResult.CONSUME;
        }
        return ActionResult.SUCCESS;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, 
            BlockEntityType<T> type) {
        return validateTicker(type, ModBlockEntities.FERMENTER, FermenterBlockEntity::tick);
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
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        return ScreenHandler.calculateComparatorOutput(world.getBlockEntity(pos));
    }

    static {
        VoxelShape core = VoxelShapes.cuboid(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
        VoxelShape side1 = VoxelShapes.cuboid(0.0, 0.0, 0.125, 0.125, 1.0, 0.875);
        VoxelShape side2 = VoxelShapes.cuboid(0.125, 0.0, 0.0, 0.875, 1.0, 0.125);
        VoxelShape side3 = VoxelShapes.cuboid(0.125, 0.0, 0.875, 0.875, 1.0, 1.0);
        VoxelShape side4 = VoxelShapes.cuboid(0.875, 0.0, 0.125, 1.0, 1.0, 0.875);
        
        SHAPE = VoxelShapes.union(core, side1, side2, side3, side4);
    }
}