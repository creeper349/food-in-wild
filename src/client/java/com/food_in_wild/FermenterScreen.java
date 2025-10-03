package com.food_in_wild;

import com.food_in_wild.block.screenhandlers.FermenterScreenHandler;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FermenterScreen extends HandledScreen<FermenterScreenHandler> {
    private static final Identifier TEXTURE = Identifier.of("food-in-wild:textures/gui/fermenter.png");
    private static final Identifier PROGRESS_TEXTURE = Identifier.ofVanilla("container/furnace/burn_progress");
    public FermenterScreen(FermenterScreenHandler handler, PlayerInventory inventory, Text title) {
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
        context.drawGuiTexture(PROGRESS_TEXTURE, 24, 16, 0, 0, this.x + 93, this.y + 40, progress, 16);
    }
}