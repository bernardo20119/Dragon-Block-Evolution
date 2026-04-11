package com.bernardo.dbe.status;



public class WILL{
    private int baseWILL;
    private int currentWILL;
    private float multiplier = 1.0f;
    private int maxWILL = Integer.MAX_VALUE;

    public WILL(int baseWILL) {
        this.baseWILL = baseWILL;
        this.currentWILL = baseWILL;
    }

    public int getBaseWILL() {
        return baseWILL;
    }

    public int getCurrentWILL() {
        return currentWILL;
    }

    public void setBaseWILL(int baseWILL) {
        this.baseWILL = baseWILL;
        this.currentWILL = baseWILL;
    }

    public void modifyWILL(int amount) {
        this.currentWILL += amount;
        clamp();
    }

    public int getFinalWILL() {
        return (int)(currentWILL * multiplier);
    }

    private void clamp() {
        currentWILL = Math.max(0, Math.min(currentWILL, maxWILL));
    }
    
}