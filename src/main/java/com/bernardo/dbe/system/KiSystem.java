package com.bernardo.dbe.system;



public class KiSystem {

    private float currentKi;
    private float maxKi;
    private float kiRegenRate;
    private boolean kiControlActive = false;


    public KiSystem() {
        this.currentKi = 100.0f;
        this.maxKi = 100.0f;
        this.kiRegenRate = 1.0f;
    }
    public float getCurrentKi() {
        return this.currentKi;
    }
    public float getMaxKi() {
        return this.maxKi;
    }
    public float getKiRegenRate() {
        return this.kiRegenRate;
    }
    public void setCurrentKi(float currentki) {
        this.currentKi = Math.max(0, Math.min(currentki, this.maxKi));
    }
    public void setMaxKi(float maxki) {
         this.maxKi = Math.max(0, Math.min(maxki, Float.MAX_VALUE));
         if (currentKi > maxKi) {
            currentKi = maxKi;
         }
    }
    public void addKi(float amount) {
        setCurrentKi(currentKi + amount);
    }
    public boolean consumeKi(float amount) {
        if (currentKi >= amount) {
            setCurrentKi(currentKi - amount);
            return true;
        }
        return false;
    }
    public float getKiPercentage() {
        return maxKi > 0 ? (currentKi / maxKi) * 100 : 0;
    }
    public void tickRegen() {
        if (currentKi < maxKi) {
            addKi(kiRegenRate);
        }
    }

}