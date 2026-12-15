package com.dsa.datastructures.linkedlist;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SinglyLinkedListTest {
    @Test
    void addsAndInsertsMaintainOrder() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(2); list.addFirst(1); list.addLast(4); list.insert(2, 3);
        assertArrayEquals(new int[] {1, 2, 3, 4}, list.toArray());
        assertEquals(4, list.size());
    }

    @Test
    void removesFirstLastAndValue() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1); list.addLast(2); list.addLast(2); list.addLast(3);
        assertEquals(1, list.removeFirst());
        assertTrue(list.removeValue(2));
        assertEquals(3, list.removeLast());
        assertArrayEquals(new int[] {2}, list.toArray());
        assertFalse(list.removeValue(9));
    }

    @Test
    void accessReverseSearchAndClearWork() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(1); list.addLast(2); list.addLast(3);
        assertEquals(2, list.get(1));
        list.set(1, 20); list.reverse();
        assertTrue(list.contains(20));
        assertArrayEquals(new int[] {3, 20, 1}, list.toArray());
        list.clear();
        assertTrue(list.isEmpty());
    }

    @Test
    void validatesIndicesAndEmptyRemovals() {
        SinglyLinkedList list = new SinglyLinkedList();
        assertThrows(IllegalStateException.class, list::removeFirst);
        assertThrows(IllegalStateException.class, list::removeLast);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.insert(1, 1));
    }
}
