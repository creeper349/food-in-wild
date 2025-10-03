package com.food_in_wild;

import com.food_in_wild.block.StoveBlock;
import com.food_in_wild.block.blockentity.StoveBlockEntity;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

public class StoveBlockEntityRenderer implements BlockEntityRenderer<StoveBlockEntity> {
    public StoveBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

    @Override
    public void render(StoveBlockEntity be, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        Direction facing = be.getCachedState().get(StoveBlock.FACING);
        float rotation = switch (facing) {
                case NORTH -> 0f;
                case SOUTH -> 180f;
                case WEST  -> 90f;
                case EAST  -> -90f;
                default -> 0f;
        };
        for (int i = 0; i < be.size(); i++) {
            ItemStack stack = be.getStack(i);
            if (!stack.isEmpty()) {
                matrices.push();
                switch (facing) {
                    case NORTH, SOUTH:
                        matrices.translate(0.1 + 0.8 / 6 + 0.8 / 3 * i, 1.0, 0.5);
                        break;
                    case WEST, EAST:
                        matrices.translate(0.5, 1.0, 0.1 + 0.8 / 6 + 0.8 / 3 * i);
                        break;
                    default:
                        break;
                }
                matrices.scale(0.8f, 0.8f, 0.8f);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-45.0f));
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
                int itemlight = WorldRenderer.getLightmapCoordinates(be.getWorld(), be.getPos().up());
                MinecraftClient.getInstance().getItemRenderer().renderItem(stack, ModelTransformationMode.GROUND, itemlight, overlay, matrices, vertexConsumers, be.getWorld(), 0);
                matrices.pop();
            }
        }
    }
}
