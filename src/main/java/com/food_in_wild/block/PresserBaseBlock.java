package com.food_in_wild.block;

import com.food_in_wild.item.BottledItem;
import com.food_in_wild.item.Ingredients;
import com.mojang.serialization.MapCodec;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.PistonHeadBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class PresserBaseBlock extends Block {
    public static final MapCodec<PresserBaseBlock> CODEC = createCodec(PresserBaseBlock::new);
    public static final IntProperty STAGE = IntProperty.of("stage", 0, 2);
    protected static final VoxelShape SHAPE;
    public MapCodec<PresserBaseBlock> getCodec() {
      return CODEC;
    }
    public PresserBaseBlock(Settings settings) {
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
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        switch ((int)state.get(STAGE)) {
            case 0:
                return 0;
            case 1:
                return 8;
            case 2:
                return 15;
            default:
                return 0;
        }
    }

    @Override
    public boolean hasRandomTicks(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int stage = state.get(STAGE);
        if (stage == 1) {
            BlockState above = world.getBlockState(pos.up());
            if (above.isOf(Blocks.ANVIL) || (above.isOf(Blocks.PISTON_HEAD) && above.get(PistonHeadBlock.FACING) == Direction.DOWN)) {
                world.setBlockState(pos, state.with(STAGE, 2));
                world.playSound(null, pos, SoundEvents.BLOCK_SLIME_BLOCK_PLACE, SoundCategory.BLOCKS);
            }
            }
        }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        int stage = state.get(STAGE);
        if (!world.isClient()) {
            if (world.getBlockState(pos.up()).isAir()) {
                ItemStack stack = player.getMainHandStack();
                if (stack.isOf(Ingredients.RAPESEED) && canInsertSeed(state)) {
                    world.setBlockState(pos, state.with(STAGE, 1));
                    if (!player.isCreative()) {
                        stack.decrement(1);
                    }
                    world.playSound(null, pos, SoundEvents.ENTITY_ITEM_FRAME_ADD_ITEM, SoundCategory.NEUTRAL);
                } else {
                    if (stack.isOf(Items.GLASS_BOTTLE) && canExtractOil(state)) {
                        world.setBlockState(pos, state.with(STAGE, 0));
                        world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.NEUTRAL);
                        stack.decrement(1);
                        ItemStack product = new ItemStack(BottledItem.OIL_BOTTLE);
                        if (!player.getInventory().insertStack(product)) {
                            player.dropItem(product, false);
                        }
                    } else {
                        if (stage == 1) {
                            world.setBlockState(pos, state.with(STAGE, 0));
                            world.playSound(null, pos, SoundEvents.ENTITY_ITEM_FRAME_REMOVE_ITEM, SoundCategory.NEUTRAL);
                            ItemStack seedStack = new ItemStack(Ingredients.RAPESEED);
                            if (!player.getInventory().insertStack(seedStack)) {
                                player.dropItem(seedStack, false);
                            }
                        }
                    }
                }
            }
        }
        return ActionResult.PASS;
    }

    public boolean canInsertSeed(BlockState state) {
        return (state.get(STAGE) == 0);
    }

    public boolean InsertSeed(World world, BlockPos pos, BlockState state) {
        if (canInsertSeed(state) && world.getBlockState(pos.up()).isAir()) {
            world.setBlockState(pos, state.with(STAGE, 1));
            world.playSound(null, pos, SoundEvents.ENTITY_ITEM_FRAME_ADD_ITEM, SoundCategory.NEUTRAL);
            return true;
        } else {
            return false;
        }
    }

    public boolean canExtractOil(BlockState state) {
        return (state.get(STAGE) == 2);
    }

    public boolean ExtractOil(World world, BlockPos pos, BlockState state) {
        if (canExtractOil(state) && world.getBlockState(pos.up()).isAir()) {
            world.setBlockState(pos, state.with(STAGE, 0));
            world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.NEUTRAL);
            return true;
        } else {
            return false;
        }
    }

    static {
        VoxelShape base = VoxelShapes.cuboid(0.0, 0.0, 0.0, 1.0, 0.875, 1.0);
        VoxelShape side1 = VoxelShapes.cuboid(0.0, 0.875, 0.0, 1.0, 1.0, 0.125);
        VoxelShape side2 = VoxelShapes.cuboid(0.0, 0.875, 0.875, 1.0, 1.0, 1.0);
        VoxelShape side3 = VoxelShapes.cuboid(0.0, 0.875, 0.125, 0.125, 1.0, 0.875);
        VoxelShape side4 = VoxelShapes.cuboid(0.875, 0.875, 0.125, 1.0, 1.0, 0.875);
        
        SHAPE = VoxelShapes.union(base, side1, side2, side3, side4);

        DispenserBlock.registerBehavior(Ingredients.RAPESEED, (pointer, stack) -> {
            World world = pointer.world();
            BlockPos targetPos = pointer.pos().offset(pointer.state().get(DispenserBlock.FACING));
            BlockState targetState = world.getBlockState(targetPos);
            if (targetState.getBlock() instanceof PresserBaseBlock block) {
                if (block.InsertSeed(world, targetPos, targetState)) {
                    stack.decrement(1);
                    world.playSound(null, targetPos, SoundEvents.ENTITY_ITEM_FRAME_ADD_ITEM, SoundCategory.BLOCKS);
                    return stack;
                }
            }
            return stack;
        });
        DispenserBlock.registerBehavior(Items.GLASS_BOTTLE, (pointer, stack) -> {
            World world = pointer.world();
            BlockPos targetPos = pointer.pos().offset(pointer.state().get(DispenserBlock.FACING));
            BlockState targetState = world.getBlockState(targetPos);
            if (targetState.getBlock() instanceof PresserBaseBlock block) {
                if (block.ExtractOil(world, targetPos, targetState)) {
                    ItemStack output = new ItemStack(BottledItem.OIL_BOTTLE);
                    if (stack.getCount() == 1) {
                        return output;
                    } else {
                        stack.decrement(1);
                        BlockEntity blockEntity = pointer.blockEntity();
                        if (blockEntity instanceof DispenserBlockEntity dispenserblockentity) {
                            ItemStack remainedstack = dispenserblockentity.addToFirstFreeSlot(output);
                            if (!remainedstack.isEmpty()) {
                                ItemEntity itemEntity = new ItemEntity(world, 
                                    targetPos.getX(), targetPos.getY(), targetPos.getZ(), 
                                    remainedstack);
                                world.spawnEntity(itemEntity);
                            }
                            world.playSound(null, targetPos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS);
                        }
                    }
                }
            }
            return stack;
        });
    }
}