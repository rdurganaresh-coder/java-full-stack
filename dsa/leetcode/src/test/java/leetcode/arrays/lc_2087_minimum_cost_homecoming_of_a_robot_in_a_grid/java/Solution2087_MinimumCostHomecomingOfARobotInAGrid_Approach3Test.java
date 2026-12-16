package leetcode.arrays.lc_2087_minimum_cost_homecoming_of_a_robot_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3}.
 * Problem: Minimum Cost Homecoming of a Robot in a Grid - https://leetcode.com/problems/minimum-cost-homecoming-of-a-robot-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3Test {

    private final Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3 solution = new Solution2087_MinimumCostHomecomingOfARobotInAGrid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  startPos = [1, 0], homePos = [2, 3], rowCosts = [5, 4, 3], colCosts = [8, 2, 6, 7]
        // Output: 18
        int[] startPos = new int[]{1, 0};
        int[] homePos = new int[]{2, 3};
        int[] rowCosts = new int[]{5, 4, 3};
        int[] colCosts = new int[]{8, 2, 6, 7};
        int expected = 18;

        int actual = solution.minCost(startPos, homePos, rowCosts, colCosts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  startPos = [0, 0], homePos = [0, 0], rowCosts = [5], colCosts = [26]
        // Output: 0
        int[] startPos = new int[]{0, 0};
        int[] homePos = new int[]{0, 0};
        int[] rowCosts = new int[]{5};
        int[] colCosts = new int[]{26};
        int expected = 0;

        int actual = solution.minCost(startPos, homePos, rowCosts, colCosts);

        assertEquals(expected, actual);
    }
}
