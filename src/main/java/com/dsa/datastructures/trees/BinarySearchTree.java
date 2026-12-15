package com.dsa.datastructures.trees;

import java.util.ArrayList;
import java.util.List;

/** Integer binary search tree with insert, search and traversals. */
public final class BinarySearchTree { private Node root;
    public void insert(int v){root=insert(root,v);} public boolean contains(int v){Node n=root;while(n!=null){if(v==n.v)return true;n=v<n.v?n.left:n.right;}return false;}
    public List<Integer> inOrder(){List<Integer> r=new ArrayList<>();walk(root,r);return r;}
    private Node insert(Node n,int v){if(n==null)return new Node(v);if(v<n.v)n.left=insert(n.left,v);else if(v>n.v)n.right=insert(n.right,v);return n;}
    private void walk(Node n,List<Integer> r){if(n==null)return;walk(n.left,r);r.add(n.v);walk(n.right,r);}
    private static final class Node{int v;Node left,right;Node(int v){this.v=v;}}
}
