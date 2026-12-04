package dev.zooty.day4;

import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day4Test {

    @Test
    void getSolution1() {
        assertEquals("16", new Day4().getSolution1());
    }

    @Test
    void getSolution2() {
        assertEquals("16", new Day4() {
            @Override
            public BufferedReader getInputReader() {
                return new BufferedReader(new StringReader("""
                        rro??
                        ?g
                        ?g???
                        ??r?????
                        ??g?
                        ??
                        yy?v?o
                        ???v
                        b?g??
                        ?y??v?or
                        ????r?o
                        ??
                        ?????
                        ?r??v?r
                        """));
            }
        }.getSolution2());
    }
}