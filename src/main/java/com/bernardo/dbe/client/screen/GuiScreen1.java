package com.bernardo.dbe.client.screen;

import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.gui.screens.Screen;


public class GuiScreen1 extends Screen {
    private static final ResourceLocation Gui = ResourceLocation.fromNamespaceAndPath("dragonblockevolution", "textures/gui/gui.png");
    private static final int TextureWidth = 256;
    private static final int TextureHeight = 256;
    private final int  Gui_Width = 256;
    private final int Gui_Height = 159;

    public GuiScreen1() {
        super(Component.literal("GuiScreen1"));
    }

    @Override
    public void render(GuiGraphics graphics,
         int mouseX, int mouseY, float partialTicks) {
        this.render(graphics, mouseX, mouseY, partialTicks);
        int x = (this.width - Gui_Width) / 2;
        int y = (this.height - Gui_Height) / 2;
        graphics.blit(Gui, x, y, 0, 0, Gui_Width, Gui_Height);
    }

}