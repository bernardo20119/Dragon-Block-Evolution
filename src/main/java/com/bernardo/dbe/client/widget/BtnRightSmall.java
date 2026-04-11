package com.bernardo.dbe.client.widget;

import net.minecraft.resources.ResourceLocation;

public class BtnRightSmall extends BtnBase {
    public BtnRightSmall(ResourceLocation texture, int x, int y) {
        super(texture, x, y,
              10, 10,
              10, 55,  // normal:  u=10, v=55
              10, 65); // pressed: u=10, v=65
    }
}
