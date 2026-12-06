package com.github.chkypros.aoc2026.day5;

public class TransformButton implements FancyMicrowaveButton {

    private final char sourceDigit;
    private final char targetDigit;

    public TransformButton(int sourceDigit, int targetDigit) {
        this.sourceDigit = Character.forDigit(sourceDigit, 10);
        this.targetDigit = Character.forDigit(targetDigit, 10);
    }

    @Override
    public int update(int displayValue) {
        return Integer.parseInt(String.valueOf(displayValue).replace(sourceDigit, targetDigit));
    }

    @Override
    public String toString() {
        return "[" + sourceDigit + "->" + targetDigit + "]";
    }
}
