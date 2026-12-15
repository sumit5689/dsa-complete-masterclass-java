# Section 1 — Big O Notation

[Back to project README](../README.md)

## 1.1 What is algorithm analysis?

Algorithm analysis estimates how an algorithm's resource usage changes as the input size grows. We normally study:

- **Time complexity:** how the number of basic operations grows.
- **Auxiliary space complexity:** extra memory used by the algorithm, excluding the input itself unless stated otherwise.

Big O is an asymptotic upper bound. It describes growth for sufficiently large inputs and ignores constant factors and lower-order terms.

**Hindi:** Algorithm analysis ka matlab hai input size badhne par algorithm ka time aur extra memory kaise badhte hain, iska estimate lagana. Big O exact seconds nahi batata; ye growth ka pattern batata hai.

## 1.2 Common complexity classes

| Complexity | Name | Typical pattern | Example |
|---|---|---|---|
| O(1) | Constant | Work stays bounded | Read array element by index |
| O(log n) | Logarithmic | Input/search space shrinks by a constant factor | Repeatedly halve a number; binary search |
| O(n) | Linear | One operation per item | Sum an array; linear search |
| O(n log n) | Linearithmic | Logarithmic work across n levels/items | Efficient comparison sorts such as merge sort |
| O(n²) | Quadratic | Nested pass over pairs | Compare every pair |
| O(2^n) | Exponential | Work roughly doubles per added input element | Naive recursive subset exploration |
| O(n!) | Factorial | Enumerate permutations | Brute-force ordering of n distinct items |

These are common growth families, not a guarantee that every algorithm with a particular structure has that complexity. Always analyze the actual number of operations.

## 1.3 Rules for estimating complexity

1. Drop constant factors: O(3n) becomes O(n).
2. Keep the dominant term: O(n² + n + 10) becomes O(n²).
3. Sequential blocks add: O(n) + O(n) becomes O(n).
4. Nested loops often multiply: n iterations inside n iterations gives O(n²).
5. Repeated halving/doubling often produces O(log n).
6. Track auxiliary memory separately from input memory.

## 1.4 Best, average and worst cases

For linear search on an array of n elements:

- **Best case:** target is at index 0; one comparison, O(1).
- **Average successful case:** assuming the target is equally likely to be at any index, (n + 1) / 2 comparisons, O(n).
- **Worst case:** target is last or absent; n comparisons, O(n).

The code method `linearSearchComparisons` reports the actual comparisons for a given input. This makes the difference visible rather than merely theoretical.

## 1.5 Time and auxiliary space examples

| Java method | Time | Auxiliary space | Why |
|---|---:|---:|---|
| `getFirstElement` | O(1) | O(1) | One indexed read |
| `sum` | O(n) | O(1) | One pass and one accumulator |
| `linearSearch` | O(n) worst | O(1) | At most n comparisons |
| `countOrderedPairs` | O(n²) | O(1) | Two nested loops |
| `countHalvingSteps` | O(log n) | O(1) | Divides input by two each iteration |
| `copyArray` | O(n) | O(n) | Allocates a second array |
| `createSequence` | O(n) | O(n) | Allocates and fills n elements |

**Hindi:** Agar algorithm sirf kuch variables use karta hai, extra space O(1) ho sakta hai. Agar n elements ka naya array banata hai, extra space O(n) hota hai.

## 1.6 Logarithmic dry run

For `countHalvingSteps(32)`:

| Step | Current value | After integer division by 2 |
|---:|---:|---:|
| 1 | 32 | 16 |
| 2 | 16 | 8 |
| 3 | 8 | 4 |
| 4 | 4 | 2 |
| 5 | 2 | 1 |
| 6 | 1 | 0 |

Six iterations are needed. The number of iterations grows logarithmically with the starting value.

## 1.7 Run the code

From the repository root:

```bash
mvn clean test
mvn compile exec:java
```

Main examples live in `src/main/java/com/dsa/bigo/ComplexityExamples.java`.
Tests live in `src/test/java/com/dsa/bigo/ComplexityExamplesTest.java`.

## 1.8 Practice questions

1. What is the time complexity of reading `array[4]`?
2. Why does one loop from 0 to n - 1 take O(n) time?
3. What is the complexity of two nested loops, each running n times?
4. Why does copying an array require O(n) auxiliary space?
5. What is the difference between input space and auxiliary space?
6. In linear search, what are the best and worst cases?
7. Why is repeatedly dividing n by 2 logarithmic?
8. Simplify O(5n² + 3n + 20).

### Answers

1. O(1), assuming a normal array access.
2. It performs a number of iterations proportional to n.
3. O(n²), because the inner loop runs n times for each outer iteration.
4. A second array stores n copied elements.
5. Input space stores the supplied input; auxiliary space is additional memory used by the algorithm.
6. Best O(1); worst O(n).
7. Each iteration reduces the remaining value by a constant factor.
8. O(n²), the dominant term.

## 1.9 Interview checklist

When asked for complexity in an interview:

- Define what n represents.
- State best/average/worst case where relevant.
- Count loops and recursive calls.
- Identify allocations and recursion stack usage.
- Separate time from auxiliary space.
- Explain the reasoning, not just the final Big O expression.

## Completion criteria

Section 1 is considered complete when all examples compile, edge cases are tested, complexity claims are explained, and the Maven test suite passes in CI.
