package dev.zooty.day11;

import dev.zooty.Day;
import dev.zooty.Ignored;
import lombok.Getter;

public class Day11 implements Day {
    @Getter
    private final int day = 11;

    @Override
    public String getSolution1() {
        return String.valueOf(new Computer(getInputReader()).computeLocation(2026L));
    }

    @Override
    @Ignored(reason = "Not yet implemented")
    public String getSolution2() {
        return "";
    }
}
