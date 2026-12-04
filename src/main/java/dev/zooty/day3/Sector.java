package dev.zooty.day3;

public enum Sector {
    TREE,
    GROUND;

    public static Sector ofCharacter(char aChar) {
        return switch (aChar) {
            case '#' -> TREE;
            case '.' -> GROUND;
            default -> throw new IllegalStateException("Invalid character " + aChar);
        };
    }
}
