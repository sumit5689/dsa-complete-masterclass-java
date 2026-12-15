package com.dsa.datastructures.hashtable;

import java.util.HashMap;

/** Simple integer key/value table for the data-structures section. */
public final class IntHashTable { private final HashMap<Integer,Integer> values=new HashMap<>();
    public void put(int k,int v){values.put(k,v);} public int get(int k){if(!values.containsKey(k))throw new IllegalArgumentException("missing key: "+k);return values.get(k);}
    public boolean containsKey(int k){return values.containsKey(k);} public int size(){return values.size();} public void remove(int k){values.remove(k);} public void clear(){values.clear();}
}
