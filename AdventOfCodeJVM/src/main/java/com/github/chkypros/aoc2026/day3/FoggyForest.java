package com.github.chkypros.aoc2026.day3;

import com.github.chkypros.aoc_common.Range;
import com.github.chkypros.aoc_template.AbstractSolution;

import java.util.List;
import java.util.stream.Stream;

public class FoggyForest extends AbstractSolution {

    private static final char TREE_SYMBOL = '#';

    @Override
    public Object solvePartOne(Stream<String> stream) {
        final List<String> forest = stream.toList();
        final int width = forest.getFirst().length();
        final int height = forest.size();

        return countSquares(forest, new Range(0, width), new Range(0, height));
    }

    private long countSquares(List<String> forest, Range xRange, Range yRange) {
        final int width = forest.getFirst().length();
        final int height = forest.size();

        long count = 0L;
        for (int y = yRange.start(); y < yRange.end(); y++) {
            for (int x = xRange.start(); x < xRange.end(); x++) {
                for (int i = 1; i < width - x && i < height - y; i++) {
                    if (
                            hasTreeAt(forest, x, y) &&
                            hasTreeAt(forest, x + i, y) &&
                            hasTreeAt(forest, x, y + i) &&
                            hasTreeAt(forest, x + i, y + i)
                    ) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    private boolean hasTreeAt(List<String> forest, int x, int y) {
        return TREE_SYMBOL == forest.get(y).charAt(x);
    }
}
