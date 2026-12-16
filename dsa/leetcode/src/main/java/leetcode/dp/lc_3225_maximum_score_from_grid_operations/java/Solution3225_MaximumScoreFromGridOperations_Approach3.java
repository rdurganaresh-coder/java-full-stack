package leetcode.dp.lc_3225_maximum_score_from_grid_operations.java;

// Problem: Maximum Score From Grid Operations
// Approach 3/3: prefix sum | Dynamic programming | video solution available
// Source: https://leetcode.com/problems/maximum-score-from-grid-operations/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3225 - Maximum Score From Grid Operations (Hard)
 *
 * You are given a 2D matrix grid of size n x n. Initially, all cells of the grid are colored white. In one
 * operation, you can select any cell of indices (i, j), and color black all the cells of the j^th column
 * starting from the top row down to the i^th row.
 *
 * The grid score is the sum of all grid[i][j] such that cell (i, j) is white and it has a horizontally
 * adjacent black cell.
 *
 * Return the maximum score that can be achieved after some number of operations.
 *
 * Example 1:
 *
 * Input: grid = [[0,0,0,0,0],[0,0,3,0,0],[0,1,0,0,0],[5,0,0,3,0],[0,0,0,0,2]]
 *
 * Output: 11
 *
 * Explanation:
 *
 * In the first operation, we color all cells in column 1 down to row 3, and in the second operation, we
 * color all cells in column 4 down to the last row. The score of the resulting grid is grid[3][0] +
 * grid[1][2] + grid[3][3] which is equal to 11.
 *
 * Example 2:
 *
 * Input: grid = [[10,9,0,0,15],[7,1,0,8,0],[5,20,0,11,0],[0,0,0,1,2],[8,12,1,10,3]]
 *
 * Output: 94
 *
 * Explanation:
 *
 * We perform operations on 1, 2, and 3 down to rows 1, 4, and 0, respectively. The score of the resulting
 * grid is grid[0][0] + grid[1][0] + grid[2][1] + grid[4][1] + grid[1][3] + grid[2][3] + grid[3][3] +
 * grid[4][3] + grid[0][4] which is equal to 94.
 *
 * Constraints:
 *
 * - 1 <= n == grid.length <= 100
 *
 * - n == grid[i].length
 *
 * - 0 <= grid[i][j] <= 10^9
 */
public class Solution3225_MaximumScoreFromGridOperations_Approach3 {
    public long maximumScore(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        if (m == 1) return 0;

        long[][] col = new long[m][n + 1];

        // prefix sum per column
        for (int j = 0; j < m; j++) {
            for (int i = 0; i < n; i++) {
                col[j][i + 1] = col[j][i] + grid[i][j];
            }
        }

        long[][] dp = new long[n + 1][n + 1];
        long[][] prefMax = new long[n + 1][n + 1];
        long[][] suffMax = new long[n + 1][n + 1];

        for (int c = 1; c < m; c++) {

            long[][] newdp = new long[n + 1][n + 1];

            for (int curr = 0; curr <= n; curr++) {
                for (int prev = 0; prev <= n; prev++) {

                    if (curr <= prev) {
                        long gain = col[c][prev] - col[c][curr];

                        newdp[curr][prev] = Math.max(
                                newdp[curr][prev],
                                suffMax[prev][0] + gain
                        );
                    } else {
                        long gain = col[c - 1][curr] - col[c - 1][prev];

                        newdp[curr][prev] = Math.max(
                                newdp[curr][prev],
                                Math.max(
                                        suffMax[prev][curr],
                                        prefMax[prev][curr] + gain
                                )
                        );
                    }
                }
            }

            // build prefix & suffix
            for (int curr = 0; curr <= n; curr++) {

                prefMax[curr][0] = newdp[curr][0];

                for (int prev = 1; prev <= n; prev++) {

                    long penalty = 0;
                    if (prev > curr)
                        penalty = col[c][prev] - col[c][curr];

                    prefMax[curr][prev] = Math.max(
                            prefMax[curr][prev - 1],
                            newdp[curr][prev] - penalty
                    );
                }

                suffMax[curr][n] = newdp[curr][n];

                for (int prev = n - 1; prev >= 0; prev--) {
                    suffMax[curr][prev] = Math.max(
                            suffMax[curr][prev + 1],
                            newdp[curr][prev]
                    );
                }
            }

            dp = newdp;
        }

        long ans = 0;
        for (int k = 0; k <= n; k++) {
            ans = Math.max(ans, Math.max(dp[0][k], dp[n][k]));
        }

        return ans;
    }
}
