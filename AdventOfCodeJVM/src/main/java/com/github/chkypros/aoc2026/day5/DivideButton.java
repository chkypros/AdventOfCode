package com.github.chkypros.aoc2026.day5;

public class DivideButton implements FancyMicrowaveButton {
    private final int number;

    public DivideButton(int number) {
        this.number = number;
    }

    @Override
    public int update(int displayValue) {
        return displayValue / number;
    }

    @Override
    public String toString() {
        return "[/" + number + "]";
    }
}
