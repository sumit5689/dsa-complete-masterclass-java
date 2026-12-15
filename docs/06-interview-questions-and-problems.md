# Interview Questions and Coding Problems

## Practice set

1. **Two Sum:** Given an integer array and target, return two indices whose values add to the target. Use a hash map for O(n) time and O(n) space.
2. **Valid Parentheses:** Determine whether brackets are correctly nested. Use a stack; each closing bracket must match the latest opening bracket.
3. **Maximum Subarray:** Find the largest sum of a non-empty contiguous subarray. Kadane's algorithm runs in O(n) time and O(1) extra space.
4. **First Missing Non-negative:** Find the smallest missing value starting at zero. A hash set gives O(n) expected time and O(n) space.
5. **Palindrome / Longest Unique Substring:** Two-pointer comparison and sliding-window patterns for strings.
6. **Binary Search / Merge Sorted Arrays:** Divide-and-conquer search and two-pointer merging.
7. **Move Zeroes:** Stable in-place compaction with O(1) extra space.
8. **Climbing Stairs:** Dynamic programming with rolling state and O(1) space.
9. **Generate Subsets:** Bitmask backtracking-style enumeration with 2^n results.

## हिंदी explanation और interview follow-ups

- **Two Sum:** target में से current value घटाकर complement खोजें। Duplicate values और no-solution case पूछे जा सकते हैं।
- **Valid Parentheses:** stack का top सबसे recent opening bracket होता है। Empty input और mismatched closing bracket edge cases हैं।
- **Maximum Subarray:** current sum को या तो current element से restart करें या previous sum में जोड़ें। सभी negative values का case समझाएँ।
- **First Missing Non-negative:** negative values को ignore करें और zero से candidate बढ़ाएँ। Space-optimized in-place version भी interview में पूछा जा सकता है।
- **Strings:** palindrome में two pointers और unique substring में sliding window explain करें।
- **Binary Search:** sorted input की precondition और midpoint overflow-safe formula बताएं।
- **Dynamic Programming:** state, transition और base case पहले define करें।

## General interview checklist

1. Clarify constraints and whether input may be mutated.
2. State brute-force approach before optimizing.
3. Explain invariant while coding.
4. Test empty, one-element, duplicate, negative and boundary inputs.
5. Give time and auxiliary-space complexity.

The solution bank currently contains 12 problems across hashing, strings, arrays, stacks, searching, merging, sliding window, dynamic programming and subsets. Solutions are in `com.dsa.interview.InterviewProblems` and are covered by JUnit tests.

## Complete interview question bank

### Arrays and strings

1. Two Sum — solved
2. Maximum Subarray — solved
3. First Missing Non-negative — solved
4. Move Zeroes — solved
5. Merge Sorted Arrays — solved
6. Rotate Array
7. Product of Array Except Self
8. Best Time to Buy and Sell Stock
9. Majority Element
10. Longest Consecutive Sequence
11. Valid Anagram
12. Group Anagrams
13. Longest Palindromic Substring
14. Longest Common Prefix
15. Longest Substring Without Repeating Characters — solved

### Linked lists, stacks and queues

16. Reverse a Linked List
17. Detect a Cycle (Floyd's algorithm)
18. Find the Middle Node
19. Merge Two Sorted Linked Lists
20. Remove Nth Node from End
21. Implement a Queue using Stacks
22. Min Stack
23. Next Greater Element
24. Largest Rectangle in Histogram
25. Sliding Window Maximum

### Searching and sorting

26. Binary Search — solved
27. Search in Rotated Sorted Array
28. Find First and Last Position
29. Kth Largest Element
30. Merge Sort
31. Quick Sort
32. Meeting Rooms / Interval Merge

### Trees and graphs

33. In-order, Pre-order and Post-order Traversal
34. Maximum Depth of Binary Tree
35. Validate a Binary Search Tree
36. Lowest Common Ancestor
37. Level-order Traversal
38. Number of Islands
39. Clone Graph
40. Course Schedule / Cycle Detection
41. Shortest Path in an Unweighted Graph

### Recursion, backtracking and dynamic programming

42. Generate Subsets — solved
43. Generate Permutations
44. Combination Sum
45. Word Search
46. N-Queens
47. Climbing Stairs — solved
48. House Robber
49. Coin Change
50. Longest Increasing Subsequence

“Solved” items have executable Java solutions and JUnit coverage in this repository. The remaining items form the ordered practice roadmap so the question bank remains complete without pretending that an unimplemented solution is finished.
