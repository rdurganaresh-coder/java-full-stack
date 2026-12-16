package leetcode.dp.lc_3500_minimum_cost_to_divide_array_into_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1}.
 * Problem: Minimum Cost to Divide Array Into Subarrays - https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1Test {

    private final Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1 solution = new Solution3500_MinimumCostToDivideArrayIntoSubarrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,4], cost = [4,6,6], k = 1
        // Output: 110
        int[] nums = new int[]{3, 1, 4};
        int[] cost = new int[]{4, 6, 6};
        int k = 1;
        long expected = 110L;

        long actual = solution.minimumCost(nums, cost, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,8,5,1,14,2,2,12,1], cost = [7,2,8,4,2,2,1,1,2], k = 7
        // Output: 985
        int[] nums = new int[]{4, 8, 5, 1, 14, 2, 2, 12, 1};
        int[] cost = new int[]{7, 2, 8, 4, 2, 2, 1, 1, 2};
        int k = 7;
        long expected = 985L;

        long actual = solution.minimumCost(nums, cost, k);

        assertEquals(expected, actual);
    }
}
