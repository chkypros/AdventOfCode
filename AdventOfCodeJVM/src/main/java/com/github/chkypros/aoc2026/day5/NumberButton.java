package com.github.chkypros.aoc2026.day5;

public class NumberButton implements FancyMicrowaveButton {

    private final int number;

    public NumberButton(int number) {
        this.number = number;
    }

    @Override
    public int update(int displayValue) {
        return displayValue == 0 ? number : displayValue * 10 + number;
    }

    @Override
    public String toString() {
        return "[" + number + "]";
    }
}
