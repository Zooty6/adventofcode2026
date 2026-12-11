package dev.zooty.day11;

import java.util.function.Predicate;

public class ConditionalLogistic extends Logistic {
    private final Predicate<Long> condition;

    public ConditionalLogistic(String input) {
        String[] split = input.split("if");
        super(split[0]);
        condition = switch (split[1]) {
            case String string when (string.contains("<")) -> acc -> acc < Long.parseLong(string.split("<")[1].trim());
            case String string when (string.contains(">")) -> acc -> acc > Long.parseLong(string.split(">")[1].trim());
            default -> throw new IllegalStateException("Unexpected value: " + split[1]);
        };
    }

    @Override
    public long execute(long acc) {
        return condition.test(acc) ? super.execute(acc) : acc;
    }
}
