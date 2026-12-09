package dev.zooty.day6;

import dev.zooty.Day;
import dev.zooty.Ignored;
import lombok.Getter;

public class Day6 implements Day {
    @Getter
    private final int day = 6;

    @Override
    public String getSolution1() {
        return String.valueOf(new LightingSystem(getInputReader()).getMiddleId());
    }

    @Override
    @Ignored(reason = "Not yet implemented")
    public String getSolution2() {
        return new LightingSystem(getInputReader()).get2026Coordinates();
    }
}
