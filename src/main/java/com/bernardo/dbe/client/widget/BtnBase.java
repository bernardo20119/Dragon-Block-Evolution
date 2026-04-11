package com.bernardo.dbe.client.widget;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class BtnBase {

    protected int x, y;
    protected int width, height;
    protected int u, v;
    protected int pressedU, pressedV;
    protected boolean pressed = false;
    protected ResourceLocation texture;

    // textureWidth e textureHeight da spritesheet (256x256)
    private static final int TEX_SIZE = 256;

    public BtnBase(ResourceLocation texture,
                   int x, int y,
                   int width, int height,
                   int u, int v,
                   int pressedU, int pressedV) {
        this.texture  = texture;
        this.x        = x;
        this.y        = y;
        this.width    = width;
        this.height   = height;
        this.u        = u;
        this.v        = v;
        this.pressedU = pressedU;
        this.pressedV = pressedV;
    }

    public void press()   { this.pressed = true;  }
    public void release() { this.pressed = false; }
    public boolean isPressed() { return this.pressed; }

    public void render(GuiGraphics graphics) {
        int drawU = pressed ? pressedU : u;
        int drawV = pressed ? pressedV : v;
        // blit de 9 parâmetros: destX, destY, u, v, w, h, texW, texH
        graphics.blit(texture, x, y, drawU, drawV, width, height, TEX_SIZE, TEX_SIZE);
    }

    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= x && mouseX < x + width &&
               mouseY >= y && mouseY < y + height;
    }
}
