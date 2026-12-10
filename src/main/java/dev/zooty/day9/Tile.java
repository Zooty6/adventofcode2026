package dev.zooty.day9;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@Getter
@RequiredArgsConstructor
public enum Tile {
    OBSTRUCTION(0, '#'),
    DAMAGED_TRACE(0, '.'),
    VERTICAL_TRACE(2, '|'),
    HORIZONTAL_TRACE(3, '-'),
    BELOW_RIGHT_TRACE(5, 'F'),
    BELOW_LEFT_TRACE(7, '7'),
    ABOVE_RIGHT_TRACE(11, 'L'),
    ABOVE_LEFT_TRACE(13, 'J');

    private final int basePrintTime;
    private final char character;

    static Tile ofCharacter(char aChar) {
        return Arrays.stream(Tile.values())
                .filter(tile -> tile.getCharacter() == aChar)
                .findAny()
                .orElseThrow();
    }

    @Override
    public String toString() {
        return String.valueOf(character);
    }
}
