package leetcode.dp.lc_3393_count_paths_with_the_given_xor_value.java;

// Problem: Count Paths With the Given XOR Value
// Approach 1/3: DP || O(m) Space
// Source: https://leetcode.com/problems/count-paths-with-the-given-xor-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3393 - Count Paths With the Given XOR Value (Medium)
 *
 * You are given a 2D integer array grid with size m x n. You are also given an integer k.
 *
 * Your task is to calculate the number of paths you can take from the top-left cell (0, 0) to the bottom-
 * right cell (m - 1, n - 1) satisfying the following constraints:
 *
 * - You can either move to the right or down. Formally, from the cell (i, j) you may move to the cell (i, j
 * + 1) or to the cell (i + 1, j) if the target cell exists.
 *
 * - The XOR of all the numbers on the path must be equal to k.
 *
 * Return the total number of such paths.
 *
 * Since the answer can be very large, return the result modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: grid = [[2, 1, 5], [7, 10, 0], [12, 6, 4]], k = 11
 *
 * Output: 3
 *
 * Explanation:
 *
 * The 3 paths are:
 *
 * - (0, 0) -> (1, 0) -> (2, 0) -> (2, 1) -> (2, 2)
 *
 * - (0, 0) -> (1, 0) -> (1, 1) -> (1, 2) -> (2, 2)
 *
 * - (0, 0) -> (0, 1) -> (1, 1) -> (2, 1) -> (2, 2)
 *
 * Example 2:
 *
 * Input: grid = [[1, 3, 3, 3], [0, 3, 3, 2], [3, 0, 1, 1]], k = 2
 *
 * Output: 5
 *
 * Explanation:
 *
 * The 5 paths are:
 *
 * - (0, 0) -> (1, 0) -> (2, 0) -> (2, 1) -> (2, 2) -> (2, 3)
 *
 * - (0, 0) -> (1, 0) -> (1, 1) -> (2, 1) -> (2, 2) -> (2, 3)
 *
 * - (0, 0) -> (1, 0) -> (1, 1) -> (1, 2) -> (1, 3) -> (2, 3)
 *
 * - (0, 0) -> (0, 1) -> (1, 1) -> (1, 2) -> (2, 2) -> (2, 3)
 *
 * - (0, 0) -> (0, 1) -> (0, 2) -> (1, 2) -> (2, 2) -> (2, 3)
 *
 * Example 3:
 *
 * Input: grid = [[1, 1, 1, 2], [3, 0, 3, 2], [3, 0, 2, 2]], k = 10
 *
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= m == grid.length <= 300
 *
 * - 1 <= n == grid[r].length <= 300
 *
 * - 0 <= grid[r][c] < 16
 *
 * - 0 <= k < 16
 */
public class Solution3393_CountPathsWithTheGivenXorValue_Approach1 {
    int mod = 1_000_000_007;
    int[][] grid;
    int k, n, m;
    int[][][] dp;

    public int f(int i, int j, int curr) {
        if (i >= n || j >= m) return 0;
        
        curr ^= grid[i][j];
        
        if (i == n - 1 && j == m - 1) {
            return curr == k ? 1 : 0;
        }
        
        if (dp[i][j][curr] != -1) return dp[i][j][curr];
        
        int right = f(i, j + 1, curr) % mod;
        int down = f(i + 1, j, curr) % mod;
        
        dp[i][j][curr] = (right + down) % mod;
        return dp[i][j][curr];
    }

    public int countPathsWithXorValue(int[][] grid, int k) {
        this.grid = grid;
        this.k = k;
        n = grid.length;
        m = grid[0].length;
        
        dp = new int[n][m][20];
        for (int[][] layer : dp) {
            for (int[] row : layer) {
                java.util.Arrays.fill(row, -1);
            }
        }
        
        return f(0, 0, 0);
    }
}
