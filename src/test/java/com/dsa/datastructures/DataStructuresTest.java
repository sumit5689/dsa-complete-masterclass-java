package com.dsa.datastructures;

import static org.junit.jupiter.api.Assertions.*;
import com.dsa.datastructures.linkedlist.*;
import com.dsa.datastructures.stack.IntStack;
import com.dsa.datastructures.queue.IntQueue;
import com.dsa.datastructures.hashtable.IntHashTable;
import com.dsa.datastructures.trees.BinarySearchTree;
import org.junit.jupiter.api.Test;

class DataStructuresTest {
    @Test void linkedListsWork(){DoublyLinkedList d=new DoublyLinkedList();d.addLast(2);d.addFirst(1);d.addLast(3);assertArrayEquals(new int[]{1,2,3},d.toArray());assertEquals(1,d.removeFirst());assertEquals(3,d.removeLast());CircularLinkedList c=new CircularLinkedList();c.addFirst(2);c.addFirst(1);c.addLast(3);assertArrayEquals(new int[]{1,2,3},c.toArray());assertEquals(1,c.removeFirst());}
    @Test void stackAndQueueHaveCorrectOrder(){IntStack s=new IntStack();s.push(1);s.push(2);assertEquals(2,s.pop());IntQueue q=new IntQueue();q.offer(1);q.offer(2);assertEquals(1,q.poll());assertEquals(1,q.size());}
    @Test void hashTableAndTreeWork(){IntHashTable h=new IntHashTable();h.put(7,70);h.put(7,77);assertEquals(77,h.get(7));assertTrue(h.containsKey(7));BinarySearchTree t=new BinarySearchTree();for(int v:new int[]{4,2,6,1,3,5,7})t.insert(v);assertTrue(t.contains(5));assertEquals(java.util.List.of(1,2,3,4,5,6,7),t.inOrder());}
    @Test void emptyOperationsAreValidated(){IntStack s=new IntStack();assertThrows(java.util.NoSuchElementException.class,s::pop);IntQueue q=new IntQueue();assertThrows(java.util.NoSuchElementException.class,q::poll);DoublyLinkedList d=new DoublyLinkedList();assertThrows(IllegalStateException.class,d::removeLast);}
}
