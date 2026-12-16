package leetcode.graphs.lc_2328_number_of_increasing_paths_in_a_grid.java;

// Problem: Number of Increasing Paths in a Grid
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/number-of-increasing-paths-in-a-grid/

import java.util.*;

//Exactly similar to : 329. Longest Increasing Path in a Matrix

/**
 * [PROBLEM STATEMENT]
 * #2328 - Number of Increasing Paths in a Grid (Hard)
 *
 * You are given an m x n integer matrix grid, where you can move from a cell to any adjacent cell in all 4
 * directions.
 *
 * Return the number of strictly increasing paths in the grid such that you can start from any cell and end
 * at any cell. Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Two paths are considered different if they do not have exactly the same sequence of visited cells.
 *
 * Example 1:
 *
 * Input: grid = [[1,1],[3,4]]
 * Output: 8
 * Explanation: The strictly increasing paths are:
 * - Paths with length 1: [1], [1], [3], [4].
 * - Paths with length 2: [1 -> 3], [1 -> 4], [3 -> 4].
 * - Paths with length 3: [1 -> 3 -> 4].
 * The total number of paths is 4 + 3 + 1 = 8.
 *
 * Example 2:
 *
 * Input: grid = [[1],[2]]
 * Output: 3
 * Explanation: The strictly increasing paths are:
 * - Paths with length 1: [1], [2].
 * - Paths with length 2: [1 -> 2].
 * The total number of paths is 2 + 1 = 3.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - 1 <= m * n <= 10^5
 *
 * - 1 <= grid[i][j] <= 10^5
 */
public class Solution2328_NumberOfIncreasingPathsInAGrid {

    long mod = (long) Math.pow(10, 9) + 7;

    public int countPaths(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        long[][] dp = new long[m][n];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (dp[i][j] == 0) {
                    dfs(grid, dp, i, j, m, n, -1);
                }
            }
        }
        long sum = 0;
        for (long[] d : dp) {
            for (long i : d) {
                sum = (sum + i) % mod;
            }
        }
        return (int) sum;
    }

    public long dfs(
        int[][] grid,
        long[][] dp,
        int i,
        int j,
        int m,
        int n,
        int prevValue
    ) {
        if (
            i < 0 || j < 0 || i >= m || j >= n || prevValue >= grid[i][j]
        ) return 0;
        if (dp[i][j] != 0) return dp[i][j];
        prevValue = grid[i][j];
        long left = dfs(grid, dp, i, j - 1, m, n, prevValue) % mod;
        long bottom = dfs(grid, dp, i + 1, j, m, n, prevValue) % mod;
        long right = dfs(grid, dp, i, j + 1, m, n, prevValue) % mod;
        long top = dfs(grid, dp, i - 1, j, m, n, prevValue) % mod;
        dp[i][j] = (1 + left + top + bottom + right) % mod;
        return dp[i][j];
    }
}
