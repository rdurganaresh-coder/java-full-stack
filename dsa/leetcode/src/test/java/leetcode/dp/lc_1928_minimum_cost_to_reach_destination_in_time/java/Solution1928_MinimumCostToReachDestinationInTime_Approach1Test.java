package leetcode.dp.lc_1928_minimum_cost_to_reach_destination_in_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1928_MinimumCostToReachDestinationInTime_Approach1}.
 * Problem: Minimum Cost to Reach Destination in Time - https://leetcode.com/problems/minimum-cost-to-reach-destination-in-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1928_MinimumCostToReachDestinationInTime_Approach1Test {

    private final Solution1928_MinimumCostToReachDestinationInTime_Approach1 solution = new Solution1928_MinimumCostToReachDestinationInTime_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  maxTime = 30, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
        // Output: 11
        int maxTime = 30;
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 10}, {2, 5, 10}, {0, 3, 1}, {3, 4, 10}, {4, 5, 15}};
        int[] passingFees = new int[]{5, 1, 2, 20, 20, 3};
        int expected = 11;

        int actual = solution.minCost(maxTime, edges, passingFees);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  maxTime = 29, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
        // Output: 48
        int maxTime = 29;
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 10}, {2, 5, 10}, {0, 3, 1}, {3, 4, 10}, {4, 5, 15}};
        int[] passingFees = new int[]{5, 1, 2, 20, 20, 3};
        int expected = 48;

        int actual = solution.minCost(maxTime, edges, passingFees);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  maxTime = 25, edges = [[0,1,10],[1,2,10],[2,5,10],[0,3,1],[3,4,10],[4,5,15]], passingFees = [5,1,2,20,20,3]
        // Output: -1
        int maxTime = 25;
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 10}, {2, 5, 10}, {0, 3, 1}, {3, 4, 10}, {4, 5, 15}};
        int[] passingFees = new int[]{5, 1, 2, 20, 20, 3};
        int expected = -1;

        int actual = solution.minCost(maxTime, edges, passingFees);

        assertEquals(expected, actual);
    }
}
