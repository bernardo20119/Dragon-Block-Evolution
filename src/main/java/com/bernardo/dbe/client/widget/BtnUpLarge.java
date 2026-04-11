package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnUpLarge extends BtnBase {
    public BtnUpLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              30,  0,  // normal:  u=30, v=0
              30, 15); // pressed: u=30, v=15
    }
}
