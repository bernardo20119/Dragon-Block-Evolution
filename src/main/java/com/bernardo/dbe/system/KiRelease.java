package com.bernardo.dbe.system;

/**
 * Controla o carregamento de Ki do jogador (0–100%).
 * Renomeado de KiRealese → KiRelease (typo corrigido).
 */
public class KiRelease {

    private int baseKiRelease;
    private int currentKiRelease;
    private int percentage;
    private int percentPerTick = 1;

    public KiRelease(int baseKiRelease) {
        this.baseKiRelease    = baseKiRelease;
        this.currentKiRelease = baseKiRelease;
        updatePercentage();
    }

    // ── Getters ────────────────────────────────────────────────────────────────

    public int getBaseKiRelease()    { return baseKiRelease;    }
    public int getCurrentKiRelease() { return currentKiRelease; }
    public int getPercentage()       { return percentage;        }

    // ── Setters / modificadores ────────────────────────────────────────────────

    public void setBaseKiRelease(int baseKiRelease) {
        this.baseKiRelease    = baseKiRelease;
        this.currentKiRelease = baseKiRelease;
        updatePercentage();
    }

    public void modifyKiRelease(int amount) {
        this.currentKiRelease = Math.max(0, Math.min(
                this.currentKiRelease + amount, this.baseKiRelease));
        updatePercentage();
    }

    // ── Lógica interna ─────────────────────────────────────────────────────────

    private void updatePercentage() {
        if (this.baseKiRelease > 0) {
            this.percentage = (int) ((double) this.currentKiRelease / this.baseKiRelease * 100);
        } else {
            this.percentage = 0;
        }
        this.percentage = Math.max(0, Math.min(this.percentage, 100));
    }

    /** Incrementa o carregamento a cada tick. */
    public void tickCharge() {
        if (percentage < 100) {
            this.percentage = Math.min(100, this.percentage + percentPerTick);
            this.currentKiRelease = (int) ((percentage / 100.0) * baseKiRelease);
        }
    }

    /** Zera o carregamento. */
    public void reset() {
        this.currentKiRelease = 0;
        this.percentage       = 0;
    }
}
