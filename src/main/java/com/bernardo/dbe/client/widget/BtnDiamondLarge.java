package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnDiamondLarge extends BtnBase {
    public BtnDiamondLarge(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              15, 15,
              75,  0,  // normal:  u=75, v=0
              75, 15); // pressed: u=75, v=15
    }
}
