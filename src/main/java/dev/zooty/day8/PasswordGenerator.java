package dev.zooty.day8;

import java.io.BufferedReader;

public class PasswordGenerator {
    private final String seed;
    private final int start;
    private final int length;

    public PasswordGenerator(BufferedReader reader) {
        var iterator = reader.lines().iterator();
        seed = iterator.next().split(": ")[1];
        start = Integer.parseInt(iterator.next().split(": ")[1]);
        length = Integer.parseInt(iterator.next().split(": ")[1]);
    }

    public String generatePassword() {
        StringBuilder stringBuilder = new StringBuilder(seed);
        int step = 1;
        while (!canGenerate(stringBuilder)) {
            stringBuilder.append(getReversePart(step++, stringBuilder));
        }
        return stringBuilder.substring(start - 1, start + length - 1);
    }

    private StringBuilder getReversePart(int step, StringBuilder stringBuilder) {
        return new StringBuilder(stringBuilder.substring(step - 1, step - 1 + step)).reverse();
    }

    private boolean canGenerate(StringBuilder stringBuilder) {
        return stringBuilder.length() >= start + length - 1;
    }
}
