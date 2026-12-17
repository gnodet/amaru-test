package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArrayUtilsTest {

    private static final int[] SORTED = {1, 3, 5, 7, 9, 11, 13};

    @Test
    void findsElementAtStart() {
        assertEquals(0, ArrayUtils.binarySearch(SORTED, 1));
    }

    @Test
    void findsElementInMiddle() {
        assertEquals(3, ArrayUtils.binarySearch(SORTED, 7));
    }

    @Test
    void findsElementAtEnd() {
        assertEquals(6, ArrayUtils.binarySearch(SORTED, 13));
    }

    @Test
    void returnsMinusOneWhenNotFound() {
        assertEquals(-1, ArrayUtils.binarySearch(SORTED, 0));
        assertEquals(-1, ArrayUtils.binarySearch(SORTED, 6));
        assertEquals(-1, ArrayUtils.binarySearch(SORTED, 14));
    }

    @Test
    void returnsMinusOneForEmptyArray() {
        assertEquals(-1, ArrayUtils.binarySearch(new int[0], 1));
    }

    @Test
    void searchesSingleElementArray() {
        assertEquals(0, ArrayUtils.binarySearch(new int[] {4}, 4));
        assertEquals(-1, ArrayUtils.binarySearch(new int[] {4}, 3));
        assertEquals(-1, ArrayUtils.binarySearch(new int[] {4}, 5));
    }

    @Test
    void returnsMinusOneForNullArray() {
        assertEquals(-1, ArrayUtils.binarySearch(null, 1));
    }
}
