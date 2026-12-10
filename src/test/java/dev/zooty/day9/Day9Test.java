package dev.zooty.day9;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day9Test {

    @Test
    void getSolution1() {
        assertEquals("50104", createTestDay("""
                ...
                .#.
                ...""").getSolution1());

        assertEquals("1853455", createTestDay("""
                ..........
                .|.F..|...
                ..|....-..
                ...L.F-..J
                L...#...-.
                .....-...|
                ..7#L..|..
                |.........
                ..||..-.-.
                ..........""").getSolution1());
    }

    @Test
    @Disabled("Not yet implemented")
    void getSolution2() {
        assertEquals("662985", createTestDay("""
                ...
                .#.
                ...""").getSolution2());

        assertEquals("2663193", createTestDay("""
                ..........
                .|.F..|...
                ..|....-..
                ...L.F-..J
                L...#...-.
                .....-...|
                ..7#L..|..
                |.........
                ..||..-.-.
                ..........""").getSolution2());
    }

    private Day9 createTestDay(String mock) {
        return new Day9() {
            @Override
            public BufferedReader getInputReader() {
                return new BufferedReader(new StringReader(mock));
            }
        };
    }
}