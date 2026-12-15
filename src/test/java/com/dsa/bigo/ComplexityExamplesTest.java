package com.dsa.bigo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ComplexityExamplesTest {
    @Test
    void getsFirstElement() {
        assertEquals(10, ComplexityExamples.getFirstElement(new int[]{10, 20, 30}));
    }

    @Test
    void rejectsNullOrEmptyArrayForFirstElement() {
        assertThrows(IllegalArgumentException.class,
                () -> ComplexityExamples.getFirstElement(null));
        assertThrows(IllegalArgumentException.class,
                () -> ComplexityExamples.getFirstElement(new int[]{}));
    }

    @Test
    void sumsValuesAndEmptyArray() {
        assertEquals(100L, ComplexityExamples.sum(new int[]{10, 20, 30, 40}));
        assertEquals(0L, ComplexityExamples.sum(new int[]{}));
    }

    @Test
    void rejectsNullArrayForSum() {
        assertThrows(IllegalArgumentException.class, () -> ComplexityExamples.sum(null));
    }

    @Test
    void searchesForTargetOrReturnsMinusOne() {
        assertEquals(2, ComplexityExamples.linearSearch(new int[]{10, 20, 30}, 30));
        assertEquals(-1, ComplexityExamples.linearSearch(new int[]{10, 20, 30}, 99));
        assertEquals(-1, ComplexityExamples.linearSearch(new int[]{}, 99));
    }

    @Test
    void countsOrderedPairs() {
        assertEquals(0L, ComplexityExamples.countOrderedPairs(new int[]{}));
        assertEquals(2L, ComplexityExamples.countOrderedPairs(new int[]{1, 2}));
        assertEquals(12L, ComplexityExamples.countOrderedPairs(new int[]{1, 2, 3, 4}));
    }

    @Test
    void copiesArrayWithoutSharingStorage() {
        int[] input = {1, 2, 3};
        int[] copy = ComplexityExamples.copyArray(input);
        assertArrayEquals(input, copy);
        copy[0] = 99;
        assertEquals(1, input[0]);
    }

    @Test
    void rejectsNullForCopyAndPairCount() {
        assertThrows(IllegalArgumentException.class,
                () -> ComplexityExamples.copyArray(null));
        assertThrows(IllegalArgumentException.class,
                () -> ComplexityExamples.countOrderedPairs(null));
    }
}
