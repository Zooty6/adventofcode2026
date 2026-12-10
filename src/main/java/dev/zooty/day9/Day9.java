package dev.zooty.day9;

import dev.zooty.Day;
import dev.zooty.Ignored;
import lombok.Getter;

public class Day9 implements Day {
    @Getter
    private final int day = 9;

    @Override
    public String getSolution1() {
        return String.valueOf(new Mainboard(getInputReader()).getTimeToPrint());
    }

    @Override
    @Ignored(reason = "Not yet implemented")
    public String getSolution2() {
        return "";
    }
}
