package com.dsa.bigo;

import java.util.Arrays;

/**
 * Executable examples for the first course section: Big O Notation.
 *
 * Hindi:
 * Time Complexity batati hai ki input size badhne par algorithm ke operations
 * kaise grow karte hain. Auxiliary Space batati hai ki input ke alawa algorithm
 * ko kitni extra memory chahiye.
 */
public final class ComplexityExamples {
    private ComplexityExamples() {}

    /** O(1) time, O(1) auxiliary space: one indexed array access. */
    public static int getFirstElement(int[] values) {
        validateNotEmpty(values);
        return values[0];
    }

    /** O(n) time, O(1) auxiliary space: visits each element once. */
    public static long sum(int[] values) {
        requireArray(values);
        long total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }

    /**
     * O(n) worst-case time, O(1) auxiliary space.
     * Returns the first matching index, or -1 when absent.
     */
    public static int linearSearch(int[] values, int target) {
        requireArray(values);
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Returns the exact number of element comparisons made by linear search.
     * Best case: 1; worst case: n; absent target: n.
     */
    public static int linearSearchComparisons(int[] values, int target) {
        requireArray(values);
        int comparisons = 0;
        for (int value : values) {
            comparisons++;
            if (value == target) {
                break;
            }
        }
        return comparisons;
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

    /**
     * O(log n) time and O(1) auxiliary space.
     * Counts how many times a positive number can be halved using integer
     * division before it reaches zero. This is a loop-growth demonstration.
     */
    public static int countHalvingSteps(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must not be negative.");
        }
        int steps = 0;
        while (number > 0) {
            number /= 2;
            steps++;
        }
        return steps;
    }

    /** O(n) time and O(n) auxiliary space: allocates a copy of the input. */
    public static int[] copyArray(int[] values) {
        requireArray(values);
        return Arrays.copyOf(values, values.length);
    }

    /**
     * O(n) time and O(n) auxiliary space: creates an array containing 0..n-1.
     */
    public static int[] createSequence(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Size must not be negative.");
        }
        int[] sequence = new int[size];
        for (int i = 0; i < size; i++) {
            sequence[i] = i;
        }
        return sequence;
    }

    public static void printDemonstration() {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println();
        System.out.println("SECTION 1: BIG O NOTATION");
        System.out.println("Input: " + Arrays.toString(numbers));
        System.out.println("O(1) first element: " + getFirstElement(numbers));
        System.out.println("O(n) sum: " + sum(numbers));
        System.out.println("O(n) linear search for 30: " + linearSearch(numbers, 30));
        System.out.println("Linear-search comparisons (best example): "
                + linearSearchComparisons(numbers, 10));
        System.out.println("Linear-search comparisons (worst example): "
                + linearSearchComparisons(numbers, 99));
        System.out.println("O(n^2) ordered pairs: " + countOrderedPairs(numbers));
        System.out.println("O(log n) halving steps for 32: " + countHalvingSteps(32));
        System.out.println("O(n) copy: " + Arrays.toString(copyArray(numbers)));
        System.out.println("O(n) allocated sequence: " + Arrays.toString(createSequence(5)));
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
