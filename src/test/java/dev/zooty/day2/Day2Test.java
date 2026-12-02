package dev.zooty.day2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {

    @Test
    void getSolution1() {
        var obbvbDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "obbvb";
            }
        };
        assertEquals("16", obbvbDay2.getSolution1());

        var roygbvDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "roygbv";
            }
        };
        assertEquals("11", roygbvDay2.getSolution1());

        var vbgyorDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "vbgyor";
            }
        };
        assertEquals("30", vbgyorDay2.getSolution1());

        var vvvvvvDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "vvvvvv";
            }
        };
        assertEquals("35", vvvvvvDay2.getSolution1());
    }

    @Test
    void getSolution2() {
        var rybrybDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "rybryb";
            }
        };
        assertEquals("32", rybrybDay2.getSolution2());

        var vrvbvgDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "vrvbvg";
            }
        };
        assertEquals("33", vrvbvgDay2.getSolution2());

        var groovyyoyoDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "groovyyoyo";
            }
        };
        assertEquals("55", groovyyoyoDay2.getSolution2());

        var roygbvroygbvroygbvDay2 = new Day2() {
            @Override
            public String getInputString() {
                return "roygbvroygbvroygbv";
            }
        };
        assertEquals("103", roygbvroygbvroygbvDay2.getSolution2());
    }
}