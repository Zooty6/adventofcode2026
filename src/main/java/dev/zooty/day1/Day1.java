package dev.zooty.day1;

import dev.zooty.Day;
import lombok.Getter;

public class Day1 implements Day {
    @Getter
    private final int day = 1;

    @Override
    public String getSolution1() {
        return String.valueOf(new Inventory(getInputReader()).getTop3(SelectionMethod.MOST_COMMON));
    }

    @Override
    public String getSolution2() {
        return String.valueOf(new Inventory(getInputReader()).getTop3(SelectionMethod.LEAST_COMMON));
    }
}
