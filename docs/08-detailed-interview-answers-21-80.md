# Detailed Interview Answers: 21–80

## 21. ArrayList vs LinkedList

**Answer:** `ArrayList` uses a resizable array, so `get(index)` is O(1). `LinkedList` uses nodes, so indexed access is O(n), but insertion/removal is O(1) when the node position is already known.

**Example:** Use `ArrayList` for frequent reads; use a linked structure when frequent node operations are required.

**Complexity:** ArrayList append is O(1) amortized; LinkedList end insertion is O(1).

## 22. HashMap vs TreeMap

**Answer:** `HashMap` stores keys without sorted order and gives average O(1) lookup. `TreeMap` keeps keys sorted using a balanced tree and gives O(log n) lookup.

**Use:** Choose HashMap for fast membership; choose TreeMap for sorted iteration or range queries.

## 23. What is HashSet used for?

**Answer:** A `HashSet` stores unique values and provides average O(1) `add`, `remove` and `contains`. It automatically ignores duplicate insertions.

**Example:** Add every value from an array to detect duplicates with `if (!set.add(value))`.

## 24. What is a heap?

**Answer:** A heap is a complete binary tree where a parent obeys an ordering rule. In a min-heap the smallest value is at the root; in a max-heap the largest is at the root.

**Complexity:** Peek O(1), insertion and removal O(log n), build heap O(n).

## 25. What is Java PriorityQueue?

**Answer:** `PriorityQueue` is a min-heap by default. `offer` inserts an item and `poll` removes the smallest item.

```java
PriorityQueue<Integer> queue = new PriorityQueue<>();
queue.offer(5); queue.offer(2);
int smallest = queue.poll(); // 2
```

## 26. What is a Trie?

**Answer:** A Trie stores characters along paths and is useful for prefix searches. Searching a word of length L takes O(L), independent of the number of stored words.

**Example:** Words `cat` and `car` share the path `c → a`.

## 27. What is stable sorting?

**Answer:** A stable sort preserves the original order of records with equal keys. This matters when sorting objects first by one field and then by another.

**Example:** Java object sorting can be stable when using the standard list sort implementation.

## 28. What is an in-place algorithm?

**Answer:** It modifies the input using constant or very small extra memory. Reversing an array with two pointers is in-place; merge sort normally is not because it needs a temporary array.

## 29. What is amortized analysis?

**Answer:** It measures average cost over many operations. A dynamic array resize is O(n), but because capacity doubles, a sequence of appends costs O(n) total, or O(1) amortized per append.

## 30. What is a recursion base case?

**Answer:** The base case stops recursion. Without it, calls continue until stack overflow.

```java
int factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }
```

## 31. What is tail recursion?

**Answer:** A recursive call is tail-recursive when no work remains after it returns. Java does not guarantee tail-call optimization, so deep recursion can still overflow the stack.

## 32. How do you reverse an array?

**Answer:** Place one pointer at each end, swap values, and move both pointers inward.

**Complexity:** O(n) time and O(1) extra space.

## 33. Remove duplicates from a sorted array

**Answer:** Use a read pointer and a slow write pointer. Write a value only when it differs from the last written value.

**Complexity:** O(n) time and O(1) space because the array is already sorted.

## 34. Find the majority element

**Answer:** Boyer–Moore voting keeps a candidate and count. Equal values increase count; different values decrease it. Verify the final candidate if a majority is not guaranteed.

**Complexity:** O(n) time and O(1) space.

## 35. Product of array except self

**Answer:** Store prefix products in the result, then multiply by suffix products in a right-to-left pass. This avoids division and handles zero values.

**Complexity:** O(n) time and O(1) extra space excluding the output.

## 36. Best time to buy and sell stock

**Answer:** Track the lowest price seen so far. For every price, calculate the profit from buying at that minimum.

**Complexity:** O(n) time and O(1) space.

## 37. Rotate an array

