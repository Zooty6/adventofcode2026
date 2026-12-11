package dev.zooty.day11;

import java.io.BufferedReader;
import java.util.List;

public class Computer {
    private final List<Logistic> logistics;

    public Computer(BufferedReader reader) {
        logistics = reader.lines()
                .map(string -> string.contains("if") ? new ConditionalLogistic(string) : new Logistic(string))
                .toList();
    }

    public long computeLocation(long initValue) {
        return logistics.stream()
                .reduce(initValue, (acc, logistic) -> logistic.execute(acc), Long::sum);
    }
}
