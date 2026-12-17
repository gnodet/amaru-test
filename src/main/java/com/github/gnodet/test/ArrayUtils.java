package com.github.gnodet.test;

public class ArrayUtils {

    /**
     * Searches a sorted array for the given value using an iterative binary search.
     *
     * @param array  the array to search, sorted in ascending order; may be {@code null}
     * @param target the value to search for
     * @return the index of {@code target} in {@code array}, or {@code -1} if it is not present
     *         or if {@code array} is {@code null}; when {@code target} occurs more than once,
     *         the index of any one of its occurrences is returned
     */
    public static int binarySearch(int[] array, int target) {
        if (array == null) {
            return -1;
        }
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            int value = array[mid];
            if (value < target) {
                low = mid + 1;
            } else if (value > target) {
                high = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
