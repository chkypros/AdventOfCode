package com.github.chkypros.aoc2026.day5;

public class BackspaceButton implements FancyMicrowaveButton {

    @Override
    public int update(int displayValue) {
        return displayValue / 10;
    }

    @Override
    public String toString() {
        return "[bksp]";
    }
}
