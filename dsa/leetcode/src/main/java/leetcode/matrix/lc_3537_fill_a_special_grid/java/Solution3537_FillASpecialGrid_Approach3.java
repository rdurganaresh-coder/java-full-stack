package leetcode.matrix.lc_3537_fill_a_special_grid.java;

// Problem: Fill a Special Grid
// Approach 3/3: No Recursion or Bit Manipulation Needed! Iterative solution by solving from 1 to n, Beats 100% 
// Source: https://leetcode.com/problems/fill-a-special-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3537 - Fill a Special Grid (Medium)
 *
 * You are given a non-negative integer n representing a 2^n x 2^n grid. You must fill the grid with
 * integers from 0 to 2^2n - 1 to make it special. A grid is special if it satisfies all the following
 * conditions:
 *
 * - All numbers in the top-right quadrant are smaller than those in the bottom-right quadrant.
 *
 * - All numbers in the bottom-right quadrant are smaller than those in the bottom-left quadrant.
 *
 * - All numbers in the bottom-left quadrant are smaller than those in the top-left quadrant.
 *
 * - Each of its quadrants is also a special grid.
 *
 * Return the special 2^n x 2^n grid.
 *
 * Note: Any 1x1 grid is special.
 *
 * Example 1:
 *
 * Input: n = 0
 *
 * Output: [[0]]
 *
 * Explanation:
 *
 * The only number that can be placed is 0, and there is only one possible position in the grid.
 *
 * Example 2:
 *
 * Input: n = 1
 *
 * Output: [[3,0],[2,1]]
 *
 * Explanation:
 *
 * The numbers in each quadrant are:
 *
 * - Top-right: 0
 *
 * - Bottom-right: 1
 *
 * - Bottom-left: 2
 *
 * - Top-left: 3
 *
 * Since 0 < 1 < 2 < 3, this satisfies the given constraints.
 *
 * Example 3:
 *
 * Input: n = 2
 *
 * Output: [[15,12,3,0],[14,13,2,1],[11,8,7,4],[10,9,6,5]]
 *
 * Explanation:
 *
 * The numbers in each quadrant are:
 *
 * - Top-right: 3, 0, 2, 1
 *
 * - Bottom-right: 7, 4, 6, 5
 *
 * - Bottom-left: 11, 8, 10, 9
 *
 * - Top-left: 15, 12, 14, 13
 *
 * - max(3, 0, 2, 1) < min(7, 4, 6, 5)
 *
 * - max(7, 4, 6, 5) < min(11, 8, 10, 9)
 *
 * - max(11, 8, 10, 9) < min(15, 12, 14, 13)
 *
 * This satisfies the first three requirements. Additionally, each quadrant is also a special grid. Thus,
 * this is a special grid.
 *
 * Constraints:
 *
 * - 0 <= n <= 10
 */
public class Solution3537_FillASpecialGrid_Approach3 {
    public int[][] specialGrid(int n) {
        if (n == 0) {
            return new int[][]{{0}};
        }

        int[][] initial = {
            {3, 0},
            {2, 1}
        };
        if (n == 1) {
            return initial;
        }

        int k = 2;
        while (k < n + 1) {
            int lim = (int)Math.pow(2, k);
            int[][] mat = new int[lim][lim];

            int a = initial.length;
            int b = initial[0].length;
            int l = lim / 2;
            int change = (int)Math.pow(4, k - 1);

            for (int i = 0; i < a; i++) {
                for (int j = 0; j < b; j++) {
                    mat[i][j + l] = initial[i][j];
                    mat[i + l][j + l] = initial[i][j] + change;
                    mat[i + l][j] = initial[i][j] + 2 * change;
                    mat[i][j] = initial[i][j] + 3 * change;
                }
            }

            initial = mat;
            k += 1;
        }

        return initial;
    }
}
