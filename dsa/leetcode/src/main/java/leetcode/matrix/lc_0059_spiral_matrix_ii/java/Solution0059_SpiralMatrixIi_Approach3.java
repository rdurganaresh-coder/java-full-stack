package leetcode.matrix.lc_0059_spiral_matrix_ii.java;

// Problem: Spiral Matrix II
// Approach 3/3: Video Explanation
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
public class Solution0059_SpiralMatrixIi_Approach3 {
    public int[][] generateMatrix(int n) {
        int x = 0, y = 0, dx = 1, dy = 0;
        int[][] res = new int[n][n];

        for (int i = 0; i < n * n; i++) {
            res[y][x] = i + 1;

            if (!(0 <= x + dx && x + dx < n && 0 <= y + dy && y + dy < n && res[y+dy][x+dx] == 0)) {
                int temp = dx;
                dx = -dy;
                dy = temp;
            }
            
            x += dx;
            y += dy;
        }

        return res;        
    }
}
