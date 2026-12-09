package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HashMapTest {

    @Test
    void newMapIsEmpty() {
        HashMap<String, Integer> map = new HashMap<>();
        assertEquals(0, map.size());
    }

    @Test
    void putAndGet() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        assertEquals(1, map.get("a"));
        assertEquals(2, map.get("b"));
        assertEquals(2, map.size());
    }

    @Test
    void putOverwritesExistingKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("a", 2);
        assertEquals(2, map.get("a"));
        assertEquals(1, map.size());
    }

    @Test
    void getReturnsNullForMissingKey() {
        HashMap<String, Integer> map = new HashMap<>();
        assertNull(map.get("missing"));
    }

    @Test
    void containsKeyFindsExistingKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        assertTrue(map.containsKey("a"));
        assertFalse(map.containsKey("b"));
    }

    @Test
    void containsKeyOnEmptyMap() {
        HashMap<String, Integer> map = new HashMap<>();
        assertFalse(map.containsKey("a"));
    }

    @Test
    void removeExistingKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        assertTrue(map.remove("a"));
        assertEquals(1, map.size());
        assertNull(map.get("a"));
        assertFalse(map.containsKey("a"));
        assertEquals(2, map.get("b"));
    }

    @Test
    void removeNonExistentKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", 1);
        assertFalse(map.remove("z"));
        assertEquals(1, map.size());
    }

    @Test
    void removeFromEmptyMap() {
        HashMap<String, Integer> map = new HashMap<>();
        assertFalse(map.remove("a"));
    }

    @Test
    void handlesNullKey() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put(null, 42);
        assertEquals(42, map.get(null));
        assertTrue(map.containsKey(null));
        assertEquals(1, map.size());
        assertTrue(map.remove(null));
        assertEquals(0, map.size());
    }

    @Test
    void handlesNullValue() {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("a", null);
        assertNull(map.get("a"));
        assertTrue(map.containsKey("a"));
    }

    @Test
    void handlesCollisions() {
        HashMap<Integer, String> map = new HashMap<>(4);
        map.put(1, "one");
        map.put(5, "five");
        map.put(9, "nine");
        assertEquals("one", map.get(1));
        assertEquals("five", map.get(5));
        assertEquals("nine", map.get(9));
        assertEquals(3, map.size());
    }

    @Test
    void removeWithCollisions() {
        HashMap<Integer, String> map = new HashMap<>(4);
        map.put(1, "one");
        map.put(5, "five");
        map.put(9, "nine");
        assertTrue(map.remove(5));
        assertEquals(2, map.size());
        assertNull(map.get(5));
        assertEquals("one", map.get(1));
        assertEquals("nine", map.get(9));
    }

    @Test
    void manyEntries() {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            map.put(i, i * 10);
        }
        assertEquals(100, map.size());
        for (int i = 0; i < 100; i++) {
            assertEquals(i * 10, map.get(i));
        }
    }
}
