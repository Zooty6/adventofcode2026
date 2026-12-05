package dev.zooty.day5;

import dev.zooty.Day;
import lombok.Getter;

public class Day5 implements Day {
    @Getter
    private final int day = 5;

    @Override
    public String getSolution1() {
        return String.valueOf(new Microwave(getInputString()).reachableNumbers());
    }

    @Override
    public String getSolution2() {
        return String.valueOf(new Microwave(getInputString()).allCombinations());
    }
}
