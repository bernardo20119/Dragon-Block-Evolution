package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnRightLarge extends BtnBase {
    public BtnRightLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              15,  0,  // normal:  u=15, v=0
              15, 15); // pressed: u=15, v=15
        }
}
