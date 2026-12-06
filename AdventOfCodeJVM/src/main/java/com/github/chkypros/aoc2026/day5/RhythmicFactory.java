package com.github.chkypros.aoc2026.day5;

import com.github.chkypros.aoc_template.AbstractSolution;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class RhythmicFactory extends AbstractSolution {

    @Override
    public Integer solvePartOne(Stream<String> stream) {
        List<FancyMicrowaveButton> buttons = parseButtons(stream);
        List<List<FancyMicrowaveButton>> buttonCombinations = findButtonCombinationsForUpToPresses(buttons, 3);
        Set<Integer> distinctNumbers = findDistinctNumbers(buttonCombinations);
        return distinctNumbers.stream().reduce(0, Integer::sum);
    }

    private List<List<FancyMicrowaveButton>> findButtonCombinationsForUpToPresses(List<FancyMicrowaveButton> buttons, int maxPresses) {
        return IntStream.rangeClosed(0, maxPresses)
                .mapToObj(i -> findButtonCombinationsForPresses(buttons, i))
                .flatMap(List::stream)
                .toList();
    }

    private List<List<FancyMicrowaveButton>> findButtonCombinationsForPresses(List<FancyMicrowaveButton> buttons, int buttonPresses) {
        if (buttonPresses == 0) {
            return List.of(Collections.emptyList());
        }

        List<List<FancyMicrowaveButton>> combinations = new ArrayList<>();

        for (FancyMicrowaveButton button : buttons) {
            findButtonCombinationsForPresses(buttons, buttonPresses - 1)
                    .stream()
                    .map(combination -> {
                        List<FancyMicrowaveButton> newCombination = new ArrayList<>();
                        newCombination.add(button);
                        newCombination.addAll(combination);
                        return newCombination;
                    })
                    .forEach(combinations::add);
        }
        return combinations;
    }

    private Set<Integer> findDistinctNumbers(List<List<FancyMicrowaveButton>> buttonCombinations) {
        return buttonCombinations.stream()
                .map(this::tryCombination)
                .collect(Collectors.toSet());
    }

    private int tryCombination(List<FancyMicrowaveButton> fancyMicrowaveButtons) {
        FancyMicrowave fancyMicrowave = new FancyMicrowave(0);
        for (FancyMicrowaveButton button : fancyMicrowaveButtons) {
            fancyMicrowave.pressButton(button);
        }
        return fancyMicrowave.getDisplayValue();
    }


    private List<FancyMicrowaveButton> parseButtons(Stream<String> stream) {
        return stream.flatMap(s -> Arrays.stream(s.split(" ")))
                .filter(s -> !s.isEmpty())
                .map(this::parseButton)
                .toList();
    }

    private FancyMicrowaveButton parseButton(String description) {
        if ("[bksp]".equals(description)) {
            return new BackspaceButton();
        } else if ("[oct]".equals(description)) {
            return new OctalButton();
        } else if (description.length() == 3) {
            int number = Integer.parseInt(description.substring(1, 2));
            return new NumberButton(number);
        } else if (description.charAt(1) == '*') {
            int number = Integer.parseInt(description.substring(2, 3));
            return new MultiplyButton(number);
        } else if (description.charAt(1) == '/') {
            int number = Integer.parseInt(description.substring(2, 3));
            return new DivideButton(number);
        } else {
            int sourceNumber = Integer.parseInt(description.substring(1, 2));
            int targetNumber = Integer.parseInt(description.substring(4, 5));
            return new TransformButton(sourceNumber, targetNumber);
        }
    }
}
