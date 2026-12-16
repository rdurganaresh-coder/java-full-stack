package leetcode.arrays.lc_3139_minimum_cost_to_equalize_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3139_MinimumCostToEqualizeArray}.
 * Problem: Minimum Cost to Equalize Array - https://leetcode.com/problems/minimum-cost-to-equalize-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3139_MinimumCostToEqualizeArrayTest {

    private final Solution3139_MinimumCostToEqualizeArray solution = new Solution3139_MinimumCostToEqualizeArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,1], cost1 = 5, cost2 = 2
        // Output: 15
        int[] nums = new int[]{4, 1};
        int cost1 = 5;
        int cost2 = 2;
        int expected = 15;

        int actual = solution.minCostToEqualizeArray(nums, cost1, cost2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,3,3,5], cost1 = 2, cost2 = 1
        // Output: 6
        int[] nums = new int[]{2, 3, 3, 3, 5};
        int cost1 = 2;
        int cost2 = 1;
        int expected = 6;

        int actual = solution.minCostToEqualizeArray(nums, cost1, cost2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,5,3], cost1 = 1, cost2 = 3
        // Output: 4
        int[] nums = new int[]{3, 5, 3};
        int cost1 = 1;
        int cost2 = 3;
        int expected = 4;

        int actual = solution.minCostToEqualizeArray(nums, cost1, cost2);

        assertEquals(expected, actual);
    }
}
