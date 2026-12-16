package leetcode.graphs.lc_2577_minimum_time_to_visit_a_cell_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2577_MinimumTimeToVisitACellInAGrid}.
 * Problem: Minimum Time to Visit a Cell In a Grid - https://leetcode.com/problems/minimum-time-to-visit-a-cell-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2577_MinimumTimeToVisitACellInAGridTest {

    private final Solution2577_MinimumTimeToVisitACellInAGrid solution = new Solution2577_MinimumTimeToVisitACellInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]]
        // Output: 7
        int[][] grid = new int[][]{{0, 1, 3, 2}, {5, 1, 2, 5}, {4, 3, 8, 6}};
        int expected = 7;

        int actual = solution.minimumTime(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,2,4],[3,2,1],[1,0,4]]
        // Output: -1
        int[][] grid = new int[][]{{0, 2, 4}, {3, 2, 1}, {1, 0, 4}};
        int expected = -1;

        int actual = solution.minimumTime(grid);

        assertEquals(expected, actual);
    }
}
