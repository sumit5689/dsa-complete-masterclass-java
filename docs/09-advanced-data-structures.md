# Advanced Data Structures

This completes the advanced data-structure set: Min Heap, Trie, AVL Tree, Graph, Union-Find and Deque.

Heap priority access: `add` and `poll` are O(log n), `peek` is O(1). Trie word/prefix lookup is O(L). AVL search and insertion are O(log n). Graph BFS is O(V + E). Union-Find uses path compression and union by rank for nearly O(1) amortized operations. Deque operations at both ends are O(1).

हिंदी में: Heap priority-based access देता है, Trie prefixes के लिए उपयोगी है, AVL tree BST को balanced रखता है, Graph vertices और edges represent करता है, Union-Find components जोड़ता है, और Deque दोनों ends से insertion/removal देता है।

Dry run: heap में `4, 1, 3` डालने पर `poll()` पहले `1` देता है। `union(0,1)` और `union(1,2)` के बाद 0 और 2 connected हैं। Graph edges `0-1-2` पर BFS from 0 का result `[0,1,2]` है।
