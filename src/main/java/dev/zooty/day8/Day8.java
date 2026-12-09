package dev.zooty.day8;

import dev.zooty.Day;
import dev.zooty.Ignored;
import lombok.Getter;

public class Day8 implements Day {
    @Getter
    private final int day = 8;

    @Override
    public String getSolution1() {
        return new PasswordGenerator(getInputReader()).generatePassword();
    }

    @Override
    @Ignored(reason = "Not yet implemented")
    public String getSolution2() {
        return "";
    }
}
