package com.dsa.datastructures.linkedlist;

import java.util.Arrays;

/** Educational singly linked list of integers. */
public final class SinglyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    public void addFirst(int value) {
        Node node = new Node(value, head);
        head = node;
        if (size == 0) tail = node;
        size++;
    }

    public void addLast(int value) {
        Node node = new Node(value, null);
        if (size == 0) head = node;
        else tail.next = node;
        tail = node;
        size++;
    }

    public void insert(int index, int value) {
        checkPosition(index);
        if (index == 0) { addFirst(value); return; }
        if (index == size) { addLast(value); return; }
        Node previous = nodeAt(index - 1);
        previous.next = new Node(value, previous.next);
        size++;
    }

    public int get(int index) { return nodeAt(index).value; }

    public void set(int index, int value) { nodeAt(index).value = value; }

    public int removeFirst() {
        checkNotEmpty();
        int value = head.value;
        head = head.next;
        if (--size == 0) tail = null;
        return value;
    }

    public int removeLast() {
        checkNotEmpty();
        if (size == 1) return removeFirst();
        Node previous = nodeAt(size - 2);
        int value = tail.value;
        previous.next = null;
        tail = previous;
        size--;
        return value;
    }

    public boolean removeValue(int value) {
        if (isEmpty()) return false;
        if (head.value == value) { removeFirst(); return true; }
        Node previous = head;
        while (previous.next != null) {
            if (previous.next.value == value) {
                if (previous.next == tail) tail = previous;
                previous.next = previous.next.next;
                size--;
                return true;
            }
            previous = previous.next;
        }
        return false;
    }

    public boolean contains(int value) {
        for (Node current = head; current != null; current = current.next) {
            if (current.value == value) return true;
        }
        return false;
    }

    public void reverse() {
        Node previous = null;
        Node current = head;
        tail = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        head = previous;
    }

    public void clear() { head = null; tail = null; size = 0; }

    public int[] toArray() {
        int[] values = new int[size];
        int i = 0;
        for (Node current = head; current != null; current = current.next) values[i++] = current.value;
        return values;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private Node nodeAt(int index) {
        checkElement(index);
        Node current = head;
        for (int i = 0; i < index; i++) current = current.next;
        return current;
    }

    private void checkElement(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
    }

    private void checkPosition(int index) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
    }

    private void checkNotEmpty() {
        if (isEmpty()) throw new IllegalStateException("list is empty");
    }

    private static final class Node {
        private int value;
        private Node next;
        private Node(int value, Node next) { this.value = value; this.next = next; }
    }
}
