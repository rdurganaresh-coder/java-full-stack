package leetcode.dp.lc_0918_maximum_sum_circular_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0918_MaximumSumCircularSubarray_Approach2}.
 * Problem: Maximum Sum Circular Subarray - https://leetcode.com/problems/maximum-sum-circular-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0918_MaximumSumCircularSubarray_Approach2Test {

    private final Solution0918_MaximumSumCircularSubarray_Approach2 solution = new Solution0918_MaximumSumCircularSubarray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-2,3,-2]
        // Output: 3
        int[] nums = new int[]{1, -2, 3, -2};
        int expected = 3;

        int actual = solution.maxSubarraySumCircular(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,-3,5]
        // Output: 10
        int[] nums = new int[]{5, -3, 5};
        int expected = 10;

        int actual = solution.maxSubarraySumCircular(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-3,-2,-3]
        // Output: -2
        int[] nums = new int[]{-3, -2, -3};
        int expected = -2;

        int actual = solution.maxSubarraySumCircular(nums);

        assertEquals(expected, actual);
    }
}
