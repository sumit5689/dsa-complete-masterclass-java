package com.dsa.datastructures.heap;
import java.util.PriorityQueue;
public final class MaxHeap { private final PriorityQueue<Integer> q= new PriorityQueue<>(java.util.Comparator.reverseOrder()); public void add(int v){q.add(v);} public int peek(){return q.element();} public int poll(){return q.remove();} public int size(){return q.size();} }
