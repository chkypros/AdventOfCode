package com.github.chkypros.aoc2026.day1;

import com.github.chkypros.aoc_template.AbstractSolutionTest;
import org.junit.Before;
import org.junit.Test;

import java.util.stream.Stream;

import static com.github.chkypros.aoc_common.TestUtils.checkAnswer;

public class DustyShedTest extends AbstractSolutionTest {

    @Before
    public void setUp() throws Exception {
        this.solution = new DustyShed();

        this.expectedAnswerPartOneSample = 186276L;
        this.expectedAnswerPartTwoSample = 193050L;
    }

    @Test
    public void partOne_threeIDs() {
        var answer = solution.solvePartOne(Stream.of("10", "20", "30"));
        checkAnswer(6000L, answer);
    }
}
