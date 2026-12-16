package leetcode.dp.lc_0746_min_cost_climbing_stairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0746_MinCostClimbingStairs_Approach2}.
 * Problem: Min Cost Climbing Stairs - https://leetcode.com/problems/min-cost-climbing-stairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0746_MinCostClimbingStairs_Approach2Test {

    private final Solution0746_MinCostClimbingStairs_Approach2 solution = new Solution0746_MinCostClimbingStairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [10,15,20]
        // Output: 15
        int[] cost = new int[]{10, 15, 20};
        int expected = 15;

        int actual = solution.minCostClimbingStairs(cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [1,100,1,1,1,100,1,1,100,1]
        // Output: 6
        int[] cost = new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1};
        int expected = 6;

        int actual = solution.minCostClimbingStairs(cost);

        assertEquals(expected, actual);
    }
}
