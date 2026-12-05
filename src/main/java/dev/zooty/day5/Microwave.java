package dev.zooty.day5;

import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

public class Microwave {
    private static final String BUTTON_REGEX = "\\[(.+?)]";
    private final List<Button> buttons;

    public Microwave(String input) {
        buttons = Pattern.compile(BUTTON_REGEX).matcher(input).results()
                .map(matchResult -> matchResult.group(1))
                .map(Button::ofString)
                .sorted()
                .toList();
    }

    public int reachableNumbers() {
        return getAllCombinations(3)
                .mapToInt(this::pressFromZero)
                .distinct()
                .sum();
    }

    public int allCombinations() {
        HashSet<Integer> seen = new HashSet<>();
        Deque<Integer> statesQueue = new LinkedList<>(List.of(0));
        while (!statesQueue.isEmpty()) {
            processNextState(statesQueue, seen);
        }

        return seen.stream().mapToInt(value -> value).sum();
    }

    private void processNextState(Deque<Integer> statesQueue, HashSet<Integer> seen) {
        Integer newState = statesQueue.removeFirst();
        if (!seen.contains(newState) && newState < 10000) {
            seen.add(newState);
            buttons.stream()
                    .map(button -> button.press(newState))
                    .forEach(statesQueue::add);
        }
    }

    private Stream<List<Button>> getAllCombinations(int maxSize) {
        if (maxSize < 1 || buttons.isEmpty()) {
            return Stream.empty();
        }
        return Stream.concat(getCombinations(maxSize), getAllCombinations(maxSize - 1));
    }

    private Stream<List<Button>> getCombinations(int maxSize) {
        return maxSize > 1 ? getCombinations(maxSize - 1)
                .flatMap(prefix -> buttons.stream()
                        .map(button -> {
                            ArrayList<Button> combination = new ArrayList<>(prefix);
                            combination.add(button);
                            return List.copyOf(combination);
                        })) : buttons.stream().map(List::of);
    }

    private int pressFromZero(List<? extends Button> buttonSubList) {
        int value = 0;
        for (Button button : buttonSubList) {
            value = button.press(value);
        }
        return value;
    }
}
