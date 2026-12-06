package com.github.chkypros.aoc2026.day5;

import org.junit.Test;

import static com.github.chkypros.aoc_common.TestUtils.checkAnswer;

public class BackspaceButtonTest {

    private final BackspaceButton backspaceButton = new BackspaceButton();

    @Test
    public void doubleDigit() {
        int updated = backspaceButton.update(12);
        checkAnswer(1, updated);
    }

    @Test
    public void singleDigit() {
        int updated = backspaceButton.update(1);
        checkAnswer(0, updated);
    }

    @Test
    public void zeroDisplayed() {
        int updated = backspaceButton.update(0);
        checkAnswer(0, updated);
    }
}