# Java DSA Interview Questions and Answers

## 1. What is Two Sum?

**Answer:** Find two array values whose sum equals the target. Store previously seen values in a `HashMap`; for each value, search for `target - value`.

**Complexity:** O(n) time, O(n) space.

```java
Map<Integer, Integer> seen = new HashMap<>();
for (int i = 0; i < a.length; i++) {
    if (seen.containsKey(target - a[i])) return new int[]{seen.get(target - a[i]), i};
    seen.put(a[i], i);
}
```

## 2. How do you reverse a linked list?

**Answer:** Maintain `previous`, `current`, and `next`. Reverse `current.next` one node at a time.

**Complexity:** O(n) time, O(1) space.

```java
Node previous = null, current = head;
while (current != null) {
    Node next = current.next;
    current.next = previous;
    previous = current;
    current = next;
}
head = previous;
```

## 3. How do you detect a linked-list cycle?

**Answer:** Use Floyd’s slow and fast pointers. If they meet, a cycle exists.

**Complexity:** O(n) time, O(1) space.

## 4. What is the difference between an array and a linked list?

**Answer:** Arrays provide O(1) indexed access but insertion in the middle is O(n). Linked lists provide O(n) access, but insertion after a known node is O(1). Arrays use contiguous memory; linked lists use nodes connected by references.

## 5. How does a stack work?

**Answer:** A stack follows LIFO—last in, first out. `push` adds to the top, `pop` removes the top, and `peek` reads it. These are normally O(1).

## 6. How does a queue work?

**Answer:** A queue follows FIFO—first in, first out. `offer` adds at the rear and `poll` removes from the front. Both are O(1) with a circular buffer or deque.

## 7. What is a hash collision?

**Answer:** A collision occurs when different keys map to the same bucket. Common solutions are separate chaining and open addressing. Java `HashMap` uses buckets and resolves collisions internally.

## 8. What is binary search?

**Answer:** On sorted data, compare the target with the middle value and discard half the search range each time.

**Complexity:** O(log n) time, O(1) iterative space.

```java
int left = 0, right = a.length - 1;
while (left <= right) {
    int mid = left + (right - left) / 2;
    if (a[mid] == target) return mid;
    if (a[mid] < target) left = mid + 1; else right = mid - 1;
}
return -1;
```

## 9. What is the difference between merge sort and quick sort?

**Answer:** Merge sort guarantees O(n log n) time and needs O(n) auxiliary space. Quick sort uses O(log n) average stack space and is usually fast in memory, but its worst case is O(n²) without good pivot selection.

## 10. What is Kadane’s algorithm?

**Answer:** It finds the maximum contiguous subarray sum. At every element, choose between starting a new subarray and extending the current one.

**Complexity:** O(n) time, O(1) space.

## 11. What is a binary search tree?

**Answer:** For every node, values in the left subtree are smaller and values in the right subtree are larger. In-order traversal produces sorted values.

**Complexity:** Search is O(log n) average and O(n) worst case for a skewed tree.

## 12. BFS versus DFS?

**Answer:** BFS explores level by level using a queue and is useful for shortest paths in unweighted graphs. DFS explores deeply using recursion or a stack and is useful for connectivity and backtracking.

## 13. What is dynamic programming?

**Answer:** DP solves overlapping subproblems once and stores their results. Identify a state, transition, base case and computation order. Examples include Climbing Stairs, Coin Change and House Robber.

## 14. How do you check balanced parentheses?

**Answer:** Push opening brackets onto a stack. For every closing bracket, the stack must be non-empty and its top must be the matching opener.

**Complexity:** O(n) time, O(n) space.

## 15. How do you find the longest substring without repeating characters?

**Answer:** Use a sliding window and store the most recent index of each character. Move the left boundary after a repeated character.

**Complexity:** O(n) time, O(k) space where k is the character set size.

## 16. What is the difference between `==` and `.equals()` in Java?

**Answer:** For objects, `==` compares references; `.equals()` compares logical content when the class overrides it. For primitives, `==` compares values.

## 17. Why must `equals()` and `hashCode()` agree?

**Answer:** If two objects are equal, they must return the same hash code. Otherwise hash-based collections may fail to find an equal key.

## 18. What is Big O notation?

**Answer:** Big O describes how time or space grows as input size grows. It ignores constants and lower-order terms; for example, `3n + 5` is O(n).

## 19. How should you approach an unfamiliar coding problem?

**Answer:** Clarify inputs and constraints, create examples, state a brute-force idea, identify the bottleneck, choose a data structure, explain the invariant, code, test edge cases, then give complexity.

## 20. Which edge cases should always be tested?

**Answer:** Empty input, one element, duplicate values, all-negative values, already sorted data, reverse-sorted data, maximum/minimum values, missing answer and invalid indices.

## 21–80. Additional interview answers

