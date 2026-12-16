package leetcode.heaps.lc_1438_longest_continuous_subarray_with_absolute_diff_less_than_or_eq.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1}.
 * Problem: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit - https://leetcode.com/problems/longest-continuous-subarray-with-absolute-diff-less-than-or-equal-to-limit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1Test {

    private final Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1 solution = new Solution1438_LongestContinuousSubarrayWithAbsoluteDiffLessThanOrEqualToLi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [8,2,4,7], limit = 4
        // Output: 2
        int[] nums = new int[]{8, 2, 4, 7};
        int limit = 4;
        int expected = 2;

        int actual = solution.longestSubarray(nums, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,1,2,4,7,2], limit = 5
        // Output: 4
        int[] nums = new int[]{10, 1, 2, 4, 7, 2};
        int limit = 5;
        int expected = 4;

        int actual = solution.longestSubarray(nums, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,2,2,2,4,4,2,2], limit = 0
        // Output: 3
        int[] nums = new int[]{4, 2, 2, 2, 4, 4, 2, 2};
        int limit = 0;
        int expected = 3;

        int actual = solution.longestSubarray(nums, limit);

        assertEquals(expected, actual);
    }
}
