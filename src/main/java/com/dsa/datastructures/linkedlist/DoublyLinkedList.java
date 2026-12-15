package com.dsa.datastructures.linkedlist;

/** Integer doubly linked list with constant-time end operations. */
public final class DoublyLinkedList {
    private Node head, tail; private int size;
    public void addFirst(int v){ Node n=new Node(v, null, head); if(head==null)tail=n; else head.prev=n; head=n; size++; }
    public void addLast(int v){ Node n=new Node(v, tail, null); if(tail==null)head=n; else tail.next=n; tail=n; size++; }
    public int removeFirst(){ empty(); int v=head.value; head=head.next; if(head==null)tail=null; else head.prev=null; size--; return v; }
    public int removeLast(){ empty(); int v=tail.value; tail=tail.prev; if(tail==null)head=null; else tail.next=null; size--; return v; }
    public boolean removeValue(int v){ for(Node n=head;n!=null;n=n.next) if(n.value==v){ if(n==head)removeFirst(); else if(n==tail)removeLast(); else {n.prev.next=n.next;n.next.prev=n.prev;size--;} return true;} return false; }
    public int get(int i){ return node(i).value; }
    public int size(){return size;} public boolean isEmpty(){return size==0;}
    public int[] toArray(){int[] a=new int[size];int i=0;for(Node n=head;n!=null;n=n.next)a[i++]=n.value;return a;}
    private Node node(int i){if(i<0||i>=size)throw new IndexOutOfBoundsException("index: "+i); Node n=head;for(int j=0;j<i;j++)n=n.next;return n;}
    private void empty(){if(isEmpty())throw new IllegalStateException("list is empty");}
    private static final class Node{int value;Node prev,next;Node(int v,Node p,Node n){value=v;prev=p;next=n;}}
}
