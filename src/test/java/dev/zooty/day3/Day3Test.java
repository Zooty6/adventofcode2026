package dev.zooty.day3;

import dev.zooty.Day;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.BufferedReader;
import java.io.StringReader;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day3Test {

    @ParameterizedTest()
    @MethodSource("solution1Arguments")
    void getSolution1(int expected, Day testDay) {
        assertEquals(String.valueOf(expected), testDay.getSolution1());
    }

    @ParameterizedTest()
    @MethodSource("solution2Arguments")
    void getSolution2(int expected, Day testDay) {
        assertEquals(String.valueOf(expected), testDay.getSolution2());
    }

    public static Stream<Arguments> solution1Arguments() {
        return Stream.of(
                Arguments.of(1, createTestDay("""
                        #...#
                        .....
                        .....
                        .....
                        #...#""")),
                Arguments.of(1, createTestDay("""
                        .#..#
                        .....
                        .....
                        .#..#
                        .....""")),
                Arguments.of(1, createTestDay("""
                        .....
                        .....
                        .##..
                        .##..
                        .....""")),
                Arguments.of(1, createTestDay("""
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#""")),
                Arguments.of(2, createTestDay("""
                        #..#
                        .##.
                        .##.
                        #..#""")),
                Arguments.of(2, createTestDay("""
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#""")),
                Arguments.of(2, createTestDay("""
                        #...#..
                        .......
                        ..#...#
                        .......
                        #...#..
                        .......
                        ..#...#""")),
                Arguments.of(2, createTestDay("""
                        .##..
                        .##.#
                        .....
                        #.##.
                        ..##.""")),
                Arguments.of(5, createTestDay("""
                        #.#.#
                        .....
                        #.#.#
                        .....
                        #.#.#""")),
                Arguments.of(30, createTestDay("""
                        #####
                        #####
                        #####
                        #####
                        #####"""))
        );
    }

    public static Stream<Arguments> solution2Arguments() {
        return Stream.of(
                Arguments.of(1, createTestDay("""
                        #...#
                        .....
                        .....
                        .....
                        #...#""")),
                Arguments.of(1, createTestDay("""
                        .#...
                        ....#
                        .....
                        #....
                        ...#.""")),
                Arguments.of(1, createTestDay("""
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..""")),
                Arguments.of(1, createTestDay("""
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....""")),
                Arguments.of(6, createTestDay("""
                        #..#..#
                        .......
                        .......
                        #..#..#
                        .......
                        .......
                        #..#..#""")),
                Arguments.of(6, createTestDay("""
                        ..#....
                        ....#..
                        .#....#
                        ...#...
                        #....#.
                        ..#....
                        ....#..""")),
                Arguments.of(5, createTestDay("""
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#""")),
                Arguments.of(196, createTestDay("""
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######"""))
        );
    }

    private static Day3 createTestDay(String testInput) {
        return new Day3() {
            @Override
            public BufferedReader getInputReader() {
                return new BufferedReader(new StringReader(testInput));
            }
        };
    }
}