package leetcode.dp.lc_0741_cherry_pickup.java;

// Problem: Cherry Pickup
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/cherry-pickup/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #741 - Cherry Pickup (Hard)
 *
 * You are given an n x n grid representing a field of cherries, each cell is one of three possible integers.
 *
 * - 0 means the cell is empty, so you can pass through,
 *
 * - 1 means the cell contains a cherry that you can pick up and pass through, or
 *
 * - -1 means the cell contains a thorn that blocks your way.
 *
 * Return the maximum number of cherries you can collect by following the rules below:
 *
 * - Starting at the position (0, 0) and reaching (n - 1, n - 1) by moving right or down through valid path
 * cells (cells with value 0 or 1).
 *
 * - After reaching (n - 1, n - 1), returning to (0, 0) by moving left or up through valid path cells.
 *
 * - When passing through a path cell containing a cherry, you pick it up, and the cell becomes an empty cell 0.
 *
 * - If there is no valid path between (0, 0) and (n - 1, n - 1), then no cherries can be collected.
 *
 * Example 1:
 *
 * Input: grid = [[0,1,-1],[1,0,-1],[1,1,1]]
 * Output: 5
 * Explanation: The player started at (0, 0) and went down, down, right right to reach (2, 2).
 * 4 cherries were picked up during this single trip, and the matrix becomes [[0,1,-1],[0,0,-1],[0,0,0]].
 * Then, the player went left, up, up, left to return home, picking up one more cherry.
 * The total number of cherries picked up is 5, and this is the maximum possible.
 *
 * Example 2:
 *
 * Input: grid = [[1,1,-1],[1,-1,1],[-1,1,1]]
 * Output: 0
 *
 * Constraints:
 *
 * - n == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= n <= 50
 *
 * - grid[i][j] is -1, 0, or 1.
 *
 * - grid[0][0] != -1
 *
 * - grid[n - 1][n - 1] != -1
 */
public class Solution0741_CherryPickup_Approach1 {
    public int cherryPickup(int[][] grid) {
        int ans = 0;
        int[][] path = bestPath(grid);
        if (path == null) {
            return 0;
        }
        for (int[] step: path) {
            ans += grid[step[0]][step[1]];
            grid[step[0]][step[1]] = 0;
        }

        for (int[] step: bestPath(grid)) {
            ans += grid[step[0]][step[1]];
        }

        return ans;
    }

    public int[][] bestPath(int[][] grid) {
        int N = grid.length;
        int[][] dp = new int[N][N];
        for (int[] row: dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        dp[N - 1][N - 1] = grid[N - 1][N - 1];
        for (int i = N - 1; i >= 0; --i) {
            for (int j = N - 1; j >= 0; --j) {
                if (grid[i][j] >= 0 && (i != N - 1 || j != N - 1)) {
                    dp[i][j] = Math.max(i + 1 < N ? dp[i + 1][j] : Integer.MIN_VALUE,
                                        j + 1 < N ? dp[i][j + 1] : Integer.MIN_VALUE);
                    dp[i][j] += grid[i][j];
                }
            }
        }
        if (dp[0][0] < 0) {
            return null;
        }
        int[][] ans = new int[2 * N - 1][2];
        int i = 0, j = 0, t = 0;
        while (i != N - 1 || j != N - 1) {
            if (j + 1 == N || i + 1 < N && dp[i + 1][j] >= dp[i][j + 1]) {
                i++;
            }
            else {
                j++;
            }

            ans[t][0] = i;
            ans[t][1] = j;
            t++;
        }
        return ans;
    }
}
