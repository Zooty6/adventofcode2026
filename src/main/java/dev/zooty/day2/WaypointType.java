package dev.zooty.day2;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Arrays;

@RequiredArgsConstructor
public enum WaypointType {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    @Getter
    private final char character;

    public static WaypointType ofCharacter(char character) {
        return Arrays.stream(WaypointType.values())
                .filter(waypoint -> waypoint.character == character)
                .findAny()
                .orElseThrow();
    }
}
