package com.food_in_wild.block;

import java.util.List;

import org.jetbrains.annotations.Nullable;

import com.food_in_wild.block.blockentity.ModBlockEntities;
import com.food_in_wild.block.blockentity.StoveBlockEntity;
import com.food_in_wild.item.BarbecueItem;
import com.food_in_wild.item.BottledItem;
import com.food_in_wild.item.Ingredients;
import com.food_in_wild.item.nbt.BarbecueComponent;
import com.mojang.serialization.MapCodec;

import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.HorizontalFacingBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class StoveBlock extends BlockWithEntity {
    public static final MapCodec<StoveBlock> CODEC = createCodec(StoveBlock::new);
    public static final BooleanProperty LIT = BooleanProperty.of("lit");
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;
    public static final List<Item> STOVE_INTERACABLE = List.of(Ingredients.CHILI_PEPPER_POWDER, Ingredients.SALT, BottledItem.OIL_BOTTLE);
    public MapCodec<StoveBlock> getCodec() {
        return CODEC;
    }

    public StoveBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.getStateManager().getDefaultState().with(LIT, false).with(FACING, Direction.NORTH));
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new StoveBlockEntity(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{FACING, LIT});
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, 
            BlockEntityType<T> type) {
        return validateTicker(type, ModBlockEntities.STOVE, StoveBlockEntity::tick);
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
        if (!stack.isEmpty()) {
            StoveBlockEntity be = (StoveBlockEntity)world.getBlockEntity(pos);
            Integer burnTime = FuelRegistry.INSTANCE.get(stack.getItem());
            if (burnTime != null && hit.getSide() == state.get(FACING)) {
                if (!this.isLit(state)) {world.setBlockState(pos, state.with(LIT, true));}
                be.appendBurningTime(burnTime * 5);
                if (!player.isCreative()) {
                    Item remainder = stack.getItem().getRecipeRemainder();
                    stack.decrement(1);
                    if (remainder != null) {
                        player.giveItemStack(new ItemStack(remainder));
                    }
                }
                return ItemActionResult.SUCCESS;
            }
            if (stack.getItem() instanceof BarbecueItem barbecueItem) {
                Integer emptySlot = null;
                for (int i = 0; i < be.size(); i++) {
                    if (be.getStack(i).isEmpty()) {
                        emptySlot = i;
                        break;
                    }
                }
                if (emptySlot != null) {
                    ItemStack newstack = stack.copy();
                    newstack.setCount(1);
                    be.setStack(emptySlot, newstack);
                    be.nextStageCountdown[emptySlot] = barbecueItem.getMaxCookTime() / 4;
                    if (!player.isCreative()) {
                        stack.decrement(1);
                    }
                    be.markDirty();
                    return ItemActionResult.SUCCESS;
                }
            }
            if (STOVE_INTERACABLE.contains(stack.getItem()) && !be.isEmpty() && hit.getSide() == Direction.UP) {
                for (int i = 0; i < be.size(); i++) {
                    ItemStack newstack = be.getStack(i);
                    if (!newstack.isEmpty()) {
                        BarbecueComponent oldComponent = BarbecueItem.getComponent(newstack);
                        BarbecueComponent newComponent = null;
                        switch (STOVE_INTERACABLE.indexOf(stack.getItem())) {
                            case 0:
                                newComponent = new BarbecueComponent(oldComponent.cookStage(), oldComponent.salted(), true, oldComponent.oiled());
                                break;
                            case 1:
                                newComponent = new BarbecueComponent(oldComponent.cookStage(), true, oldComponent.chili(), oldComponent.oiled());
                                break;
                            case 2:
                                newComponent = new BarbecueComponent(oldComponent.cookStage(), oldComponent.salted(), oldComponent.chili(), true);
                                break;
                            default:
                                break;
                        }
                        BarbecueItem.setComponent(newstack, newComponent);
                    }
                }
                if (stack.getItem() == BottledItem.OIL_BOTTLE) {player.giveItemStack(new ItemStack(Items.GLASS_BOTTLE));}
                if (!player.isCreative()) {stack.decrement(1);};
                be.markDirty();
                return ItemActionResult.SUCCESS;
            }
            return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (hit.getSide() == Direction.UP) {
            StoveBlockEntity be = (StoveBlockEntity)world.getBlockEntity(pos);
            if (!be.isEmpty()) {
                for (int i = 2; i >= 0; i--) {
                    if (!be.getStack(i).isEmpty()) {
                        ItemStack extract = be.removeStack(i);
                        ItemEntity itemEntity = new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, extract);
                        world.spawnEntity(itemEntity);
                        be.markDirty();
                        return ItemActionResult.SUCCESS;
                    }
                }
            }
        }
        return ItemActionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    public boolean isLit(BlockState state) {
        return state.get(LIT);
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        StoveBlockEntity be = (StoveBlockEntity)world.getBlockEntity(pos);
        int output = 0;
        for (int i = 0; i < be.size(); i++) {
            if (!be.getStack(i).isEmpty()) {
                output += 5;
            }
        }
        return output;
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        if (!entity.bypassesSteppingEffects() && entity instanceof LivingEntity && state.get(LIT)) {
           entity.damage(world.getDamageSources().hotFloor(), 1.0F);
        }

        super.onSteppedOn(world, pos, state, entity);
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if ((Boolean)state.get(LIT)) {
            if (random.nextInt(10) == 0) {
                world.playSound((double)pos.getX() + 0.5, (double)pos.getY() + 0.5, (double)pos.getZ() + 0.5, SoundEvents.BLOCK_FIRE_AMBIENT, SoundCategory.BLOCKS, 0.5F + random.nextFloat(), random.nextFloat() * 0.7F + 0.6F, false);
                for(int i = 0; i < random.nextInt(3) + 1; i++) {
                    world.addParticle(ParticleTypes.SMOKE, (double)pos.getX() + 0.5, (double)pos.getY() + 0.5, (double)pos.getZ() + 0.5, 0.0, 0.0, 0.0);
                }
            }
        }
    }
}