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
