package com.bernardo.dbe.status;



public class STR{
    private int baseSTR;
    private int currentSTR;
    private float multiplier = 1.0f;
    private int maxSTR = Integer.MAX_VALUE;

    public STR(int baseSTR) {
        this.baseSTR = baseSTR;
        this.currentSTR = baseSTR;
    }

    public int getBaseSTR() {
        return baseSTR;
    }

    public int getcurrentSTR() {
        return currentSTR;
    }

    public void setBaseSTR(int baseSTR) {
        this.baseSTR = baseSTR;
        this.currentSTR = baseSTR;
    }

    public void modifySTR(int amount) {
        this.currentSTR += amount;
        clamp();
    }

    public int getFinalSTR() {
        return (int)(currentSTR * multiplier);
    }

    private void clamp() {
        currentSTR = Math.max(0, Math.min(currentSTR, maxSTR));
    }
    
}