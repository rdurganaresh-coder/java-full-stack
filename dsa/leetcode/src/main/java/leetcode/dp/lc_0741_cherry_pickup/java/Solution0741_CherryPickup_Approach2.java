package leetcode.dp.lc_0741_cherry_pickup.java;

// Problem: Cherry Pickup
// Approach 2/3: Official Editorial #2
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
public class Solution0741_CherryPickup_Approach2 {
    int[][][] memo;
    int[][] grid;
    int N;
    public int cherryPickup(int[][] grid) {
        this.grid = grid;
        N = grid.length;
        memo = new int[N][N][N];
        for (int[][] layer: memo) {
            for (int[] row: layer) {
                Arrays.fill(row, Integer.MIN_VALUE);
            }
        }
        return Math.max(0, dp(0, 0, 0));
    }
    public int dp(int r1, int c1, int c2) {
        int r2 = r1 + c1 - c2;
        if (N == r1 || N == r2 || N == c1 || N == c2 ||
                grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return -999999;        
        } else if (r1 == N - 1 && c1 == N - 1) {
            return grid[r1][c1];
        } else if (memo[r1][c1][c2] != Integer.MIN_VALUE) {
            return memo[r1][c1][c2];
        } else {
            int ans = grid[r1][c1];
            if (c1 != c2) {
                ans += grid[r2][c2];
            }
            ans += Math.max(Math.max(dp(r1, c1 + 1, c2 + 1), dp(r1 + 1, c1, c2 + 1)),
                            Math.max(dp(r1, c1 + 1, c2), dp(r1 + 1, c1, c2)));
            memo[r1][c1][c2] = ans;
            return ans;
        }
    }
}
