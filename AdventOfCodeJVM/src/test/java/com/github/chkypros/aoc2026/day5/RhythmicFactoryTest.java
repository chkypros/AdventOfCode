package com.github.chkypros.aoc2026.day5;

import com.github.chkypros.aoc_template.AbstractSolutionTest;
import org.junit.Before;
import org.junit.Test;

import java.util.stream.Stream;

import static com.github.chkypros.aoc_common.TestUtils.checkAnswer;

public class RhythmicFactoryTest extends AbstractSolutionTest {

    @Before
    public void setUp() throws Exception {
        this.solution = new RhythmicFactory();

        this.expectedAnswerPartOneSample = 4268;
    }

    @Test
    public void partOne_noButtons() {
        var answer = solution.solvePartOne(Stream.of(""));
        checkAnswer(0L, answer);
    }

}
