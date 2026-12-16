package leetcode.matrix.lc_2132_stamping_the_grid.java;

// Problem: Stamping the Grid
// Approach 1/1: 👍👍
// Source: https://leetcode.com/problems/stamping-the-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2132 - Stamping the Grid (Hard)
 *
 * You are given an m x n binary matrix grid where each cell is either 0 (empty) or 1 (occupied).
 *
 * You are then given stamps of size stampHeight x stampWidth. We want to fit the stamps such that they
 * follow the given restrictions and requirements:
 *
 * - Cover all the empty cells.
 *
 * - Do not cover any of the occupied cells.
 *
 * - We can put as many stamps as we want.
 *
 * - Stamps can overlap with each other.
 *
 * - Stamps are not allowed to be rotated.
 *
 * - Stamps must stay completely inside the grid.
 *
 * Return true if it is possible to fit the stamps while following the given restrictions and requirements.
 * Otherwise, return false.
 *
 * Example 1:
 *
 * Input: grid = [[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0]], stampHeight = 4, stampWidth = 3
 * Output: true
 * Explanation: We have two overlapping stamps (labeled 1 and 2 in the image) that are able to cover all the
 * empty cells.
 *
 * Example 2:
 *
 * Input: grid = [[1,0,0,0],[0,1,0,0],[0,0,1,0],[0,0,0,1]], stampHeight = 2, stampWidth = 2
 * Output: false
 * Explanation: There is no way to fit the stamps onto all the empty cells without the stamps going outside
 * the grid.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[r].length
 *
 * - 1 <= m, n <= 10^5
 *
 * - 1 <= m * n <= 2 * 10^5
 *
 * - grid[r][c] is either 0 or 1.
 *
 * - 1 <= stampHeight, stampWidth <= 10^5
 */
public class Solution2132_StampingTheGrid {
    public boolean possibleToStamp(int[][] grid, int stampHeight, int stampWidth) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] pref = new int[m + 1][n + 1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                pref[i + 1][j + 1] = grid[i][j] + pref[i][j + 1] + pref[i + 1][j] - pref[i][j];
            }
        }
        
        int[][] diff = new int[m + 2][n + 2];
        
        for (int i = 0; i + stampHeight <= m; i++) {
            for (int j = 0; j + stampWidth <= n; j++) {
                int r2 = i + stampHeight;
                int c2 = j + stampWidth;
                
                int countOnes = pref[r2][c2] - pref[i][c2] - pref[r2][j] + pref[i][j];
                
                if (countOnes == 0) {
                    diff[i + 1][j + 1]++;
                    diff[i + 1][c2 + 1]--;
                    diff[r2 + 1][j + 1]--;
                    diff[r2 + 1][c2 + 1]++;
                }
            }
        }

        int[][] cnt = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                cnt[i][j] = diff[i][j] + cnt[i - 1][j] + cnt[i][j - 1] - cnt[i - 1][j - 1];
                if (grid[i - 1][j - 1] == 0 && cnt[i][j] == 0) {
                    return false;
                }
            }
        }
        
        return true;
    }
}
