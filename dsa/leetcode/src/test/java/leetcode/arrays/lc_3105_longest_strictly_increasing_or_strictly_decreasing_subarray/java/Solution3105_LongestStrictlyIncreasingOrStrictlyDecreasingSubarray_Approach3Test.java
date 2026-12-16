package leetcode.arrays.lc_3105_longest_strictly_increasing_or_strictly_decreasing_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3}.
 * Problem: Longest Strictly Increasing or Strictly Decreasing Subarray - https://leetcode.com/problems/longest-strictly-increasing-or-strictly-decreasing-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3Test {

    private final Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3 solution = new Solution3105_LongestStrictlyIncreasingOrStrictlyDecreasingSubarray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,3,2]
        // Output: 2
        int[] nums = new int[]{1, 4, 3, 3, 2};
        int expected = 2;

        int actual = solution.longestMonotonicSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,3,3]
        // Output: 1
        int[] nums = new int[]{3, 3, 3, 3};
        int expected = 1;

        int actual = solution.longestMonotonicSubarray(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,1]
        // Output: 3
        int[] nums = new int[]{3, 2, 1};
        int expected = 3;

        int actual = solution.longestMonotonicSubarray(nums);

        assertEquals(expected, actual);
    }
}
