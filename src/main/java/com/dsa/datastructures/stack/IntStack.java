package com.dsa.datastructures.stack;

import java.util.ArrayDeque;

/** LIFO stack backed by Java's deque implementation. */
public final class IntStack { private final ArrayDeque<Integer> values=new ArrayDeque<>();
    public void push(int v){values.push(v);} public int pop(){return values.pop();} public int peek(){return values.peek();}
    public int size(){return values.size();} public boolean isEmpty(){return values.isEmpty();}
}
