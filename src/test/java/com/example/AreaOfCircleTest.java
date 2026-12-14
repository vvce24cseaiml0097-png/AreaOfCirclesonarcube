
package com.example;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AreaOfCircleTest {

    @Test
    void testAreaOfCircle() {

        double result = AreaOfCircle.calculateArea(5);

        assertEquals(78.53981633974483, result, 0.0001);
    }

    @Test
    void testAreaForZeroRadius() {

        double result = AreaOfCircle.calculateArea(0);

        assertEquals(0, result);
    }

    @Test
    void testNegativeRadius() {

        assertThrows(IllegalArgumentException.class, () -> {
            AreaOfCircle.calculateArea(-5);
        });
    }
}
