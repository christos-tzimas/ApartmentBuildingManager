package org.example;

public class Milimeters implements SplitingStrategy{
    private int value;

    public Milimeters(int value) {
        this.value = value;
    }

    @Override
    public void split() {
        return;
    }
    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
