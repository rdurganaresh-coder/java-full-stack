package leetcode.matrix.lc_1536_minimum_swaps_to_arrange_a_binary_grid.java;

// Problem: Minimum Swaps to Arrange a Binary Grid
// Approach 3/3: 🔥 Naruto Beats 100% Video Short Super Simple🔥
// Source: https://leetcode.com/problems/minimum-swaps-to-arrange-a-binary-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1536 - Minimum Swaps to Arrange a Binary Grid (Medium)
 *
 * Given an n x n binary grid, in one step you can choose two adjacent rows of the grid and swap them.
 *
 * A grid is said to be valid if all the cells above the main diagonal are zeros.
 *
 * Return the minimum number of steps needed to make the grid valid, or -1 if the grid cannot be valid.
 *
 * The main diagonal of a grid is the diagonal that starts at cell (1, 1) and ends at cell (n, n).
 *
 * Example 1:
 *
 * Input: grid = [[0,0,1],[1,1,0],[1,0,0]]
 * Output: 3
 *
 * Example 2:
 *
 * Input: grid = [[0,1,1,0],[0,1,1,0],[0,1,1,0],[0,1,1,0]]
 * Output: -1
 * Explanation: All rows are similar, swaps have no effect on the grid.
 *
 * Example 3:
 *
 * Input: grid = [[1,0,0],[1,1,0],[1,1,1]]
 * Output: 0
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 1 <= n <= 200
 *
 * - grid[i][j] is either 0 or 1
 */
public class Solution1536_MinimumSwapsToArrangeABinaryGrid_Approach3 {
    public int minSwaps(int[][] grid) {
        int n = grid.length;
        int[] trailing = new int[n];

        // Count trailing zeros
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = n - 1; j >= 0; j--) {
                if (grid[i][j] == 0) count++;
                else break;
            }
            trailing[i] = count;
        }

        int swaps = 0;

        for (int i = 0; i < n; i++) {
            int required = n - 1 - i;
            int j = i;

            // Find suitable row
            while (j < n && trailing[j] < required) {
                j++;
            }

            if (j == n) return -1; // no valid row meets requirement

            // Bubble row upward using adjacent swaps
            while (j > i) {
                int temp = trailing[j];
                trailing[j] = trailing[j - 1];
                trailing[j - 1] = temp;
                swaps++;
                j--;
            }
        }

        return swaps;
    }
}
