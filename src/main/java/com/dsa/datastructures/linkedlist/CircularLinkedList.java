package com.dsa.datastructures.linkedlist;

/** Circular singly linked list whose tail points back to head. */
public final class CircularLinkedList {
    private Node tail; private int size;
    public void addLast(int v){Node n=new Node(v);if(tail==null)n.next=n;else{n.next=tail.next;tail.next=n;}tail=n;size++;}
    public void addFirst(int v){addLast(v);tail=tail.next;}
    public int removeFirst(){empty();Node head=tail.next;int v=head.value;if(size==1)tail=null;else tail.next=head.next;size--;return v;}
    public boolean contains(int v){if(isEmpty())return false;Node n=tail.next;do{if(n.value==v)return true;n=n.next;}while(n!=tail.next);return false;}
    public int size(){return size;} public boolean isEmpty(){return size==0;}
    public int[] toArray(){int[] a=new int[size];if(size==0)return a;Node n=tail.next;for(int i=0;i<size;i++){a[i]=n.value;n=n.next;}return a;}
    private void empty(){if(isEmpty())throw new IllegalStateException("list is empty");}
    private static final class Node{int value;Node next;Node(int v){value=v;}}
}
