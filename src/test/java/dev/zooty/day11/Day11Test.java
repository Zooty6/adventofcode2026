package dev.zooty.day11;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day11Test {

    @Test
    void getSolution1() {
        assertEquals("3545", new Day11().getSolution1());
    }

    @Test
    @Disabled("Not yet implemented")
    void getSolution2() {
        assertEquals("40", new Day11().getSolution2());
    }
}