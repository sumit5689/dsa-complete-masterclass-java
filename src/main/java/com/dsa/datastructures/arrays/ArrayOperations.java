package com.dsa.datastructures.arrays;

import java.util.Arrays;

/**
 * Fundamental array operations implemented without using collection classes.
 *
 * Hindi: Array same type ke elements ko contiguous indexed positions par rakhta hai.
 * Java arrays ka size fixed hota hai; insert/delete ke liye naya array banana padta hai.
 */
public final class ArrayOperations {
    private ArrayOperations() {}

    /** Inserts a value at index. O(n) time and O(n) extra space. */
    public static int[] insertAt(int[] values, int index, int value) {
        requireArray(values);
        if (index < 0 || index > values.length) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + values.length);
        }

        int[] result = new int[values.length + 1];
        System.arraycopy(values, 0, result, 0, index);
        result[index] = value;
        System.arraycopy(values, index, result, index + 1, values.length - index);
        return result;
    }

    /** Removes the element at index. O(n) time and O(n) extra space. */
    public static int[] deleteAt(int[] values, int index) {
        requireArray(values);
        checkElementIndex(values, index);

        int[] result = new int[values.length - 1];
        System.arraycopy(values, 0, result, 0, index);
        System.arraycopy(values, index + 1, result, index, values.length - index - 1);
        return result;
    }

    /** Reverses the supplied array in place. O(n) time and O(1) extra space. */
    public static void reverseInPlace(int[] values) {
        requireArray(values);
        int left = 0;
        int right = values.length - 1;
        while (left < right) {
            int temporary = values[left];
            values[left] = values[right];
            values[right] = temporary;
            left++;
            right--;
        }
    }

    /** Finds the maximum value. O(n) time and O(1) extra space. */
    public static int findMaximum(int[] values) {
        requireNotEmpty(values);
        int maximum = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > maximum) {
                maximum = values[i];
            }
        }
        return maximum;
    }

    /**
     * Rotates an array to the right in place.
     * O(n) time and O(1) extra space. A rotation count larger than n is normalized.
     */
    public static void rotateRightInPlace(int[] values, int rotations) {
        requireArray(values);
        if (rotations < 0) {
            throw new IllegalArgumentException("Rotation count must not be negative.");
        }
        if (values.length == 0) {
            return;
        }

        int shift = rotations % values.length;
        reverseRange(values, 0, values.length - 1);
        reverseRange(values, 0, shift - 1);
        reverseRange(values, shift, values.length - 1);
    }

    private static void reverseRange(int[] values, int left, int right) {
        while (left < right) {
            int temporary = values[left];
            values[left] = values[right];
            values[right] = temporary;
            left++;
            right--;
        }
    }

    private static void requireArray(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
    }

    private static void requireNotEmpty(int[] values) {
        requireArray(values);
        if (values.length == 0) {
            throw new IllegalArgumentException("Input array must not be empty.");
        }
    }

    private static void checkElementIndex(int[] values, int index) {
        if (index < 0 || index >= values.length) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
    }
}
