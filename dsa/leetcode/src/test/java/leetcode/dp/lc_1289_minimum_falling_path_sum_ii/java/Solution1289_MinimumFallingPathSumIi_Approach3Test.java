package leetcode.dp.lc_1289_minimum_falling_path_sum_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1289_MinimumFallingPathSumIi_Approach3}.
 * Problem: Minimum Falling Path Sum II - https://leetcode.com/problems/minimum-falling-path-sum-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1289_MinimumFallingPathSumIi_Approach3Test {

    private final Solution1289_MinimumFallingPathSumIi_Approach3 solution = new Solution1289_MinimumFallingPathSumIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: 13
        int[][] grid = new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int expected = 13;

        int actual = solution.minFallingPathSum(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[7]]
        // Output: 7
        int[][] grid = new int[][]{{7}};
        int expected = 7;

        int actual = solution.minFallingPathSum(grid);

        assertEquals(expected, actual);
    }
}
