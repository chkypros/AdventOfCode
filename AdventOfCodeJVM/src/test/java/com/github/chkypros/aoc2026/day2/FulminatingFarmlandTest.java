package com.github.chkypros.aoc2026.day2;

import com.github.chkypros.aoc_template.AbstractSolutionTest;
import org.junit.Before;
import org.junit.Test;

import java.util.stream.Stream;

import static com.github.chkypros.aoc_common.TestUtils.checkAnswer;

public class FulminatingFarmlandTest extends AbstractSolutionTest {

    @Before
    public void setUp() throws Exception {
        this.solution = new FulminatingFarmland();

        this.expectedAnswerPartOneSample = 16L;
    }

    @Test
    public void partOne_consecutivePoints() {
        var answer = solution.solvePartOne(Stream.of("oy"));
        checkAnswer(2L, answer);
    }

    @Test
    public void partTwo_sample() {
        var answer = solution.solvePartTwo(Stream.of("rybryb"));
        checkAnswer(32L, answer);
    }
}
