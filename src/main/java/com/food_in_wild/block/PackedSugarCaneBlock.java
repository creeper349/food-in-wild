package com.food_in_wild.block;

import com.mojang.serialization.MapCodec;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.entity.Entity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.world.World;

public class PackedSugarCaneBlock extends PillarBlock {
    public static final MapCodec<PackedSugarCaneBlock> CODEC = createCodec(PackedSugarCaneBlock::new);
    public MapCodec<PackedSugarCaneBlock> getCodec() {
        return CODEC;
    }

    public PackedSugarCaneBlock(AbstractBlock.Settings settings) {
        super(settings.strength(0.5f).sounds(BlockSoundGroup.GRASS));
        this.setDefaultState((BlockState)((BlockState)this.stateManager.getDefaultState()).with(AXIS, Axis.Y));
    }

    public void onLandedUpon(World world, BlockState state, BlockPos pos, Entity entity, float fallDistance) {
        entity.handleFallDamage(fallDistance, 0.2F, world.getDamageSources().fall());
    }
}
