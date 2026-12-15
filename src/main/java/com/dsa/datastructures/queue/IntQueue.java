package com.dsa.datastructures.queue;

import java.util.ArrayDeque;

/** FIFO queue backed by Java's deque implementation. */
public final class IntQueue { private final ArrayDeque<Integer> values=new ArrayDeque<>();
    public void offer(int v){values.offer(v);} public int poll(){return values.remove();} public int peek(){return values.element();}
    public int size(){return values.size();} public boolean isEmpty(){return values.isEmpty();}
}
