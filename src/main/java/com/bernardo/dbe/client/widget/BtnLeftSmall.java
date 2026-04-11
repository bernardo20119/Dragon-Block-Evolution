package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnLeftSmall extends BtnBase {
    public BtnLeftSmall(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              10, 10,
               0, 55,  // normal:  u=0,  v=55
               0, 65); // pressed: u=0,  v=65
    }
}
