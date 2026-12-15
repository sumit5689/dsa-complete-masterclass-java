package com.dsa.interview;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

class InterviewProblemsTest {
    @Test void twoSumFindsPairOrReportsMissing(){assertArrayEquals(new int[]{0,1},InterviewProblems.twoSum(new int[]{2,7,11,15},9));assertArrayEquals(new int[]{-1,-1},InterviewProblems.twoSum(new int[]{1,2},8));}
    @Test void bracketsAreValidated(){assertTrue(InterviewProblems.isBalanced("{[()] }".replace(" ","")));assertFalse(InterviewProblems.isBalanced("([)]"));assertFalse(InterviewProblems.isBalanced("("));}
    @Test void maxSubarrayAndMissingNumberWork(){assertEquals(6,InterviewProblems.maxSubarraySum(new int[]{-2,1,-3,4,-1,2,1,-5,4}));assertEquals(3,InterviewProblems.firstMissingPositive(new int[]{0,1,2,4}));assertThrows(IllegalArgumentException.class,()->InterviewProblems.maxSubarraySum(new int[0]));}
}
