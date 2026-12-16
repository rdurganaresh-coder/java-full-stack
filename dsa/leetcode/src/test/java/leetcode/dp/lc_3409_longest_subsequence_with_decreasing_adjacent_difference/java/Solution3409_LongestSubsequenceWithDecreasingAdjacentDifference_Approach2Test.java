package leetcode.dp.lc_3409_longest_subsequence_with_decreasing_adjacent_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2}.
 * Problem: Longest Subsequence With Decreasing Adjacent Difference - https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2Test {

    private final Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2 solution = new Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [16,6,3]
        // Output: 3
        int[] nums = new int[]{16, 6, 3};
        int expected = 3;

        int actual = solution.longestSubsequence(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,5,3,4,2,1]
        // Output: 4
        int[] nums = new int[]{6, 5, 3, 4, 2, 1};
        int expected = 4;

        int actual = solution.longestSubsequence(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,20,10,19,10,20]
        // Output: 5
        int[] nums = new int[]{10, 20, 10, 19, 10, 20};
        int expected = 5;

        int actual = solution.longestSubsequence(nums);

        assertEquals(expected, actual);
    }
}
