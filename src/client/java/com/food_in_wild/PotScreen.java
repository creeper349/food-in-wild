package com.food_in_wild;

import com.food_in_wild.block.screenhandlers.PotScreenHandler;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class PotScreen extends HandledScreen<PotScreenHandler> {
    private static final Identifier TEXTURE = Identifier.of("food-in-wild:textures/gui/pot.png");
    private static final Identifier WATER_TEXTURE = Identifier.of("food-in-wild:water_bar");
    private static final Identifier PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/burn_progress");
    public PotScreen(PotScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        titleX = (backgroundWidth - textRenderer.getWidth(title)) / 2;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }

    @Override
    protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
        context.drawTexture(TEXTURE, x, y, 0, 0, backgroundWidth, backgroundHeight);
        int progress = handler.getScaledProgress();
        context.drawGuiTexture(PROGRESS_TEXTURE, 24, 16, 0, 0, this.x + 124, this.y + 24, progress, 16);
        int w1 = (int)(57 * handler.blockEntity.rawWaterPercent / 100);
        int w2 = (int)(57 * handler.blockEntity.purifiedWaterPercent / 100);
        context.drawGuiTexture(WATER_TEXTURE, 16, 64, 0, 0, this.x + 10, this.y + 67 - w1, 8, w1);
        context.drawGuiTexture(WATER_TEXTURE, 16, 64, 8, 0, this.x + 25, this.y + 67 - w2, 8, w2);
    }
}