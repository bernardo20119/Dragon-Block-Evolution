package com.bernardo.dbe.Race;

import com.bernardo.dbe.Race.power.Zenkai;

public class Races {
    public enum Race {
        Human,
        Sayajin,
        Namekuseijin,
        Arconsian,
        HalfSayajin,
    }

    public static final Zenkai SAYAJIN_ZENKAI = new Zenkai(3600, 5.0f, 168000, 0);
}