**Answer:** Normalize k using `k % n`, reverse the whole array, then reverse the first k and remaining sections.

**Complexity:** O(n) time and O(1) space.

## 38. What is a sliding window?

**Answer:** It maintains a contiguous range and moves its boundaries instead of recomputing every range. It is useful for longest substring and fixed-size maximum problems.

**Complexity:** Usually O(n), because each element enters and leaves the window once.

## 39. What is a prefix sum?

**Answer:** `prefix[i]` stores the sum of values before or through index i. A range sum can then be answered by subtracting two prefix values.

**Complexity:** O(n) preprocessing and O(1) per range query.

## 40. What is a monotonic stack?

**Answer:** It keeps values in increasing or decreasing order. When a new value breaks the order, popped elements have found their next greater or smaller value.

**Complexity:** O(n) because every element is pushed and popped at most once.

## 41. How do you reverse a queue?

**Answer:** Remove each queue item into a stack, then push items back into the queue. The stack reverses the order.

**Complexity:** O(n) time and O(n) space.

## 42. How is Min Stack implemented?

**Answer:** Keep a normal stack and a second stack whose top stores the minimum for the current depth. `getMin()` is then O(1).

## 43. What is a deque useful for?

**Answer:** A deque supports insertion and removal at both ends. It is useful for sliding-window maximum, where smaller values at the back can be discarded.

## 44. Explain Floyd cycle detection

**Answer:** Slow moves one node and fast moves two. If they meet, a cycle exists; if fast reaches null, the list is acyclic.

**Complexity:** O(n) time and O(1) space.

## 45. Merge two sorted linked lists

**Answer:** Compare the current nodes, attach the smaller one, and advance that list. A dummy head simplifies the first insertion.

**Complexity:** O(m+n) time and O(1) extra space.

## 46. Remove nth node from the end

**Answer:** Move a fast pointer n nodes ahead, then move fast and slow together. When fast reaches the end, slow is before the node to remove.

**Complexity:** O(n) time and O(1) space.

## 47. Check palindrome linked list

**Answer:** Find the middle with slow/fast pointers, reverse the second half, and compare both halves node by node.

**Complexity:** O(n) time and O(1) extra space.

## 48. What is a sentinel node?

**Answer:** A dummy node placed before the real head. It removes special cases when inserting or deleting the first node.

## 49. Find tree height

**Answer:** The height of an empty tree is -1 or 0 depending on convention. Otherwise height is one plus the maximum height of the two children.

**Complexity:** O(n) time and O(h) recursion space.

## 50. What is a balanced tree?

**Answer:** A tree is height-balanced when the height difference between left and right subtrees is at most one at every node. Balance keeps operations close to O(log n).

## 51. Validate a BST

**Answer:** Traverse with an allowed lower and upper range. Every node must lie strictly inside its range; update the range when moving left or right.

**Complexity:** O(n) time and O(h) space.

## 52. Lowest common ancestor

**Answer:** The LCA is the deepest node that contains both targets in its subtree. In a BST, compare both values with the current node to choose a direction.

## 53. Level-order traversal

**Answer:** Put the root in a queue, repeatedly remove one node, record it, and enqueue its children. This visits the tree level by level.

**Complexity:** O(n) time and O(w) queue space, where w is maximum width.

## 54. Serialize a tree

**Answer:** Write values in preorder and include a marker for null children. During deserialization, read the sequence in the same order and rebuild the links.

## 55. Tree diameter

**Answer:** At each node, calculate left and right heights. The path through that node has length `leftHeight + rightHeight`; keep the maximum globally.

## 56. Adjacency list

**Answer:** Store a list of neighbors for every vertex. It is memory-efficient for sparse graphs.

**Complexity:** O(V+E) space and O(degree(v)) neighbor iteration.

## 57. Adjacency matrix

**Answer:** Store edges in a V×V table. Edge existence is O(1), but memory is O(V²), so it is best for dense graphs.

## 58. Topological sort

