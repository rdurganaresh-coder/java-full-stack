package leetcode.matrix.lc_0059_spiral_matrix_ii.java;

// Problem: Spiral Matrix II
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/spiral-matrix-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #59 - Spiral Matrix II (Medium)
 *
 * Given a positive integer n, generate an n x n matrix filled with elements from 1 to n^2 in spiral order.
 *
 * Example 1:
 *
 * Input: n = 3
 * Output: [[1,2,3],[8,9,4],[7,6,5]]
 *
 * Example 2:
 *
 * Input: n = 1
 * Output: [[1]]
 *
 * Constraints:
 *
 * - 1 <= n <= 20
 */
public class Solution0059_SpiralMatrixIi_Approach2 {
    public int[][] generateMatrix(int n) {
        int[][] result = new int[n][n];
        int cnt = 1;
        int dir[][] = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
        int d = 0;
        int row = 0;
        int col = 0;
        while (cnt <= n * n) {
            result[row][col] = cnt++;
            int r = Math.floorMod(row + dir[d][0], n);
            int c = Math.floorMod(col + dir[d][1], n);

            // change direction if next cell is non zero
            if (result[r][c] != 0) d = (d + 1) % 4;

            row += dir[d][0];
            col += dir[d][1];
        }
        return result;
    }
}
