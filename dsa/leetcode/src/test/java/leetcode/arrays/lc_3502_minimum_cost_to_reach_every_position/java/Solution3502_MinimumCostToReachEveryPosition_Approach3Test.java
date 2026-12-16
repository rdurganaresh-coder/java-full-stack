package leetcode.arrays.lc_3502_minimum_cost_to_reach_every_position.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3502_MinimumCostToReachEveryPosition_Approach3}.
 * Problem: Minimum Cost to Reach Every Position - https://leetcode.com/problems/minimum-cost-to-reach-every-position/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3502_MinimumCostToReachEveryPosition_Approach3Test {

    private final Solution3502_MinimumCostToReachEveryPosition_Approach3 solution = new Solution3502_MinimumCostToReachEveryPosition_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cost = [5,3,4,1,3,2]
        // Output: [5,3,3,1,1,1]
        int[] cost = new int[]{5, 3, 4, 1, 3, 2};
        int[] expected = new int[]{5, 3, 3, 1, 1, 1};

        int[] actual = solution.minCosts(cost);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cost = [1,2,4,6,7]
        // Output: [1,1,1,1,1]
        int[] cost = new int[]{1, 2, 4, 6, 7};
        int[] expected = new int[]{1, 1, 1, 1, 1};

        int[] actual = solution.minCosts(cost);

        assertArrayEquals(expected, actual);
    }
}
