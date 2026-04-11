package com.bernardo.dbe.status;



public class SPI{
    private int baseSPI;
    private int currentSPI;
    private float multiplier = 1.0f;
    private int maxSPI = Integer.MAX_VALUE;

    public SPI(int baseSPI) {
        this.baseSPI = baseSPI;
        this.currentSPI = baseSPI;
    }

    public int getBaseSPI() {
        return baseSPI;
    }

    public int getCurrentSPI() {
        return currentSPI;
    }

    public void setBaseSPI(int baseSPI) {
        this.baseSPI = baseSPI;
        this.currentSPI = baseSPI;
    }

    public void modifySPI(int amount) {
        this.currentSPI += amount;
        clamp();
    }

    public int getFinalSPI() {
        return (int)(currentSPI * multiplier);
    }

    private void clamp() {
        currentSPI = Math.max(0, Math.min(currentSPI, maxSPI));
    }
    
}