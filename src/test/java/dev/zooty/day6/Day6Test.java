package dev.zooty.day6;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day6Test {

    @Test
    void getSolution1() {
        assertEquals("6", new Day6().getSolution1());
    }

    @Test
    @Disabled("Not yet implemented")
    void getSolution2() {
        assertEquals("12,22", new Day6() {
            @Override
            public String getSolution2() {
                return new LightingSystem(getInputReader()) {
                    @Override
                    Point getCoordinateOf1() {
                        return new Point(11, 20);
                    }

                    @Override
                    Point getCoordinateOf2() {
                        return new Point(10, 22);
                    }

                    @Override
                    Point getCoordinateOf3() {
                        return new Point(12, 22);
                    }

                    @Override
                    int get2026Id() {
                        return 7;
                    }
                }.get2026Coordinates();
            }
        }.getSolution2());
    }
}