package leetcode.arrays.lc_0674_longest_continuous_increasing_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0674_LongestContinuousIncreasingSubsequence_Approach2}.
 * Problem: Longest Continuous Increasing Subsequence - https://leetcode.com/problems/longest-continuous-increasing-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0674_LongestContinuousIncreasingSubsequence_Approach2Test {

    private final Solution0674_LongestContinuousIncreasingSubsequence_Approach2 solution = new Solution0674_LongestContinuousIncreasingSubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,4,7]
        // Output: 3
        int[] nums = new int[]{1, 3, 5, 4, 7};
        int expected = 3;

        int actual = solution.findLengthOfLCIS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,2]
        // Output: 1
        int[] nums = new int[]{2, 2, 2, 2, 2};
        int expected = 1;

        int actual = solution.findLengthOfLCIS(nums);

        assertEquals(expected, actual);
    }
}
