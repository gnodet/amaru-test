package com.github.gnodet.test;

public class ArrayUtils {

    /**
     * Searches for a target value in a sorted array using the binary search algorithm.
     *
     * <p>The array must be sorted in ascending order. If the array contains multiple
     * elements equal to the target, the index of one of them is returned (not
     * necessarily the first or last).
     *
     * @param array  a sorted (ascending) array to search; must not be {@code null}
     * @param target the value to search for
     * @return the index of {@code target} in the array, or {@code -1} if not found
     */
    public static int binarySearch(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == target) {
                return mid;
            } else if (array[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}
