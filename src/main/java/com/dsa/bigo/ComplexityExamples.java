package com.dsa.bigo;

import java.util.Arrays;

/**
 * First examples for time and space complexity.
 *
 * Hindi:
 * Time Complexity batati hai ki input size badhne par operations kitne badhte hain.
 * Space Complexity batati hai ki algorithm ko kitni extra memory chahiye.
 */
public final class ComplexityExamples {
    private ComplexityExamples() {}

    /** O(1): one indexed array access. */
    public static int getFirstElement(int[] values) {
        validateNotEmpty(values);
        return values[0];
    }

    /** O(n) time and O(1) auxiliary space: visits each element once. */
    public static long sum(int[] values) {
        requireArray(values);
        long total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }

    /** O(n) worst-case time: returns first matching index, or -1. */
    public static int linearSearch(int[] values, int target) {
        requireArray(values);
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /** O(n^2) time and O(1) auxiliary space. */
    public static long countOrderedPairs(int[] values) {
        requireArray(values);
        long count = 0;
        for (int i = 0; i < values.length; i++) {
            for (int j = 0; j < values.length; j++) {
                if (i != j) {
                    count++;
                }
            }
        }
        return count;
    }

    /** O(n) time and O(n) auxiliary space: creates a defensive copy. */
    public static int[] copyArray(int[] values) {
        requireArray(values);
        return Arrays.copyOf(values, values.length);
    }

    public static void printDemonstration() {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println();
        System.out.println("SECTION 1: BIG O NOTATION");
        System.out.println("Input: " + Arrays.toString(numbers));
        System.out.println("O(1) first element: " + getFirstElement(numbers));
        System.out.println("O(n) sum: " + sum(numbers));
        System.out.println("O(n) linear search for 30: " + linearSearch(numbers, 30));
        System.out.println("O(n^2) ordered pairs: " + countOrderedPairs(numbers));
        System.out.println("O(n) copy: " + Arrays.toString(copyArray(numbers)));
    }

    private static void validateNotEmpty(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Input array must not be null or empty.");
        }
    }

    private static void requireArray(int[] values) {
        if (values == null) {
            throw new IllegalArgumentException("Input array must not be null.");
        }
    }
}
