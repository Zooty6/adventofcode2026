package dev.zooty.day1;

import java.io.BufferedReader;
import java.util.Comparator;
import java.util.Map;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

public class Inventory {
    private final Map<Integer, Long> inventoryList;

    public Inventory(BufferedReader inputReader) {
        inventoryList = inputReader
                .lines()
                .map(Integer::parseInt)
                .collect(groupingBy(identity(), counting()));
    }

    public long getTop3(SelectionMethod selectionMethod) {
        return inventoryList.entrySet()
                .stream()
                .sorted(switch (selectionMethod) {
                    case MOST_COMMON -> Map.Entry.comparingByValue(Comparator.reverseOrder());
                    case LEAST_COMMON -> Map.Entry.comparingByValue();
                })
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce(1, Math::multiplyExact);
    }
}
