# Section 2 — Data Structures: Arrays

## What is an array?

An array stores a fixed number of elements of the same type. Java arrays are zero-indexed: the first element is at index 0.

**Hindi:** Array ek aisa data structure hai jisme same data type ke elements index ke through store hote hain. Java array ka size create hone ke baad fixed rehta hai.

## Core operations

| Operation | Time | Extra space | Explanation |
|---|---:|---:|---|
| Access by index | O(1) | O(1) | Direct index access |
| Search unsorted array | O(n) | O(1) | May inspect every item |
| Insert at arbitrary index | O(n) | O(n) | New array and element shifting |
| Delete at arbitrary index | O(n) | O(n) | New array and element shifting |
| Reverse in place | O(n) | O(1) | Swap elements from both ends |
| Find maximum | O(n) | O(1) | Scan all values |
| Rotate right in place | O(n) | O(1) | Three in-place reversals |

## Implemented methods

Class: `com.dsa.datastructures.arrays.ArrayOperations`

- `insertAt(array, index, value)` — returns a new array; original remains unchanged.
- `deleteAt(array, index)` — returns a new array; original remains unchanged.
- `reverseInPlace(array)` — reverses the supplied array.
- `findMaximum(array)` — returns the largest element; rejects an empty array.
- `rotateRightInPlace(array, rotations)` — rotates in place and normalizes rotations larger than array length.

## Dry run: insert 15 at index 1

Input: [10, 20, 30]

1. Allocate a new array of length 4.
2. Copy elements before index 1: [10].
3. Place 15 at index 1.
4. Copy the remaining elements after it.

Output: [10, 15, 20, 30]. Original array stays [10, 20, 30].

## Run tests

```bash
mvn clean test
```

## Practice

1. Why is accessing an array element by index O(1)?
2. Why does inserting at index 0 take O(n)?
3. What is the difference between in-place reversal and returning a copied array?
4. How can right rotation be implemented in O(n) time and O(1) extra space?
5. What should happen when deleting from an empty array?

Tests: `src/test/java/com/dsa/datastructures/arrays/ArrayOperationsTest.java`
