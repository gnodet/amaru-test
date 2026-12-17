package com.github.gnodet.test;

public class StringUtils {

    public static String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }

    public static boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        String cleaned = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        return cleaned.equals(reverse(cleaned));
    }


    /**
     * Reverses the given string, preserving multi-byte Unicode characters.
     *
     * @param input the string to reverse
     * @return the reversed string, or an empty string if the input is {@code null} or empty
     */
    public static String reverseString(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        int[] codePoints = input.codePoints().toArray();
        char[] result = new char[input.length()];
        int pos = 0;
        for (int i = codePoints.length - 1; i >= 0; i--) {
            pos += Character.toChars(codePoints[i], result, pos);
        }
        return new String(result, 0, pos);
    }

    public static String truncate(String input, int maxLength) {
        if (input == null || input.length() <= maxLength) {
            return input;
        }
        return input.substring(0, maxLength) + "...";
    }
}
