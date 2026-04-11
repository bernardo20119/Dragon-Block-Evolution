package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnLeftLarge extends BtnBase {
    public BtnLeftLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              0,  0,   // normal:  u=0,  v=0
              0, 15);  // pressed: u=0,  v=15
        }
}
