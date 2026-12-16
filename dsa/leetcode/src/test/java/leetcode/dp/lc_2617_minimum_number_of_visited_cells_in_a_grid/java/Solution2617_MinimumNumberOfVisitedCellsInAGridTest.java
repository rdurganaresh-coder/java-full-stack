package leetcode.dp.lc_2617_minimum_number_of_visited_cells_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2617_MinimumNumberOfVisitedCellsInAGrid}.
 * Problem: Minimum Number of Visited Cells in a Grid - https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2617_MinimumNumberOfVisitedCellsInAGridTest {

    private final Solution2617_MinimumNumberOfVisitedCellsInAGrid solution = new Solution2617_MinimumNumberOfVisitedCellsInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[3,4,2,1],[4,2,3,1],[2,1,0,0],[2,4,0,0]]
        // Output: 4
        int[][] grid = new int[][]{{3, 4, 2, 1}, {4, 2, 3, 1}, {2, 1, 0, 0}, {2, 4, 0, 0}};
        int expected = 4;

        int actual = solution.minimumVisitedCells(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[3,4,2,1],[4,2,1,1],[2,1,1,0],[3,4,1,0]]
        // Output: 3
        int[][] grid = new int[][]{{3, 4, 2, 1}, {4, 2, 1, 1}, {2, 1, 1, 0}, {3, 4, 1, 0}};
        int expected = 3;

        int actual = solution.minimumVisitedCells(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[2,1,0],[1,0,0]]
        // Output: -1
        int[][] grid = new int[][]{{2, 1, 0}, {1, 0, 0}};
        int expected = -1;

        int actual = solution.minimumVisitedCells(grid);

        assertEquals(expected, actual);
    }
}
