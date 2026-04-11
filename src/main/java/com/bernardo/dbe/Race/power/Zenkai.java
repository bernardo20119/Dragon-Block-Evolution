package com.bernardo.dbe.Race.power;

import com.bernardo.dbe.status.*;

public class Zenkai {
    private int ZenkaiTime;
    private float ZenkaiMultiplier;
    private boolean isActive;
    private int cooldownTime;
    private int cooldownRemaining;
    private int percentage;

    public Zenkai(int zenkaiTime, float zenkaiMultiplier, int cooldownTime, int cooldownRemaining) {
        this.ZenkaiTime        = zenkaiTime;
        this.ZenkaiMultiplier  = zenkaiMultiplier;
        this.cooldownTime      = cooldownTime;
        this.cooldownRemaining = cooldownRemaining;
        this.isActive          = false;
    }

    private int getCurrentCon() { return 0; }

    public void ZenkaiActivate() {
        if (getCurrentCon() <= 20 * percentage / 100) {
            isActive = true;
        } else if (getCurrentCon() >= 21 * percentage / 100) {
            isActive = false;
        }
    }

    public void applyZenkaiMultiplier(StatsImpl stats) {
        if (isActive) {
            stats.setSTR((int)(stats.getSTR() * ZenkaiMultiplier));
            stats.setDEX((int)(stats.getDEX() * ZenkaiMultiplier));
            stats.setWILL((int)(stats.getWILL() * ZenkaiMultiplier));
            stats.setSPI((int)(stats.getSPI() * ZenkaiMultiplier));
        }
    }

    public void saveZenkaiState(StatsImpl stats) {
        stats.setSTR((int)(stats.getSTR()));
        stats.setDEX((int)(stats.getDEX()));
        stats.setWILL((int)(stats.getWILL()));
    }

    public void applyZenkaiRemainingCooldown() {
        if (isActive) {
            cooldownRemaining = cooldownTime;
            isActive = false;
        } else if (cooldownRemaining > 0) {
            cooldownRemaining -= 1;
        }
    }

    public void applyZenkaiTime() {
        if (isActive) {
            ZenkaiTime -= 1;
        } else if (ZenkaiTime == 0) {
            isActive = false;
        }
    }
}
