package com.food_in_wild;

import java.util.Set;

import org.joml.Matrix4f;

import com.food_in_wild.block.StoveBlock;
import com.food_in_wild.block.blockentity.BowlBlockEntity;
import com.food_in_wild.block.blockentity.PseudoFluidType;
import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;

public class BowlBlockEntityRenderer implements BlockEntityRenderer<BowlBlockEntity> {
    public BowlBlockEntityRenderer(BlockEntityRendererFactory.Context ctx) {}

    @Override
    public void render(BowlBlockEntity be, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        Direction facing = be.getCachedState().get(StoveBlock.FACING);
        float rotation = switch (facing) {
                case NORTH -> 0f;
                case SOUTH -> 180f;
                case WEST  -> 90f;
                case EAST  -> -90f;
                default -> 0f;
        };
        Set<PseudoFluidType> fluidTypes = be.getFluidTypes();
        System.out.println(fluidTypes);
        if (!fluidTypes.isEmpty()) {
            matrices.push();
            int n = fluidTypes.size();
            float alphaPer = 1.0f / n;
            MatrixStack.Entry entry = matrices.peek();
            Matrix4f posMat = entry.getPositionMatrix();
            for (PseudoFluidType fluid : fluidTypes) {
                Identifier idTexture = fluid.getTextureID();
                try {
                    Resource resource = MinecraftClient.getInstance().getResourceManager().getResourceOrThrow(idTexture);
                    NativeImage img = NativeImage.read(resource.getInputStream());
                    int texWidth = img.getWidth();
                    int texHeight = img.getHeight();
                    NativeImageBackedTexture texObj = new NativeImageBackedTexture(img);
                    MinecraftClient.getInstance().getTextureManager().registerTexture(idTexture, texObj);
                    RenderSystem.setShaderTexture(0, idTexture);
                    VertexConsumer buffer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucent(idTexture));
                    float u0 = 0.0f;
                    float v0 = 0.0f;
                    float u1 = 16f / texWidth;
                    float v1 = 16f / texHeight;
                    float minX = (float)1/16;
                    float maxX = (float)15/16;
                    float minZ = (float)1/16;
                    float maxZ = (float)15/16;
                    float topY = 0.11f;
                    float nx = 0.0f, ny = 1.0f, nz = 0.0f;
                    int r = 255, g = 255, b = 255;
                    float a = alphaPer;
                    buffer.vertex(posMat, minX, topY, minZ).color(r, g, b, (int)(255 * a)).texture(u0,v0).overlay(overlay).light(light).normal(entry, nx, ny, nz);
                    buffer.vertex(posMat, maxX, topY, minZ).color(r, g, b, (int)(255 * a)).texture(u1,v0).overlay(overlay).light(light).normal(entry, nx, ny, nz);
                    buffer.vertex(posMat, maxX, topY, maxZ).color(r, g, b, (int)(255 * a)).texture(u1,v1).overlay(overlay).light(light).normal(entry, nx, ny, nz);
                    buffer.vertex(posMat, minX, topY, maxZ).color(r, g, b, (int)(255 * a)).texture(u0,v1).overlay(overlay).light(light).normal(entry, nx, ny, nz);
                } catch (java.io.FileNotFoundException e) {
                    FoodInWild.LOGGER.error("Could not find texture: " + idTexture.toString());
                } catch (java.io.IOException e) {
                    FoodInWild.LOGGER.error("Error loading texture: " + idTexture.toString());
                }
            }
            matrices.pop();
        }
        for (int i = 0; i < be.size(); i++) {
            ItemStack stack = be.getStack(i);
            if (!stack.isEmpty()) {
                matrices.push();
                matrices.translate(0.5, 0.1 + i * 0.02, 0.5);
                matrices.scale(1.2f, 1.2f, 1.2f);
                matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(rotation));
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
                MinecraftClient.getInstance().getItemRenderer().renderItem(stack, ModelTransformationMode.GROUND, light, overlay, matrices, vertexConsumers, be.getWorld(), 0);
                matrices.pop();
            }
        }
    }
}
