package com.bernardo.dbe.status;

public class MND {
    private int baseMND;
    private int currentMND;
    private float multiplier = 1.0f;
    private int maxMND = Integer.MAX_VALUE;

    public MND(int baseMND) {
        this.baseMND = baseMND;
        this.currentMND = baseMND;
    }

    public int getBaseMND() {
        return baseMND;
    }

    public int getCurrentMND() {
        return currentMND;
    }

    public void setBaseMND(int baseMND) {
        this.baseMND = baseMND;
        this.currentMND = baseMND;
    }

    public void modifyMND(int amount) {
        this.currentMND += amount;
        clamp();
    }

    public int getFinalMND() {
        return (int)(currentMND * multiplier);
    }

    private void clamp() {
        currentMND = Math.max(0, Math.min(currentMND, maxMND));
    }
}