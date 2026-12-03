package com.github.chkypros.aoc_common;

public record Range(int start, int end) {

    public boolean contains(int value) {
        return start <= value && value <= end;
    }

    public boolean isSupersetOf(Range other) {
        return start <= other.start && end >= other.end;
    }

    public boolean isOverlappingWith(Range other) {
        return !(start > other.end || end < other.start);
    }
}
