package com.github.chkypros.aoc2026.day5;

public class FancyMicrowave {

    private int displayValue;

    public FancyMicrowave(int initialDisplayValue) {
        this.displayValue = initialDisplayValue;
    }

    public int getDisplayValue() {
        return displayValue;
    }

    public void pressButton(FancyMicrowaveButton button) {
        displayValue = button.update(displayValue);
    }
}
