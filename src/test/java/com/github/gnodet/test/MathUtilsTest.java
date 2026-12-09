package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MathUtilsTest {

    @Test
    void fibonacciOfZero() {
        assertEquals(0, MathUtils.fibonacci(0));
    }

    @Test
    void fibonacciOfOne() {
        assertEquals(1, MathUtils.fibonacci(1));
    }

    @Test
    void fibonacciOfSmallNumbers() {
        assertEquals(1, MathUtils.fibonacci(2));
        assertEquals(2, MathUtils.fibonacci(3));
        assertEquals(5, MathUtils.fibonacci(5));
        assertEquals(8, MathUtils.fibonacci(6));
        assertEquals(13, MathUtils.fibonacci(7));
    }

    @Test
    void fibonacciOfLargerNumber() {
        assertEquals(55, MathUtils.fibonacci(10));
        assertEquals(6765, MathUtils.fibonacci(20));
    }

    @Test
    void fibonacciOfNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> MathUtils.fibonacci(-1));
        assertThrows(IllegalArgumentException.class, () -> MathUtils.fibonacci(-5));
    }
}
