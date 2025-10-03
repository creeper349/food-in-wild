package com.food_in_wild.block.template;

import java.util.List;

import com.food_in_wild.block.ModBlocks;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.MapColor;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public class SaladLikeBlocks extends Block {
    protected static final VoxelShape SHAPE;
    private List<StatusEffectInstance> effects;
    private int nutrition;
    private float saturation;
    public SaladLikeBlocks(Settings settings, List<StatusEffectInstance> effects, int nutrition, float saturation) {
        super(settings.mapColor(MapColor.OAK_TAN).strength(0.3f).sounds(BlockSoundGroup.WOOD).nonOpaque().pistonBehavior(PistonBehavior.DESTROY));
        this.effects = effects;
        this.nutrition = nutrition;
        this.saturation = saturation;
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
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (player.canConsume(false)) {
            player.getHungerManager().add(nutrition, saturation);
            for (StatusEffectInstance effect : effects) {
                player.addStatusEffect(new StatusEffectInstance(effect));
            }
            world.playSound(player, pos, SoundEvents.ENTITY_GENERIC_EAT, SoundCategory.PLAYERS);
            world.setBlockState(pos, ModBlocks.BOWL_BLOCK.getDefaultState());
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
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
