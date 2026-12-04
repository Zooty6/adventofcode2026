package dev.zooty.day3;

import dev.zooty.Day;
import lombok.Getter;

public class Day3 implements Day {
    @Getter
    private final int day = 3;

    @Override
    public String getSolution1() {
        return String.valueOf(new Forest(getInputReader()).getSquareNumber(false));
    }

    @Override
    public String getSolution2() {
        return String.valueOf(new Forest(getInputReader()).getSquareNumber(true));
    }
}
