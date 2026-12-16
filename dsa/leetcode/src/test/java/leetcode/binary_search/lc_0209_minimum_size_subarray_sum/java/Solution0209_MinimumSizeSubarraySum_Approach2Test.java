package leetcode.binary_search.lc_0209_minimum_size_subarray_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0209_MinimumSizeSubarraySum_Approach2}.
 * Problem: Minimum Size Subarray Sum - https://leetcode.com/problems/minimum-size-subarray-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0209_MinimumSizeSubarraySum_Approach2Test {

    private final Solution0209_MinimumSizeSubarraySum_Approach2 solution = new Solution0209_MinimumSizeSubarraySum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 7, nums = [2,3,1,2,4,3]
        // Output: 2
        int target = 7;
        int[] nums = new int[]{2, 3, 1, 2, 4, 3};
        int expected = 2;

        int actual = solution.minSubArrayLen(target, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 4, nums = [1,4,4]
        // Output: 1
        int target = 4;
        int[] nums = new int[]{1, 4, 4};
        int expected = 1;

        int actual = solution.minSubArrayLen(target, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = 11, nums = [1,1,1,1,1,1,1,1]
        // Output: 0
        int target = 11;
        int[] nums = new int[]{1, 1, 1, 1, 1, 1, 1, 1};
        int expected = 0;

        int actual = solution.minSubArrayLen(target, nums);

        assertEquals(expected, actual);
    }
}
