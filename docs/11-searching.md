# Section 3 — Searching Algorithms

## 3.1 Linear search

Linear search checks values from left to right until it finds the target. It works on unsorted data.

**Hindi:** Linear search array ke har element ko sequentially check karta hai, isliye sorted input zaroori nahi hai.

**Complexity:** Best O(1), average/worst O(n), space O(1).

## 3.2 Binary search

Binary search requires sorted data. It compares the middle element and discards the half that cannot contain the target.

**Dry run:** For `[1, 3, 5, 7, 9]` and target `7`, middle is `5`; search the right half `[7, 9]`; middle becomes `7`, so index 3 is returned.

**Hindi:** Har comparison ke baad search range aadha ho jata hai, isliye time O(log n) hota hai.

## 3.3 First and last occurrence

When duplicates exist, normal binary search may return any matching index. To find the first occurrence, continue left after a match; to find the last, continue right.

## 3.4 Search in a rotated sorted array

At least one half remains sorted. Identify the sorted half, check whether the target lies inside it, and discard the other half.

**Complexity:** O(log n) time and O(1) space.

## 3.5 Edge cases

- Empty array returns `-1`.
- One-element array is checked correctly.
- Missing target returns `-1`.
- Binary-search input must be sorted.
- Duplicate handling is explicitly defined for first/last occurrence.

## 3.6 Java implementation and tests

Implementation: `com.dsa.searching.SearchAlgorithms`.

Tests: `com.dsa.searching.SearchAlgorithmsTest`.

Run with:

```bash
mvn clean test
```

## Practice questions

1. Why does binary search require sorted input?
2. What is the difference between linear and binary search?
3. How do you find the first occurrence among duplicates?
4. How can binary search be applied to a rotated sorted array?

### Answers

1. Sorting makes it possible to discard half the search range after each comparison.
2. Linear search is O(n) and works on unsorted data; binary search is O(log n) but needs sorted data.
3. Save the match and continue searching the left half.
4. Detect which half is sorted, then determine whether the target belongs to that half.
