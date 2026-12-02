package com.github.chkypros.aoc2026.day1;

import com.github.chkypros.aoc_template.AbstractSolution;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DustyShed extends AbstractSolution {
    @Override
    public Long solvePartOne(Stream<String> stream) {
        return stream.map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    @Override
    public Long solvePartTwo(Stream<String> stream) {
        return stream.map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }
}
