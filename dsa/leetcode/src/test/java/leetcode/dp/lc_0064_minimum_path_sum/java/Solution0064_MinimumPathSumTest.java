package leetcode.dp.lc_0064_minimum_path_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0064_MinimumPathSum}.
 * Problem: Minimum Path Sum - https://leetcode.com/problems/minimum-path-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0064_MinimumPathSumTest {

    private final Solution0064_MinimumPathSum solution = new Solution0064_MinimumPathSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,3,1],[1,5,1],[4,2,1]]
        // Output: 7
        int[][] grid = new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}};
        int expected = 7;

        int actual = solution.minPathSum(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[1,2,3],[4,5,6]]
        // Output: 12
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}};
        int expected = 12;

        int actual = solution.minPathSum(grid);

        assertEquals(expected, actual);
    }
}
