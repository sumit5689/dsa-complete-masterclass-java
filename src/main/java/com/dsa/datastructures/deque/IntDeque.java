package com.dsa.datastructures.deque;
import java.util.ArrayDeque;
public final class IntDeque {private final ArrayDeque<Integer> d=new ArrayDeque<>();public void addFirst(int v){d.addFirst(v);}public void addLast(int v){d.addLast(v);}public int removeFirst(){return d.removeFirst();}public int removeLast(){return d.removeLast();}public int size(){return d.size();}public boolean isEmpty(){return d.isEmpty();}}
