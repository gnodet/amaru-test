package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void newListIsEmpty() {
        LinkedList<String> list = new LinkedList<>();
        assertEquals(0, list.size());
    }

    @Test
    void addsElements() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        assertEquals(2, list.size());
        assertEquals("a", list.get(0));
        assertEquals("b", list.get(1));
    }

    @Test
    void getsElementByIndex() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    void getThrowsOnInvalidIndex() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
    }

    @Test
    void removesExistingElement() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        assertTrue(list.remove("b"));
        assertEquals(2, list.size());
        assertEquals("a", list.get(0));
        assertEquals("c", list.get(1));
    }

    @Test
    void removesHeadElement() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        assertTrue(list.remove("a"));
        assertEquals(1, list.size());
        assertEquals("b", list.get(0));
    }

    @Test
    void removeReturnsFalseForMissingElement() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        assertFalse(list.remove("z"));
        assertEquals(1, list.size());
    }

    @Test
    void removeFromEmptyList() {
        LinkedList<String> list = new LinkedList<>();
        assertFalse(list.remove("a"));
    }

    @Test
    void containsFindsElement() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        assertTrue(list.contains(1));
        assertTrue(list.contains(2));
        assertFalse(list.contains(3));
    }

    @Test
    void containsOnEmptyList() {
        LinkedList<String> list = new LinkedList<>();
        assertFalse(list.contains("a"));
    }

    @Test
    void handlesNullElements() {
        LinkedList<String> list = new LinkedList<>();
        list.add(null);
        list.add("a");
        assertTrue(list.contains(null));
        assertEquals(null, list.get(0));
        assertTrue(list.remove(null));
        assertEquals(1, list.size());
    }

    @Test
    void removesOnlyFirstOccurrence() {
        LinkedList<String> list = new LinkedList<>();
        list.add("a");
        list.add("b");
        list.add("a");
        assertTrue(list.remove("a"));
        assertEquals(2, list.size());
        assertEquals("b", list.get(0));
        assertEquals("a", list.get(1));
    }
}
