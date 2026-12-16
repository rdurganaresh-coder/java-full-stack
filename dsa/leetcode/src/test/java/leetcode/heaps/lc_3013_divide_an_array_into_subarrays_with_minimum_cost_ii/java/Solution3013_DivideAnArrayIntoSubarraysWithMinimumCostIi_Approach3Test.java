package leetcode.heaps.lc_3013_divide_an_array_into_subarrays_with_minimum_cost_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3}.
 * Problem: Divide an Array Into Subarrays With Minimum Cost II - https://leetcode.com/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3Test {

    private final Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3 solution = new Solution3013_DivideAnArrayIntoSubarraysWithMinimumCostIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,6,4,2], k = 3, dist = 3
        // Output: 5
        int[] nums = new int[]{1, 3, 2, 6, 4, 2};
        int k = 3;
        int dist = 3;
        long expected = 5L;

        long actual = solution.minimumCost(nums, k, dist);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,1,2,2,2,1], k = 4, dist = 3
        // Output: 15
        int[] nums = new int[]{10, 1, 2, 2, 2, 1};
        int k = 4;
        int dist = 3;
        long expected = 15L;

        long actual = solution.minimumCost(nums, k, dist);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,8,18,9], k = 3, dist = 1
        // Output: 36
        int[] nums = new int[]{10, 8, 18, 9};
        int k = 3;
        int dist = 1;
        long expected = 36L;

        long actual = solution.minimumCost(nums, k, dist);

        assertEquals(expected, actual);
    }
}
