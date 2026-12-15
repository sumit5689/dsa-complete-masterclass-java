package com.dsa.datastructures.arrays;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ArrayOperationsTest {

    @Test
    void insertsAtBeginningMiddleAndEnd() {
        assertArrayEquals(new int[]{5, 10, 20},
                ArrayOperations.insertAt(new int[]{10, 20}, 0, 5));
        assertArrayEquals(new int[]{10, 15, 20},
                ArrayOperations.insertAt(new int[]{10, 20}, 1, 15));
        assertArrayEquals(new int[]{10, 20, 30},
                ArrayOperations.insertAt(new int[]{10, 20}, 2, 30));
    }

    @Test
    void insertValidatesInputAndIndex() {
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.insertAt(null, 0, 5));
        assertThrows(IndexOutOfBoundsException.class,
                () -> ArrayOperations.insertAt(new int[]{1}, -1, 5));
        assertThrows(IndexOutOfBoundsException.class,
                () -> ArrayOperations.insertAt(new int[]{1}, 2, 5));
    }

    @Test
    void deletesAtBeginningMiddleAndEnd() {
        assertArrayEquals(new int[]{20, 30},
                ArrayOperations.deleteAt(new int[]{10, 20, 30}, 0));
        assertArrayEquals(new int[]{10, 30},
                ArrayOperations.deleteAt(new int[]{10, 20, 30}, 1));
        assertArrayEquals(new int[]{10, 20},
                ArrayOperations.deleteAt(new int[]{10, 20, 30}, 2));
        assertArrayEquals(new int[]{},
                ArrayOperations.deleteAt(new int[]{10}, 0));
    }

    @Test
    void deleteValidatesInputAndIndex() {
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.deleteAt(null, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> ArrayOperations.deleteAt(new int[]{}, 0));
        assertThrows(IndexOutOfBoundsException.class,
                () -> ArrayOperations.deleteAt(new int[]{1}, 1));
    }

    @Test
    void reversesArrayInPlace() {
        int[] values = {1, 2, 3, 4, 5};
        ArrayOperations.reverseInPlace(values);
        assertArrayEquals(new int[]{5, 4, 3, 2, 1}, values);
    }

    @Test
    void reversesEmptyAndSingleElementArrays() {
        int[] empty = {};
        int[] single = {7};
        ArrayOperations.reverseInPlace(empty);
        ArrayOperations.reverseInPlace(single);
        assertArrayEquals(new int[]{}, empty);
        assertArrayEquals(new int[]{7}, single);
    }

    @Test
    void findsMaximumForPositiveAndNegativeValues() {
        assertEquals(9, ArrayOperations.findMaximum(new int[]{2, 9, 3}));
        assertEquals(-2, ArrayOperations.findMaximum(new int[]{-8, -2, -5}));
    }

    @Test
    void maximumRequiresNonEmptyArray() {
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.findMaximum(null));
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.findMaximum(new int[]{}));
    }

    @Test
    void rotatesRightInPlace() {
        int[] values = {1, 2, 3, 4, 5};
        ArrayOperations.rotateRightInPlace(values, 2);
        assertArrayEquals(new int[]{4, 5, 1, 2, 3}, values);
    }

    @Test
    void rotationNormalizesLargeCountsAndHandlesEmptyArrays() {
        int[] values = {1, 2, 3};
        ArrayOperations.rotateRightInPlace(values, 4);
        assertArrayEquals(new int[]{3, 1, 2}, values);

        int[] empty = {};
        ArrayOperations.rotateRightInPlace(empty, 100);
        assertArrayEquals(new int[]{}, empty);
    }

    @Test
    void rejectsNegativeRotationAndNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.rotateRightInPlace(new int[]{1}, -1));
        assertThrows(IllegalArgumentException.class,
                () -> ArrayOperations.rotateRightInPlace(null, 1));
    }
}
