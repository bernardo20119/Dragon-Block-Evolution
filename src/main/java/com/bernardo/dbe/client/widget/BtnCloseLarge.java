package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnCloseLarge extends BtnBase {
    public BtnCloseLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              60,  0,  // normal:  u=60, v=0
              60, 15); // pressed: u=60, v=15
    }
}
