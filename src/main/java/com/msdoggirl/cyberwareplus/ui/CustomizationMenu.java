package com.msdoggirl.cyberwareplus.ui;

import com.msdoggirl.cyberwareplus.CyberwareSkinSwapper;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CustomizationMenu extends Screen {

    public CustomizationMenu() {
        super(Component.literal("Customize Cyberware"));
    }

    @Override
    protected void init() {
        int buttonWidth = 200;
        int x = (this.width - buttonWidth) / 2;
        int y = this.height / 2 - 40;

        for (CyberwareSkinSwapper.TextureOption option : CyberwareSkinSwapper.getTextureOptions()) {
            this.addRenderableWidget(Button.builder(Component.literal(option.displayName()), button -> applyTexture(option.textureName()))
                    .bounds(x, y, buttonWidth, 20)
                    .build());
            y += 24;
        }

        this.addRenderableWidget(Button.builder(Component.literal("Customize Glow Colors"), button -> openGlowPicker())
                .bounds(x, y + 8, buttonWidth, 20)
                .build());
    }

    private void applyTexture(String textureName) {
        CyberwareSkinSwapper.setActiveTexture(textureName);
        CyberwareSkinSwapper.reapplyLocalVisualState();
    }

    private void openGlowPicker() {
        CyberwareSkinSwapper.openGlowCustomization();
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(guiGraphics);
        guiGraphics.drawCenteredString(this.font, this.title, this.width / 2, this.height / 2 - 65, 0xFFFFFF);
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }
}
