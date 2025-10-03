package com.food_in_wild.block;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.blockentity.MortarBlockEntity;
import com.food_in_wild.item.ModItems;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class MortarBlock extends BlockWithEntity {
    protected static final VoxelShape SHAPE;
    public static final MapCodec<MortarBlock> CODEC = createCodec(MortarBlock::new);
    public MapCodec<MortarBlock> getCodec() {
      return CODEC;
    }

    public MortarBlock(Settings settings) {
        super(settings.strength(1.0f).requiresTool().pistonBehavior(PistonBehavior.BLOCK));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new MortarBlockEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        MortarBlockEntity be = (MortarBlockEntity)world.getBlockEntity(pos);
        ItemStack stack = player.getMainHandStack();
        if (!stack.isEmpty()) {
            if (be.isEmpty()) {
                ItemStack singlestack = stack.copy();
                singlestack.setCount(1);
                be.setStack(0, singlestack);
                world.playSound(player, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.ENTITY_ITEM_FRAME_ADD_ITEM, SoundCategory.BLOCKS);
                if (!player.isCreative()) {
                    stack.decrement(1);
                }
                return ActionResult.SUCCESS;
            }
            if (stack.isOf(ModItems.PESTLE)) {
                if (be.grinding(be)) {
                    stack.damage(1, player, EquipmentSlot.MAINHAND);
                    world.playSound(player, pos, SoundEvents.BLOCK_STONE_HIT, SoundCategory.BLOCKS);
                    return ActionResult.SUCCESS;
                }
                return ActionResult.PASS;
            }
        } else {
            ItemStack bestack = be.getStack(0).copy();
            if (!player.getInventory().insertStack(bestack)) {
                player.dropItem(bestack, false);
            }
            be.setStack(0, ItemStack.EMPTY);
            world.playSound(player, pos, SoundEvents.ENTITY_ITEM_FRAME_REMOVE_ITEM, SoundCategory.BLOCKS);
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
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
        if (((MortarBlockEntity)world.getBlockEntity(pos)).isEmpty()) {
            return 0;
        } else {
            return 15;
        }
    }

    static {
        VoxelShape base = VoxelShapes.cuboid(0.25, 0.0, 0.25, 0.75, 0.0625, 0.75);
        VoxelShape side1 = VoxelShapes.cuboid(0.25, 0.0625, 0.25, 0.375, 0.3125, 0.75);
        VoxelShape side2 = VoxelShapes.cuboid(0.625, 0.0625, 0.25, 0.75, 0.3125, 0.75);
        VoxelShape side3 = VoxelShapes.cuboid(0.375, 0.0625, 0.25, 0.625, 0.3125, 0.375);
        VoxelShape side4 = VoxelShapes.cuboid(0.375, 0.0625, 0.625, 0.625, 0.3125, 0.75);
        
        SHAPE = VoxelShapes.union(base, side1, side2, side3, side4);
    }
}