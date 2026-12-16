package leetcode.arrays.lc_0815_bus_routes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0815_BusRoutes_Approach1}.
 * Problem: Bus Routes - https://leetcode.com/problems/bus-routes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0815_BusRoutes_Approach1Test {

    private final Solution0815_BusRoutes_Approach1 solution = new Solution0815_BusRoutes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  routes = [[1,2,7],[3,6,7]], source = 1, target = 6
        // Output: 2
        int[][] routes = new int[][]{{1, 2, 7}, {3, 6, 7}};
        int source = 1;
        int target = 6;
        int expected = 2;

        int actual = solution.numBusesToDestination(routes, source, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  routes = [[7,12],[4,5,15],[6],[15,19],[9,12,13]], source = 15, target = 12
        // Output: -1
        int[][] routes = new int[][]{{7, 12}, {4, 5, 15}, {6}, {15, 19}, {9, 12, 13}};
        int source = 15;
        int target = 12;
        int expected = -1;

        int actual = solution.numBusesToDestination(routes, source, target);

        assertEquals(expected, actual);
    }
}
