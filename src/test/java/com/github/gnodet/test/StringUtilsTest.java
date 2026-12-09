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
}
