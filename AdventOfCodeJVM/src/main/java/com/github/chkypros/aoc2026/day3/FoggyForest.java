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

        long count = 0L;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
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

    @Override
    public Object solvePartTwo(Stream<String> stream) {
        final List<String> forest = stream.toList();
        final int width = forest.getFirst().length();
        final int height = forest.size();

        final Range xRange = new Range(0, width - 1);
        final Range yRange = new Range(0, height - 1);

        long count = 0L;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                for (int i = 1; i < width - x && i < height - y; i++) {
                    for (int j = 0; j < height; j++) {
                        if (
                                !xRange.contains(x + i) ||
                                !xRange.contains(x - j) ||
                                !yRange.contains(y + i + j)
                        ) {
                            continue;
                        }

                        if (
                                hasTreeAt(forest, x, y) &&
                                hasTreeAt(forest, x + i, y + j) &&
                                hasTreeAt(forest, x - j, y + i) &&
                                hasTreeAt(forest, x + i - j, y + i + j)
                        ) {
                            count++;
                        }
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
