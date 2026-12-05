package dev.zooty.day5;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day5Test {

    @Test
    void getSolution1() {
        assertEquals("4268", new Day5().getSolution1());
    }

    @Test
    void getSolution2() {
        assertEquals("35332647", new Day5().getSolution2());
    }
}