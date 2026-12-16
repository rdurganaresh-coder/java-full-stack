package leetcode.heaps.lc_0862_shortest_subarray_with_sum_at_least_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3}.
 * Problem: Shortest Subarray with Sum at Least K - https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3Test {

    private final Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3 solution = new Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1], k = 1
        // Output: 1
        int[] nums = new int[]{1};
        int targetSum = 1;
        int expected = 1;

        int actual = solution.shortestSubarray(nums, targetSum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2], k = 4
        // Output: -1
        int[] nums = new int[]{1, 2};
        int targetSum = 4;
        int expected = -1;

        int actual = solution.shortestSubarray(nums, targetSum);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,-1,2], k = 3
        // Output: 3
        int[] nums = new int[]{2, -1, 2};
        int targetSum = 3;
        int expected = 3;

        int actual = solution.shortestSubarray(nums, targetSum);

        assertEquals(expected, actual);
    }
}
