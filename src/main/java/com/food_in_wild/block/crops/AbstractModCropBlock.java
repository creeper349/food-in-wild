package com.food_in_wild.block.crops;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CropBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;

public class AbstractModCropBlock extends CropBlock {
    public static final MapCodec<AbstractModCropBlock> CODEC = RecordCodecBuilder.mapCodec(
        instance -> instance.group(
            Block.createSettingsCodec(),
            Registries.ITEM.getCodec().fieldOf("seed_item").forGetter(block -> block.seedItem)
        ).apply(instance, AbstractModCropBlock::new)
    );
    private final Item seedItem;
    private static final VoxelShape[] AGE_TO_SHAPE =
        new VoxelShape[] {Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
        Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 16.0)};
    public MapCodec<? extends AbstractModCropBlock> getCodec() {
        return CODEC;
    }

    public AbstractModCropBlock(AbstractBlock.Settings settings, Item seedItem) {
        super(settings);
        this.seedItem = seedItem;
    }

    protected ItemConvertible getSeedsItem() {
        return this.seedItem;
    }

    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return AGE_TO_SHAPE[this.getAge(state)];
    }
}
