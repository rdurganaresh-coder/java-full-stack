package leetcode.stacks_queues.lc_3430_maximum_and_minimum_sums_of_at_most_size_k_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3}.
 * Problem: Maximum and Minimum Sums of at Most Size K Subarrays - https://leetcode.com/problems/maximum-and-minimum-sums-of-at-most-size-k-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3Test {

    private final Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3 solution = new Solution3430_MaximumAndMinimumSumsOfAtMostSizeKSubarrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 2
        // Output: 20
        int[] nums = new int[]{1, 2, 3};
        int k = 2;
        long expected = 20L;

        long actual = solution.minMaxSubarraySum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,-3,1], k = 2
        // Output: -6
        int[] nums = new int[]{1, -3, 1};
        int k = 2;
        long expected = -6L;

        long actual = solution.minMaxSubarraySum(nums, k);

        assertEquals(expected, actual);
    }
}
