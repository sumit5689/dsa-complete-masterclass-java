package com.dsa.datastructures.arrays;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DynamicArrayTest {
    @Test
    void startsEmptyAndGrowsByDoubling() {
        DynamicArray array = new DynamicArray();
        assertTrue(array.isEmpty());
        assertEquals(2, array.capacity());
        array.add(10);
        array.add(20);
        array.add(30);
        assertEquals(3, array.size());
        assertEquals(4, array.capacity());
        assertArrayEquals(new int[] {10, 20, 30}, array.toArray());
    }

    @Test
    void insertGetAndSetPreserveOrder() {
        DynamicArray array = new DynamicArray();
        array.add(1);
        array.add(3);
        array.insert(1, 2);
        array.set(0, 10);
        assertEquals(2, array.get(1));
        assertArrayEquals(new int[] {10, 2, 3}, array.toArray());
    }

    @Test
    void removeOperationsShiftAndShrink() {
        DynamicArray array = new DynamicArray();
        for (int i = 1; i <= 8; i++) array.add(i);
        assertEquals(8, array.capacity());
        assertEquals(4, array.removeAt(3));
        assertTrue(array.removeValue(8));
        assertFalse(array.removeValue(99));
        array.removeValue(1);
        array.removeValue(2);
        array.removeValue(3);
        array.removeValue(5);
        assertTrue(array.capacity() < 8);
        assertArrayEquals(new int[] {6, 7}, array.toArray());
    }

    @Test
    void containsClearAndMinimumCapacityWork() {
        DynamicArray array = new DynamicArray();
        for (int i = 0; i < 20; i++) array.add(i);
        assertTrue(array.contains(19));
        array.clear();
        assertTrue(array.isEmpty());
        assertEquals(2, array.capacity());
        assertArrayEquals(new int[0], array.toArray());
    }

    @Test
    void invalidIndicesAreRejected() {
        DynamicArray array = new DynamicArray();
        array.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> array.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> array.set(1, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> array.insert(2, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> array.removeAt(1));
    }
}
