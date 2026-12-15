package com.dsa.interview;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class InterviewProblemsTest {
    @Test void twoSumFindsPairOrReportsMissing(){assertArrayEquals(new int[]{0,1},InterviewProblems.twoSum(new int[]{2,7,11,15},9));assertArrayEquals(new int[]{-1,-1},InterviewProblems.twoSum(new int[]{1,2},8));}
    @Test void bracketsAreValidated(){assertTrue(InterviewProblems.isBalanced("{[()] }".replace(" ","")));assertFalse(InterviewProblems.isBalanced("([)]"));assertFalse(InterviewProblems.isBalanced("("));}
    @Test void maxSubarrayAndMissingNumberWork(){assertEquals(6,InterviewProblems.maxSubarraySum(new int[]{-2,1,-3,4,-1,2,1,-5,4}));assertEquals(3,InterviewProblems.firstMissingPositive(new int[]{0,1,2,4}));assertThrows(IllegalArgumentException.class,()->InterviewProblems.maxSubarraySum(new int[0]));}
    @Test void stringsAndArraysCoverCommonPatterns(){assertTrue(InterviewProblems.isPalindrome("level"));assertFalse(InterviewProblems.isPalindrome("java"));assertEquals(3,InterviewProblems.longestUniqueSubstring("abcabcbb"));int[] a={0,1,0,3,12};InterviewProblems.moveZeroes(a);assertArrayEquals(new int[]{1,3,12,0,0},a);}
    @Test void searchingMergingAndDynamicProgrammingWork(){assertEquals(3,InterviewProblems.binarySearch(new int[]{1,3,5,7,9},7));assertEquals(-1,InterviewProblems.binarySearch(new int[]{1,3},2));assertArrayEquals(new int[]{1,2,3,4,5},InterviewProblems.mergeSorted(new int[]{1,3,5},new int[]{2,4}));assertEquals(8,InterviewProblems.climbStairs(5));assertEquals(4,InterviewProblems.generateSubsets(new int[]{1,2}).length);}
}
