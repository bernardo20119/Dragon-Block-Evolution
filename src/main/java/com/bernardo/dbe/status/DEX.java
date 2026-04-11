package com.bernardo.dbe.status;



public class DEX{
    private int baseDEX;
    private int currentDEX;
    private float multiplier = 1.0f;
    private int maxDEX = Integer.MAX_VALUE;

    public DEX(int baseDEX) {
        this.baseDEX = baseDEX;
        this.currentDEX = baseDEX;
    }

    public int getBaseDEX() {
        return baseDEX;
    }

    public int getCurrentDEX() {
        return currentDEX;
    }

    public void setBaseDEX(int baseDEX) {
        this.baseDEX = baseDEX;
        this.currentDEX = baseDEX;
    }

    public void modifyDEX(int amount) {
        this.currentDEX += amount;
        clamp();
    }

    public int getFinalDEX() {
        return (int)(currentDEX * multiplier);
    }

    private void clamp() {
        currentDEX = Math.max(0, Math.min(currentDEX, maxDEX));
    }
    
}