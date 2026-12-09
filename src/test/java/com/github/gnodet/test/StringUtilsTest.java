package com.github.gnodet.test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    void reversesString() {
        assertEquals("cba", StringUtils.reverse("abc"));
    }

    @Test
    void reverseHandlesNull() {
        assertNull(StringUtils.reverse(null));
    }

    @Test
    void detectsPalindrome() {
        assertTrue(StringUtils.isPalindrome("racecar"));
        assertTrue(StringUtils.isPalindrome("A man a plan a canal Panama"));
        assertFalse(StringUtils.isPalindrome("hello"));
    }

    @Test
    void truncatesLongStrings() {
        assertEquals("hel...", StringUtils.truncate("hello world", 3));
        assertEquals("hi", StringUtils.truncate("hi", 10));
        assertNull(StringUtils.truncate(null, 5));
    }

    @Test
    void countsWords() {
        assertEquals(2, StringUtils.wordCount("hello world"));
        assertEquals(1, StringUtils.wordCount("hello"));
        assertEquals(3, StringUtils.wordCount("one two three"));
    }

    @Test
    void wordCountHandlesNull() {
        assertEquals(0, StringUtils.wordCount(null));
    }

    @Test
    void wordCountHandlesEmptyAndBlank() {
        assertEquals(0, StringUtils.wordCount(""));
        assertEquals(0, StringUtils.wordCount("   "));
    }

    @Test
    void wordCountHandlesMultipleSpaces() {
        assertEquals(2, StringUtils.wordCount("hello   world"));
        assertEquals(3, StringUtils.wordCount("  one   two   three  "));
    }
}
