# Interview Questions and Coding Problems

## Practice set

1. **Two Sum:** Given an integer array and target, return two indices whose values add to the target. Use a hash map for O(n) time and O(n) space.
2. **Valid Parentheses:** Determine whether brackets are correctly nested. Use a stack; each closing bracket must match the latest opening bracket.
3. **Maximum Subarray:** Find the largest sum of a non-empty contiguous subarray. Kadane's algorithm runs in O(n) time and O(1) extra space.
4. **First Missing Non-negative:** Find the smallest missing value starting at zero. A hash set gives O(n) expected time and O(n) space.

## हिंदी explanation और interview follow-ups

- **Two Sum:** target में से current value घटाकर complement खोजें। Duplicate values और no-solution case पूछे जा सकते हैं।
- **Valid Parentheses:** stack का top सबसे recent opening bracket होता है। Empty input और mismatched closing bracket edge cases हैं।
- **Maximum Subarray:** current sum को या तो current element से restart करें या previous sum में जोड़ें। सभी negative values का case समझाएँ।
- **First Missing Non-negative:** negative values को ignore करें और zero से candidate बढ़ाएँ। Space-optimized in-place version भी interview में पूछा जा सकता है।

## General interview checklist

1. Clarify constraints and whether input may be mutated.
2. State brute-force approach before optimizing.
3. Explain invariant while coding.
4. Test empty, one-element, duplicate, negative and boundary inputs.
5. Give time and auxiliary-space complexity.

Solutions are in `com.dsa.interview.InterviewProblems` and are covered by JUnit tests.
