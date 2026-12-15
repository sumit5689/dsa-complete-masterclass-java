package com.dsa.interview;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/** Common interview problems solved from scratch for practice. */
public final class InterviewProblems {
    private InterviewProblems() {}

    /** Returns indices of two values adding to target, or {-1, -1}. */
    public static int[] twoSum(int[] values, int target) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            Integer previous = seen.get(target - values[i]);
            if (previous != null) return new int[] {previous, i};
            seen.put(values[i], i);
        }
        return new int[] {-1, -1};
    }

    /** Checks balanced (), [], and {} brackets. */
    public static boolean isBalanced(String text) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') stack.push(c);
            else if (c == ')' || c == ']' || c == '}') {
                if (stack.isEmpty() || !matches(stack.pop(), c)) return false;
            }
        }
        return stack.isEmpty();
    }

    /** Kadane's algorithm: maximum non-empty contiguous subarray sum. */
    public static int maxSubarraySum(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("array must not be empty");
        int best = values[0], current = values[0];
        for (int i = 1; i < values.length; i++) {
            current = Math.max(values[i], current + values[i]);
            best = Math.max(best, current);
        }
        return best;
    }

    /** Finds the first missing non-negative integer in O(n) expected time. */
    public static int firstMissingPositive(int[] values) {
        Set<Integer> present = new HashSet<>();
        for (int value : values) if (value >= 0) present.add(value);
        int candidate = 0;
        while (present.contains(candidate)) candidate++;
        return candidate;
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') || (open == '[' && close == ']') || (open == '{' && close == '}');
    }
}
