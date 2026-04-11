package com.bernardo.dbe.status;

import com.bernardo.dbe.status.IStats;


public class StatsImpl implements IStats {
    private int STR, DEX, CON, MND, WILL, SPI;


    @Override
    public int getSTR() { return STR; }


    @Override
    public void setSTR(int value) {
        this.STR = Math.max(0, value);
    }

    @Override
    public int getDEX() { return DEX; }

    @Override
    public void setDEX(int value) {
        this.DEX = Math.max(0, value);
    }

    @Override
    public int getCON() { return CON; }

    @Override
    public void setCON(int value) {
        this.CON = Math.max(0, value);
    }

    @Override
    public int getMND() { return MND; }
    
    @Override
    public void setMND(int value) {
        this.MND = Math.max(0, value);
    }

    @Override
    public int getWILL() { return WILL; }

    @Override
    public void setWILL(int value) {
        this.WILL = Math.max(0, value);
    }

    @Override
    public int getSPI() { return SPI; }
    
    @Override
    public void setSPI(int value) {
        this.SPI = Math.max(0, value);
    }
}