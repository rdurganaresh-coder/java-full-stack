package leetcode.dp.lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2}.
 * Problem: Paths in Matrix Whose Sum Is Divisible by K - https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2Test {

    private final Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2 solution = new Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [[5,2,4],[3,0,5],[0,7,2]], k = 3
        // Output: 2
        int[][] grid = new int[][]{{5, 2, 4}, {3, 0, 5}, {0, 7, 2}};
        int k = 3;
        int expected = 2;

        int actual = solution.numberOfPaths(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [[0,0]], k = 5
        // Output: 1
        int[][] grid = new int[][]{{0, 0}};
        int k = 5;
        int expected = 1;

        int actual = solution.numberOfPaths(grid, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = [[7,3,4,9],[2,3,6,2],[2,3,7,0]], k = 1
        // Output: 10
        int[][] grid = new int[][]{{7, 3, 4, 9}, {2, 3, 6, 2}, {2, 3, 7, 0}};
        int k = 1;
        int expected = 10;

        int actual = solution.numberOfPaths(grid, k);

        assertEquals(expected, actual);
    }
}
