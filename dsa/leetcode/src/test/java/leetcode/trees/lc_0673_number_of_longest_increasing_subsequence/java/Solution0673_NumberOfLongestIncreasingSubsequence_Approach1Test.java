package leetcode.trees.lc_0673_number_of_longest_increasing_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0673_NumberOfLongestIncreasingSubsequence_Approach1}.
 * Problem: Number of Longest Increasing Subsequence - https://leetcode.com/problems/number-of-longest-increasing-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0673_NumberOfLongestIncreasingSubsequence_Approach1Test {

    private final Solution0673_NumberOfLongestIncreasingSubsequence_Approach1 solution = new Solution0673_NumberOfLongestIncreasingSubsequence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,4,7]
        // Output: 2
        int[] nums = new int[]{1, 3, 5, 4, 7};
        int expected = 2;

        int actual = solution.findNumberOfLIS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,2]
        // Output: 5
        int[] nums = new int[]{2, 2, 2, 2, 2};
        int expected = 5;

        int actual = solution.findNumberOfLIS(nums);

        assertEquals(expected, actual);
    }
}
