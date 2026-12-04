package dev.zooty.day4;

public enum Barcode {
    RED,
    ORANGE,
    YELLOW,
    GREEN,
    BLUE,
    VIOLET,
    UNKNOWN;

    public static Barcode ofCharacter(char aChar) {
        return switch (aChar) {
            case 'r' -> RED;
            case 'o' -> ORANGE;
            case 'y' -> YELLOW;
            case 'g' -> GREEN;
            case 'b' -> BLUE;
            case 'v' -> VIOLET;
            case '?' -> UNKNOWN;
            default -> throw new IllegalArgumentException("Wrong barcode: " + aChar);
        };
    }
}
