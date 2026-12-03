package com.github.chkypros.aoc2026.day3;

import com.github.chkypros.aoc_template.AbstractSolutionTest;
import org.junit.Before;
import org.junit.Test;

import java.util.stream.Stream;

import static com.github.chkypros.aoc_common.TestUtils.checkAnswer;
import static org.junit.Assert.*;

public class FoggyForestTest extends AbstractSolutionTest {

    @Before
    public void setUp() throws Exception {
        this.solution = new FoggyForest();

        this.expectedAnswerPartOneSample = 2;
    }

    @Test
    public void partTwo_sample() {
        var answer = solution.solvePartTwo(Stream.of(
            "#.###",
            ".##.#",
            "##.##",
            ".#.#.",
            ".##.#"
        ));
        checkAnswer(5, answer);
    }

    @Test
    public void partTwo_fullSample() {
        var answer = solution.solvePartTwo(Stream.of(
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######",
            "#######"
        ));
        checkAnswer(196, answer);
    }
}
