package leetcode.matrix.lc_3212_count_submatrices_with_equal_frequency_of_x_and_y.java;

// Problem: Count Submatrices With Equal Frequency of X and Y
// Approach 2/3: solved using 2 - 2d prefix sum and 1 2d prefix sum | reduced space | video solution available
// Source: https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3212 - Count Submatrices With Equal Frequency of X and Y (Medium)
 *
 * Given a 2D character matrix grid, where grid[i][j] is either 'X', 'Y', or '.', return the number of
 * submatrices that contain:
 *
 * - grid[0][0]
 *
 * - an equal frequency of 'X' and 'Y'.
 *
 * - at least one 'X'.
 *
 * Example 1:
 *
 * Input: grid = [["X","Y","."],["Y",".","."]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: grid = [["X","X"],["X","Y"]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No submatrix has an equal frequency of 'X' and 'Y'.
 *
 * Example 3:
 *
 * Input: grid = [[".","."],[".","."]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No submatrix has at least one 'X'.
 *
 * Constraints:
 *
 * - 1 <= grid.length, grid[i].length <= 1000
 *
 * - grid[i][j] is either 'X', 'Y', or '.'.
 */
public class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach2 {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = 0;

        int[][] px = new int[m][n];
        int[][] py = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                px[i][j] = (grid[i][j] == 'X') ? 1 : 0;
                py[i][j] = (grid[i][j] == 'Y') ? 1 : 0;

                if (i > 0) {
                    px[i][j] += px[i - 1][j];
                    py[i][j] += py[i - 1][j];
                }
                if (j > 0) {
                    px[i][j] += px[i][j - 1];
                    py[i][j] += py[i][j - 1];
                }
                if (i > 0 && j > 0) {
                    px[i][j] -= px[i - 1][j - 1];
                    py[i][j] -= py[i - 1][j - 1];
                }

                if (px[i][j] == py[i][j] && px[i][j] > 0) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
