package leetcode.graphs.lc_1584_min_cost_to_connect_all_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1584_MinCostToConnectAllPoints_Approach1}.
 * Problem: Min Cost to Connect All Points - https://leetcode.com/problems/min-cost-to-connect-all-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1584_MinCostToConnectAllPoints_Approach1Test {

    private final Solution1584_MinCostToConnectAllPoints_Approach1 solution = new Solution1584_MinCostToConnectAllPoints_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[0,0],[2,2],[3,10],[5,2],[7,0]]
        // Output: 20
        int[][] points = new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}};
        int expected = 20;

        int actual = solution.minCostConnectPoints(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[3,12],[-2,5],[-4,1]]
        // Output: 18
        int[][] points = new int[][]{{3, 12}, {-2, 5}, {-4, 1}};
        int expected = 18;

        int actual = solution.minCostConnectPoints(points);

        assertEquals(expected, actual);
    }
}
