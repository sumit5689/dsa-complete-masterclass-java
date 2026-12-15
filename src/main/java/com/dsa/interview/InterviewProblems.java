package com.dsa.interview;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Arrays;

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

    public static boolean isPalindrome(String text) { for(int i=0,j=text.length()-1;i<j;i++,j--) if(text.charAt(i)!=text.charAt(j)) return false; return true; }

    public static int longestUniqueSubstring(String text) { HashMap<Character,Integer> last=new HashMap<>(); int start=0,best=0; for(int i=0;i<text.length();i++){char c=text.charAt(i); if(last.containsKey(c)) start=Math.max(start,last.get(c)+1); last.put(c,i); best=Math.max(best,i-start+1);} return best; }

    public static int binarySearch(int[] values,int target) { int left=0,right=values.length-1; while(left<=right){int mid=left+(right-left)/2;if(values[mid]==target)return mid;if(values[mid]<target)left=mid+1;else right=mid-1;} return -1; }

    public static int[] mergeSorted(int[] first,int[] second) { int[] result=new int[first.length+second.length];int i=0,j=0,k=0;while(i<first.length||j<second.length){if(j==second.length||(i<first.length&&first[i]<=second[j]))result[k++]=first[i++];else result[k++]=second[j++];}return result; }

    public static void moveZeroes(int[] values) { int write=0;for(int value:values)if(value!=0)values[write++]=value;while(write<values.length)values[write++]=0; }

    public static int climbStairs(int steps) { if(steps<0)throw new IllegalArgumentException("steps must be non-negative");int a=1,b=1;for(int i=0;i<steps;i++){int next=a+b;a=b;b=next;}return a; }

    public static int[][] generateSubsets(int[] values) { int count=1<<values.length;int[][] result=new int[count][];for(int mask=0;mask<count;mask++){int size=Integer.bitCount(mask),i=0;result[mask]=new int[size];for(int j=0;j<values.length;j++)if((mask&(1<<j))!=0)result[mask][i++]=values[j];}return result; }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') || (open == '[' && close == ']') || (open == '{' && close == '}');
    }
}
