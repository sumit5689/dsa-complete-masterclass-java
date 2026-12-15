package com.dsa.datastructures.arrays;

import java.util.Arrays;

/** A small educational resizable array backed by an int[]. */
public final class DynamicArray {
    private static final int MIN_CAPACITY = 2;

    private int[] elements;
    private int size;

    public DynamicArray() {
        elements = new int[MIN_CAPACITY];
    }

    public void add(int value) {
        insert(size, value);
    }

    public void insert(int index, int value) {
        checkPositionIndex(index);
        ensureCapacity(size + 1);
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = value;
        size++;
    }

    public int get(int index) {
        checkElementIndex(index);
        return elements[index];
    }

    public void set(int index, int value) {
        checkElementIndex(index);
        elements[index] = value;
    }

    public int removeAt(int index) {
        checkElementIndex(index);
        int removed = elements[index];
        int moved = size - index - 1;
        if (moved > 0) {
            System.arraycopy(elements, index + 1, elements, index, moved);
        }
        elements[--size] = 0;
        shrinkIfSparse();
        return removed;
    }

    public boolean removeValue(int value) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == value) {
                removeAt(i);
                return true;
            }
        }
        return false;
    }

    public boolean contains(int value) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == value) {
                return true;
            }
        }
        return false;
    }

    public void clear() {
        Arrays.fill(elements, 0, size, 0);
        size = 0;
        if (elements.length != MIN_CAPACITY) {
            elements = new int[MIN_CAPACITY];
        }
    }

    public int[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void ensureCapacity(int requiredCapacity) {
        if (requiredCapacity <= elements.length) {
            return;
        }
        int newCapacity = Math.max(requiredCapacity, elements.length * 2);
        elements = Arrays.copyOf(elements, newCapacity);
    }

    private void shrinkIfSparse() {
        if (elements.length > MIN_CAPACITY && size <= elements.length / 4) {
            int newCapacity = Math.max(MIN_CAPACITY, elements.length / 2);
            elements = Arrays.copyOf(elements, Math.max(newCapacity, size));
        }
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }
    }
}
