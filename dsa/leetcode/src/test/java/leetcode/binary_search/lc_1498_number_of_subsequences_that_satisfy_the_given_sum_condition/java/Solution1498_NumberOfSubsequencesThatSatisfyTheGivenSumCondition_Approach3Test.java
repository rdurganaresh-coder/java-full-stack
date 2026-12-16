package leetcode.binary_search.lc_1498_number_of_subsequences_that_satisfy_the_given_sum_condition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3}.
 * Problem: Number of Subsequences That Satisfy the Given Sum Condition - https://leetcode.com/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3Test {

    private final Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3 solution = new Solution1498_NumberOfSubsequencesThatSatisfyTheGivenSumCondition_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,6,7], target = 9
        // Output: 4
        int[] nums = new int[]{3, 5, 6, 7};
        int target = 9;
        int expected = 4;

        int actual = solution.numSubseq(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,6,8], target = 10
        // Output: 6
        int[] nums = new int[]{3, 3, 6, 8};
        int target = 10;
        int expected = 6;

        int actual = solution.numSubseq(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,3,3,4,6,7], target = 12
        // Output: 61
        int[] nums = new int[]{2, 3, 3, 4, 6, 7};
        int target = 12;
        int expected = 61;

        int actual = solution.numSubseq(nums, target);

        assertEquals(expected, actual);
    }
}
