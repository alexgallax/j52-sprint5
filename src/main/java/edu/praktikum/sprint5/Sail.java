package edu.praktikum.sprint5;

public class Sail {

    private final int area;

    public Sail(int area) {
        this.area = area;
    }

    public int getMaxPower() {
        return area * 3;
    }

    public int getOperatingPower() {
        return getMaxPower() / 2;
    }
}