**Answer:** It orders a directed acyclic graph so every prerequisite appears before its dependent. Kahn’s algorithm repeatedly removes zero-indegree vertices.

**Complexity:** O(V+E) time.

## 59. Detect a directed cycle

**Answer:** DFS uses three states: unvisited, visiting and completed. Reaching a visiting node means a back edge and therefore a cycle.

## 60. Union-Find

**Answer:** Disjoint Set Union tracks connected components. Path compression and union by rank make operations almost constant amortized time.

## 61. Dijkstra’s algorithm

**Answer:** Repeatedly finalize the unvisited vertex with the smallest known distance and relax its outgoing edges. It requires non-negative edge weights.

**Complexity:** O((V+E) log V) with a binary heap.

## 62. BFS shortest path

**Answer:** BFS explores all vertices at distance d before distance d+1, so the first visit gives the shortest number of edges in an unweighted graph.

## 63. Memoization

**Answer:** Memoization is top-down dynamic programming. Cache a recursive result before returning so repeated subproblems are solved once.

## 64. Tabulation

**Answer:** Tabulation is bottom-up dynamic programming. Fill a table from known base cases until the target state is reached.

## 65. 0/1 Knapsack

**Answer:** For every item, choose either skip or take it if capacity allows. The state is usually `(itemIndex, remainingCapacity)`.

**Complexity:** O(nC) time and O(C) optimized space.

## 66. Coin Change

**Answer:** Let `dp[x]` be the minimum coins needed for amount x. For every coin, update `dp[x] = min(dp[x], dp[x-coin] + 1)`.

## 67. House Robber

**Answer:** Adjacent houses cannot both be robbed. At each house choose the maximum of skipping it or taking it plus the best result two positions back.

**Complexity:** O(n) time and O(1) space.

## 68. Longest Increasing Subsequence

**Answer:** The O(n²) DP checks every earlier smaller value. An optimized tails array uses binary search and runs in O(n log n).

## 69. Edit Distance

**Answer:** `dp[i][j]` is the minimum edits to convert the first i characters into the first j. Choices are insert, delete or replace.

## 70. What is backtracking?

**Answer:** Backtracking makes a choice, explores recursively, then undoes that choice. It is used for permutations, combinations, N-Queens and word search.

## 71. Generate permutations

**Answer:** Fix one position at a time by swapping each remaining value into it, recurse, then swap back.

**Complexity:** O(n·n!) time to output all permutations.

## 72. N-Queens

**Answer:** Place one queen per row and reject positions sharing a column, main diagonal or anti-diagonal. Backtrack after exploring each valid placement.

## 73. Word Search

**Answer:** Start DFS at every matching cell. Mark a cell visited, explore four directions, then unmark it when returning.

**Complexity:** O(rows·cols·4^wordLength) worst case.

## 74. Divide and conquer

**Answer:** Divide the input into smaller independent parts, solve each part, and combine the results. Merge sort and binary search use this pattern.

## 75. Quick-sort worst case

**Answer:** If each pivot creates partitions of size n-1 and 0, recurrence becomes O(n²). Randomized or median-based pivots reduce the chance.

## 76. Merge-sort advantage

**Answer:** Merge sort always runs in O(n log n), is stable, and works well for linked lists and external sorting. Its tradeoff is O(n) auxiliary memory for arrays.

## 77. When use binary search?

**Answer:** Use it when data is sorted or when a yes/no condition is monotonic. The search range must shrink reliably after each comparison.

## 78. How explain complexity?

**Answer:** Identify the dominant loop or recurrence, ignore constants, and state auxiliary memory separately. Mention average and worst case when they differ.

## 79. How handle unclear requirements?

**Answer:** Ask about input size, duplicates, ordering, mutation, invalid input and expected output. These constraints determine the correct algorithm.

## 80. How present a final solution?

**Answer:** Explain the intuition first, state the invariant, walk through a small example, write readable code, test edge cases, then give time and space complexity.
