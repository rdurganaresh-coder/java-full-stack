package leetcode.dp.lc_2304_minimum_path_cost_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2304_MinimumPathCostInAGrid}.
 * Problem: Minimum Path Cost in a Grid - https://leetcode.com/problems/minimum-path-cost-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2304_MinimumPathCostInAGridTest {

    private final Solution2304_MinimumPathCostInAGrid solution = new Solution2304_MinimumPathCostInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[5,3],[4,0],[2,1]], moveCost = [[9,8],[1,5],[10,12],[18,6],[2,4],[14,3]]
        // Output: 17
        int[][] grid = new int[][]{{5, 3}, {4, 0}, {2, 1}};
        int[][] moveCost = new int[][]{{9, 8}, {1, 5}, {10, 12}, {18, 6}, {2, 4}, {14, 3}};
        int expected = 17;

        int actual = solution.minPathCost(grid, moveCost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[5,1,2],[4,0,3]], moveCost = [[12,10,15],[20,23,8],[21,7,1],[8,1,13],[9,10,25],[5,3,2]]
        // Output: 6
        int[][] grid = new int[][]{{5, 1, 2}, {4, 0, 3}};
        int[][] moveCost = new int[][]{{12, 10, 15}, {20, 23, 8}, {21, 7, 1}, {8, 1, 13}, {9, 10, 25}, {5, 3, 2}};
        int expected = 6;

        int actual = solution.minPathCost(grid, moveCost);

        assertEquals(expected, actual);
    }
}
