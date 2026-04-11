package com.bernardo.dbe.status;

public class CON {
    private int baseCON;
    private int currentCON;
    private float multiplier = 1.0f;
    private int maxCON = Integer.MAX_VALUE;

    public CON(int baseCON) {
        this.baseCON = baseCON;
        this.currentCON = baseCON;
    }

    public int getBaseCON() {
        return baseCON;
    }

    public int getCurrentCON() {
        return currentCON;
    }

    public void setBaseCON(int baseCON) {
        this.baseCON = baseCON;
        this.currentCON = baseCON;
    }

    public void modifyCON(int amount) {
        this.currentCON += amount;
        clamp();
    }

    public int getFinalCON() {
        return (int)(currentCON * multiplier);
    }

    private void clamp() {
        currentCON = Math.max(0, Math.min(currentCON, maxCON));
    }
}