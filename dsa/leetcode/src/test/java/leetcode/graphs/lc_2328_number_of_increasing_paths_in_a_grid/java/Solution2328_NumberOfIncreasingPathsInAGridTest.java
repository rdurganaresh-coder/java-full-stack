package leetcode.graphs.lc_2328_number_of_increasing_paths_in_a_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2328_NumberOfIncreasingPathsInAGrid}.
 * Problem: Number of Increasing Paths in a Grid - https://leetcode.com/problems/number-of-increasing-paths-in-a-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2328_NumberOfIncreasingPathsInAGridTest {

    private final Solution2328_NumberOfIncreasingPathsInAGrid solution = new Solution2328_NumberOfIncreasingPathsInAGrid();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,1],[3,4]]
        // Output: 8
        int[][] grid = new int[][]{{1, 1}, {3, 4}};
        int expected = 8;

        int actual = solution.countPaths(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1],[2]]
        // Output: 3
        int[][] grid = new int[][]{{1}, {2}};
        int expected = 3;

        int actual = solution.countPaths(grid);

        assertEquals(expected, actual);
    }
}
