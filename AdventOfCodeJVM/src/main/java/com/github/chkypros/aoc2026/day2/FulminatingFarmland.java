package com.github.chkypros.aoc2026.day2;

import com.github.chkypros.aoc_template.AbstractSolution;

import java.util.Map;
import java.util.stream.Gatherers;
import java.util.stream.Stream;

public class FulminatingFarmland extends AbstractSolution {

    private static final Map<Character, Integer> WAYPOINT_INDEXES
            = Map.of(
                'r', 1,
                'o', 2,
                'y', 3,
                'g', 4,
                'b', 5,
                'v', 6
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

    private long distance(Character current, Character next) {
        if (current.equals(next)) return WAYPOINT_INDEXES.size();
        return (WAYPOINT_INDEXES.size() + WAYPOINT_INDEXES.get(next) - WAYPOINT_INDEXES.get(current)) % WAYPOINT_INDEXES.size();
    }
}
