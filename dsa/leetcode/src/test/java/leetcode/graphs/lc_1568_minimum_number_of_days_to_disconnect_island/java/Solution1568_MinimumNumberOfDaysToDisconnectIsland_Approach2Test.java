package leetcode.graphs.lc_1568_minimum_number_of_days_to_disconnect_island.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2}.
 * Problem: Minimum Number of Days to Disconnect Island - https://leetcode.com/problems/minimum-number-of-days-to-disconnect-island/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2Test {

    private final Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2 solution = new Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 1, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}};
        int expected = 2;

        int actual = solution.minDays(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1]]
        // Output: 2
        int[][] grid = new int[][]{{1, 1}};
        int expected = 2;

        int actual = solution.minDays(grid);

        assertEquals(expected, actual);
    }
}
