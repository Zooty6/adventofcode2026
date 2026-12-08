package dev.zooty.day7;

import dev.zooty.Day;
import dev.zooty.Ignored;
import lombok.Getter;

public class Day7 implements Day {
    @Getter
    private final int day = 7;

    @Override
    public String getSolution1() {
        return new VolcanoMap(getInputReader()).getShovelLocation();
    }

    @Override
    @Ignored(reason = "Not yet implemented")
    public String getSolution2() {
        return new VolcanoMap(getInputReader()).getXLocation();
    }
}