21. **ArrayList vs LinkedList?** ArrayList gives fast indexed access; LinkedList is useful for node-based insertion but has slow random access.
22. **HashMap vs TreeMap?** HashMap is unordered with average O(1) lookup; TreeMap keeps sorted keys with O(log n) operations.
23. **HashSet use case?** Store unique values and test membership efficiently.
24. **What is a heap?** A complete tree where each parent obeys a min or max ordering rule.
25. **PriorityQueue in Java?** A heap-backed queue whose head is the smallest element by default.
26. **What is a trie?** A prefix tree for strings; lookup is O(L), where L is word length.
27. **Stable sorting?** Equal elements retain their original relative order; merge sort is commonly stable.
28. **In-place algorithm?** It uses O(1) or small auxiliary memory besides the input.
29. **What is amortized analysis?** Average cost over a sequence of operations; dynamic-array append is O(1) amortized.
30. **What is recursion base case?** The condition that stops recursive calls and prevents infinite recursion.
31. **Tail recursion?** The recursive call is the final operation; Java does not guarantee tail-call optimization.
32. **How reverse an array?** Swap symmetric elements with two pointers in O(n) time and O(1) space.
33. **How remove duplicates from sorted array?** Use a slow write pointer and copy each new value once.
34. **How find a majority element?** Boyer–Moore voting finds a candidate in O(n) time and O(1) space, then verifies it.
35. **Product except self?** Build prefix products from the left and suffix products from the right without division.
36. **Best stock profit?** Track the minimum price so far and maximum difference in one pass.
37. **Rotate an array?** Reverse the whole array, then reverse the two resulting sections.
38. **What is a sliding window?** A moving contiguous range used to avoid repeated subarray work.
39. **What is a prefix sum?** Cumulative totals that answer range-sum queries quickly.
40. **What is a monotonic stack?** A stack kept increasing or decreasing to solve next-greater and histogram problems.
41. **Reverse a queue?** Move items to a stack, then enqueue them back in reverse order.
42. **Min Stack design?** Keep a second stack containing the minimum at each depth.
43. **Deque use case?** Insert and remove efficiently from both ends; useful for sliding-window maximum.
44. **Floyd cycle algorithm?** A slow pointer moves one step and a fast pointer two steps.
45. **Merge two sorted lists?** Compare current nodes and attach the smaller node repeatedly.
46. **Remove nth node from end?** Use two pointers separated by n positions.
47. **Palindrome linked list?** Find the middle, reverse the second half and compare both halves.
48. **What is a sentinel node?** A dummy node that simplifies boundary insertion and removal logic.
49. **Tree height?** The maximum number of edges from root to a leaf; calculate recursively.
50. **Balanced tree?** At every node, left and right subtree heights differ by at most one.
51. **BST validation?** Carry a valid lower and upper range while traversing every node.
52. **Lowest common ancestor?** The deepest node that is an ancestor of both target nodes.
53. **Level-order traversal?** Use a queue and process nodes breadth-first.
54. **Serialize a tree?** Convert structure to a string with null markers so it can be reconstructed.
55. **Tree diameter?** Compute subtree heights and update the best left-height plus right-height at each node.
56. **Graph adjacency list?** Store each vertex’s neighbors; it uses O(V + E) space.
57. **Graph adjacency matrix?** A V×V table with O(1) edge checks but O(V²) space.
58. **Topological sort?** Order directed acyclic graph vertices so every edge points forward.
59. **Detect directed cycle?** Track recursion-stack membership during DFS or use Kahn’s algorithm.
60. **Union-Find?** Maintains disjoint sets using path compression and union by rank.
61. **Dijkstra’s algorithm?** Finds shortest paths with non-negative edge weights using a priority queue.
62. **BFS shortest path?** BFS finds minimum edge count in an unweighted graph.
63. **What is memoization?** Top-down DP that caches recursive subproblem results.
64. **Tabulation?** Bottom-up DP that fills a table from base cases.
65. **0/1 Knapsack?** Choose each item at most once; state tracks item prefix and remaining capacity.
66. **Coin Change?** DP computes the minimum coins for each amount; unreachable states remain infinity.
67. **House Robber?** At each house choose rob current plus i−2 or skip current and keep i−1.
68. **Longest Increasing Subsequence?** DP is O(n²); a tails-array optimization is O(n log n).
69. **Edit Distance?** DP compares insert, delete and replace operations between two strings.
70. **Backtracking?** Build a candidate, recurse, then undo the choice.
71. **Generate permutations?** Swap each candidate into the current position and recurse.
72. **N-Queens?** Place one queen per row while tracking used columns and diagonals.
73. **Word Search?** DFS from each matching cell while marking and unmarking visited cells.
74. **What is divide and conquer?** Split a problem, solve subproblems, then combine results.
75. **Quick-sort worst case?** O(n²), usually caused by repeatedly choosing the smallest or largest pivot.
76. **Merge-sort advantage?** Guaranteed O(n log n) time and stable ordering.
77. **When use binary search?** When the search space is ordered or a monotonic decision condition exists.
78. **How explain complexity?** Count dominant operations as input grows and state auxiliary memory separately.
79. **How handle unclear requirements?** Ask about constraints, mutation, duplicates, ordering and invalid input before coding.
80. **How present a final solution?** Explain intuition, invariant, code, example, edge cases, time and space complexity.
