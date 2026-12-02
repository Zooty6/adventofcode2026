package dev.zooty.day2;

import dev.zooty.Day;
import lombok.Getter;

public class Day2 implements Day {
    @Getter
    private final int day = 2;

    @Override
    public String getSolution1() {
        return String.valueOf(new Robot(getInputString()).getTotalDistance());
    }

    @Override
    public String getSolution2() {
        return String.valueOf(new Robot(getInputString()).getLongestDistance());
    }
}
