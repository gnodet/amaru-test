package com.github.gnodet.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ArrayUtilsTest {

    @Test
    void testElementFoundAtStart() {
        int[] array = {1, 3, 5, 7, 9};
        assertEquals(0, ArrayUtils.binarySearch(array, 1));
    }

    @Test
    void testElementFoundInMiddle() {
        int[] array = {1, 3, 5, 7, 9};
        assertEquals(2, ArrayUtils.binarySearch(array, 5));
    }

    @Test
    void testElementFoundAtEnd() {
        int[] array = {1, 3, 5, 7, 9};
        assertEquals(4, ArrayUtils.binarySearch(array, 9));
    }

    @Test
    void testElementNotFound() {
        int[] array = {1, 3, 5, 7, 9};
        assertEquals(-1, ArrayUtils.binarySearch(array, 4));
    }

    @Test
    void testEmptyArray() {
        int[] array = {};
        assertEquals(-1, ArrayUtils.binarySearch(array, 1));
    }

    @Test
    void testSingleElementArrayFound() {
        int[] array = {42};
        assertEquals(0, ArrayUtils.binarySearch(array, 42));
    }

    @Test
    void testSingleElementArrayNotFound() {
        int[] array = {42};
        assertEquals(-1, ArrayUtils.binarySearch(array, 7));
    }
}
