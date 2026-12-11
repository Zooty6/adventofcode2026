package dev.zooty.day11;

import java.util.function.Function;

public class Logistic {
    private final Function<Long, Long> operation;

    public Logistic(String input) {
        operation = switch (input) {
            case String string when string.contains("+") -> acc -> acc + Long.parseLong(string.split("\\+")[1].trim());
            case String string when string.contains("-") ->
                    acc -> Long.parseLong(string.substring(6).split("\\s-\\s")[0].trim()) - acc;
            default -> throw new IllegalStateException("Unexpected value: " + input);
        };
    }

    public long execute(long acc) {
        return operation.apply(acc);
    }
}
