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
    void reverseStringNormal() {
        assertEquals("cba", StringUtils.reverseString("abc"));
        assertEquals("dlrow olleh", StringUtils.reverseString("hello world"));
    }

    @Test
    void reverseStringEmpty() {
        assertEquals("", StringUtils.reverseString(""));
    }

    @Test
    void reverseStringNull() {
        assertEquals("", StringUtils.reverseString(null));
    }

    @Test
    void reverseStringSingleCharacter() {
        assertEquals("a", StringUtils.reverseString("a"));
    }

    @Test
    void reverseStringPalindrome() {
        assertEquals("racecar", StringUtils.reverseString("racecar"));
    }

    @Test
    void reverseStringWithSpaces() {
        assertEquals("  dlrow olleh  ", StringUtils.reverseString("  hello world  "));
    }

    @Test
    void reverseStringWithUnicode() {
        // Supplementary characters (emoji, surrogate pairs)
        assertEquals("dcba\uD83D\uDE00", StringUtils.reverseString("\uD83D\uDE00abcd"));
        // Multi-byte characters
        assertEquals("界世はちにん こ", StringUtils.reverseString("こ んにちは世界"));
    }

    @Test
    void truncatesLongStrings() {
        assertEquals("hel...", StringUtils.truncate("hello world", 3));
        assertEquals("hi", StringUtils.truncate("hi", 10));
        assertNull(StringUtils.truncate(null, 5));
    }
}
