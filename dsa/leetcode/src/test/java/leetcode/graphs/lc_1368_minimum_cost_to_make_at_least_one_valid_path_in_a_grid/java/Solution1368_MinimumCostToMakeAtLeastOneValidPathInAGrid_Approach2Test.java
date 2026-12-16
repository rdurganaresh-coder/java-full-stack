package leetcode.graphs.lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2}.
 * Problem: Minimum Cost to Make at Least One Valid Path in a Grid - https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2Test {

    private final Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2 solution = new Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1,1,1],[2,2,2,2],[1,1,1,1],[2,2,2,2]]
        // Output: 3
        int[][] grid = new int[][]{{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}};
        int expected = 3;

        int actual = solution.minCost(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,1,3],[3,2,2],[1,1,4]]
        // Output: 0
        int[][] grid = new int[][]{{1, 1, 3}, {3, 2, 2}, {1, 1, 4}};
        int expected = 0;

        int actual = solution.minCost(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[1,2],[4,3]]
        // Output: 1
        int[][] grid = new int[][]{{1, 2}, {4, 3}};
        int expected = 1;

        int actual = solution.minCost(grid);

        assertEquals(expected, actual);
    }
}
