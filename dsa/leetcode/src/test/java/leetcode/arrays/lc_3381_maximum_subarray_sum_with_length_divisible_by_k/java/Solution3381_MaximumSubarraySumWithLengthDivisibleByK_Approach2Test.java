package leetcode.arrays.lc_3381_maximum_subarray_sum_with_length_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2}.
 * Problem: Maximum Subarray Sum With Length Divisible by K - https://leetcode.com/problems/maximum-subarray-sum-with-length-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2Test {

    private final Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2 solution = new Solution3381_MaximumSubarraySumWithLengthDivisibleByK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2], k = 1
        // Output: 3
        int[] nums = new int[]{1, 2};
        int k = 1;
        long expected = 3L;

        long actual = solution.maxSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-2,-3,-4,-5], k = 4
        // Output: -10
        int[] nums = new int[]{-1, -2, -3, -4, -5};
        int k = 4;
        long expected = -10L;

        long actual = solution.maxSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [-5,1,2,-3,4], k = 2
        // Output: 4
        int[] nums = new int[]{-5, 1, 2, -3, 4};
        int k = 2;
        long expected = 4L;

        long actual = solution.maxSubarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
