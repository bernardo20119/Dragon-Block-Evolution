package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnDownLarge extends BtnBase {
    public BtnDownLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              45,  0,  // normal:  u=45, v=0
              45, 15); // pressed: u=45, v=15
    }
}
