package com.redfu.funis.client;

import com.redfu.funis.FunilMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class FunilScreen extends AbstractContainerScreen<FunilMenu> {
    public FunilScreen(FunilMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 133);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int x = leftPos, y = topPos;
        graphics.fill(x, y, x + imageWidth, y + imageHeight, 0xFFC6C6C6);
        graphics.fill(x, y, x + imageWidth, y + 1, 0xFFFFFFFF);
        graphics.fill(x, y, x + 1, y + imageHeight, 0xFFFFFFFF);
        graphics.fill(x, y + imageHeight - 1, x + imageWidth, y + imageHeight, 0xFF555555);
        graphics.fill(x + imageWidth - 1, y, x + imageWidth, y + imageHeight, 0xFF555555);
        for (int i = 0; i < 5; i++) slot(graphics, x + 44 + i * 18, y + 20);
        for (int row = 0; row < 4; row++)
            for (int col = 0; col < 9; col++)
                slot(graphics, x + 8 + col * 18, y + 51 + row * 18 + (row == 3 ? 4 : 0));
        super.extractContents(graphics, mouseX, mouseY, partialTick);
    }

    private void slot(GuiGraphicsExtractor graphics, int sx, int sy) {
        graphics.fill(sx - 1, sy - 1, sx + 17, sy + 17, 0xFF8B8B8B);
        graphics.fill(sx, sy, sx + 16, sy + 16, 0xFF373737);
    }
}
