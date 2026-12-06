package com.github.chkypros.aoc2026.day5;

public class OctalButton implements FancyMicrowaveButton {

    @Override
    public int update(int displayValue) {
        return Integer.parseInt(Integer.toOctalString(displayValue));
    }

    @Override
    public String toString() {
        return "[oct]";
    }
}
