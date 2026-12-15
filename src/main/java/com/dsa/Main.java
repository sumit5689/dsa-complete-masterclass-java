package com.dsa;

import com.dsa.bigo.ComplexityExamples;
import com.dsa.datastructures.arrays.ArrayOperations;
import com.dsa.datastructures.arrays.DynamicArray;
import com.dsa.datastructures.linkedlist.SinglyLinkedList;
import com.dsa.datastructures.linkedlist.DoublyLinkedList;
import com.dsa.datastructures.linkedlist.CircularLinkedList;
import com.dsa.datastructures.stack.IntStack;
import com.dsa.datastructures.queue.IntQueue;
import com.dsa.datastructures.hashtable.IntHashTable;
import com.dsa.datastructures.trees.BinarySearchTree;
import com.dsa.interview.InterviewProblems;
import java.util.Arrays;

/** Entry point for the DSA Java masterclass. */
public final class Main {
    private Main() {}

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println(" DSA COMPLETE MASTERCLASS - JAVA 21");
        System.out.println("========================================");

        ComplexityExamples.printDemonstration();
        printArrayDemonstration();
        printDynamicArrayDemonstration();
        printLinkedListDemonstration();
        printRemainingDataStructures();
        printInterviewDemonstration();
    }

    private static void printArrayDemonstration() {
        int[] original = {10, 20, 30, 40};
        System.out.println();
        System.out.println("SECTION 2: DATA STRUCTURES - ARRAYS");
        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Insert 15 at index 1: "
                + Arrays.toString(ArrayOperations.insertAt(original, 1, 15)));
        System.out.println("Delete index 2: "
                + Arrays.toString(ArrayOperations.deleteAt(original, 2)));

        int[] working = Arrays.copyOf(original, original.length);
        ArrayOperations.reverseInPlace(working);
        System.out.println("Reverse in place: " + Arrays.toString(working));

        ArrayOperations.rotateRightInPlace(working, 1);
        System.out.println("Rotate right by 1: " + Arrays.toString(working));
        System.out.println("Maximum: " + ArrayOperations.findMaximum(original));
        System.out.println("Original remains unchanged: " + Arrays.toString(original));
    }

    private static void printDynamicArrayDemonstration() {
        DynamicArray numbers = new DynamicArray();
        numbers.add(10);
        numbers.add(20);
        numbers.add(40);
        numbers.insert(2, 30);
        System.out.println();
        System.out.println("SECTION 2: DYNAMIC ARRAY");
        System.out.println("Values: " + Arrays.toString(numbers.toArray()));
        System.out.println("Size/capacity: " + numbers.size() + "/" + numbers.capacity());
        numbers.removeValue(20);
        System.out.println("After removing 20: " + Arrays.toString(numbers.toArray()));
    }

    private static void printLinkedListDemonstration() {
        SinglyLinkedList numbers = new SinglyLinkedList();
        numbers.addLast(10);
        numbers.addLast(30);
        numbers.insert(1, 20);
        System.out.println();
        System.out.println("SECTION 2: SINGLY LINKED LIST");
        System.out.println("Values: " + Arrays.toString(numbers.toArray()));
        numbers.reverse();
        System.out.println("Reversed: " + Arrays.toString(numbers.toArray()));
    }

    private static void printRemainingDataStructures() {
        DoublyLinkedList doubly = new DoublyLinkedList(); doubly.addLast(1); doubly.addLast(2);
        CircularLinkedList circular = new CircularLinkedList(); circular.addLast(3); circular.addLast(4);
        IntStack stack = new IntStack(); stack.push(10); stack.push(20);
        IntQueue queue = new IntQueue(); queue.offer(10); queue.offer(20);
        IntHashTable table = new IntHashTable(); table.put(1, 100);
        BinarySearchTree tree = new BinarySearchTree(); tree.insert(2); tree.insert(1); tree.insert(3);
        System.out.println(); System.out.println("SECTION 2: CORE DATA STRUCTURES");
        System.out.println("Doubly: " + Arrays.toString(doubly.toArray()) + ", Circular: " + Arrays.toString(circular.toArray()));
        System.out.println("Stack pop: " + stack.pop() + ", Queue poll: " + queue.poll());
        System.out.println("Hash key 1: " + table.get(1) + ", BST in-order: " + tree.inOrder());
    }

    private static void printInterviewDemonstration() {
        System.out.println();
        System.out.println("INTERVIEW PRACTICE");
        System.out.println("Two Sum indices: " + Arrays.toString(InterviewProblems.twoSum(new int[] {2, 7, 11, 15}, 9)));
        System.out.println("Balanced brackets: " + InterviewProblems.isBalanced("{[()]}"));
        System.out.println("Maximum subarray sum: " + InterviewProblems.maxSubarraySum(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }
}
