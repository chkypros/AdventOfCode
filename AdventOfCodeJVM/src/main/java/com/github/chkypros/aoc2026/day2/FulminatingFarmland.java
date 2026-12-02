package com.github.chkypros.aoc2026.day2;

import com.github.chkypros.aoc_template.AbstractSolution;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class FulminatingFarmland extends AbstractSolution {

    private static final Map<Character, Integer> WAYPOINT_INDEXES
            = Map.of(
                'o', 1,
                'y', 2,
                'g', 3,
                'b', 4,
                'v', 5,
                'r', 6
            );

    @Override
    public Long solvePartOne(Stream<String> stream) {
        String command = stream.findAny().get();
        long firstDistance = distance('r', command.charAt(0));

        long restDistances = command.chars()
                .mapToObj(c -> (char)c)
                .gather(Gatherers.windowSliding(2))
                .mapToLong(l -> distance(l.get(0), l.get(1)))
                .sum();

        return firstDistance + restDistances;
    }

    @Override
    public Long solvePartTwo(Stream<String> stream) {
        List<Map.Entry<Character, Long>> sortedInstructions = stream.flatMapToInt(String::chars)
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> !e.getValue().equals(0L))
                .sorted(this::comparingWaypointsDescending)
                .toList();

        long distance = 0L;
        Character current = 'r';
        for (Map.Entry<Character, Long> instruction : sortedInstructions) {
            Character next = instruction.getKey();
            distance += distance(current, next) + (instruction.getValue() - 1) * 6;
            current = next;
        }
        return distance;
    }

    private int comparingWaypointsDescending(Map.Entry<Character, Long> first, Map.Entry<Character, Long> second) {
        Integer firstIndex = WAYPOINT_INDEXES.get(first.getKey());
        Integer secondIndex = WAYPOINT_INDEXES.get(second.getKey());
        return secondIndex.compareTo(firstIndex);
    }

    private long distance(Character current, Character next) {
        if (current.equals(next)) return WAYPOINT_INDEXES.size();
        return (WAYPOINT_INDEXES.size() + WAYPOINT_INDEXES.get(next) - WAYPOINT_INDEXES.get(current)) % WAYPOINT_INDEXES.size();
    }
}
