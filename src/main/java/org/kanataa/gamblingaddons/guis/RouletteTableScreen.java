package org.kanataa.gamblingaddons.guis;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.kanataa.gamblingaddons.GamblingAddons;

// standard 2 pixel gap
// 12x17 number betting
// 12x18 number betting middle
// 17x27 left size large buttons
// 12x17 right side buttons
// 54x17 bottom large buttons
// 26x17 bottom bottom buttons

public class RouletteTableScreen extends AbstractContainerScreen<RouletteTableMenu> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(GamblingAddons.MOD_ID, "textures/guis/roulette_table_ui.png");

    public RouletteTableScreen(RouletteTableMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);

        this.imageWidth = 205;
        this.imageHeight = 189;
    }

    @Override
    protected void init() {
        super.init();

        // bye bye Inventory text and the name of the menu on the GUI
        this.inventoryLabelY = 10000;
        this.titleLabelY = 10000;
    }

    @Override
    protected void renderBg(GuiGraphics pGuiGraphics, float pPartialTick, int pMouseX, int pMouseY) {
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
        RenderSystem.setShaderTexture(0, TEXTURE);
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        pGuiGraphics.blit(TEXTURE, x, y, 0,0, 205, 189);
    }

    @Override
    public void render(GuiGraphics pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        renderBackground(pGuiGraphics);
        super.render(pGuiGraphics, pMouseX, pMouseY, pPartialTick);
        renderTooltip(pGuiGraphics, pMouseX, pMouseY);
    }
}
