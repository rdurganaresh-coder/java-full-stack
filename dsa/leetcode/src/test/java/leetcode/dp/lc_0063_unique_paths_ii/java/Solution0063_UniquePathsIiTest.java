package leetcode.dp.lc_0063_unique_paths_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0063_UniquePathsIi}.
 * Problem: Unique Paths II - https://leetcode.com/problems/unique-paths-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0063_UniquePathsIiTest {

    private final Solution0063_UniquePathsIi solution = new Solution0063_UniquePathsIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
        // Output: 2
        int[][] grid = new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}};
        int expected = 2;

        int actual = solution.uniquePathsWithObstacles(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  obstacleGrid = [[0,1],[0,0]]
        // Output: 1
        int[][] grid = new int[][]{{0, 1}, {0, 0}};
        int expected = 1;

        int actual = solution.uniquePathsWithObstacles(grid);

        assertEquals(expected, actual);
    }
}
