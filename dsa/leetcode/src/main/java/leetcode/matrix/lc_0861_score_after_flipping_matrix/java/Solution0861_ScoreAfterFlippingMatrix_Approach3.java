package leetcode.matrix.lc_0861_score_after_flipping_matrix.java;

// Problem: Score After Flipping Matrix
// Approach 3/3: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
// Source: https://leetcode.com/problems/score-after-flipping-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #861 - Score After Flipping Matrix (Medium)
 *
 * You are given an m x n binary matrix grid.
 *
 * A move consists of choosing any row or column and toggling each value in that row or column (i.e.,
 * changing all 0's to 1's, and all 1's to 0's).
 *
 * Every row of the matrix is interpreted as a binary number, and the score of the matrix is the sum of
 * these numbers.
 *
 * Return the highest possible score after making any number of moves (including zero moves).
 *
 * Example 1:
 *
 * Input: grid = [[0,0,1,1],[1,0,1,0],[1,1,0,0]]
 * Output: 39
 * Explanation: 0b1111 + 0b1001 + 0b1111 = 15 + 9 + 15 = 39
 *
 * Example 2:
 *
 * Input: grid = [[0]]
 * Output: 1
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 20
 *
 * - grid[i][j] is either 0 or 1.
 */
public class Solution0861_ScoreAfterFlippingMatrix_Approach3 {
    int calDeci(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int totalSum = 0;

        for (int i = 0; i < rows; i++) {
            int x = 1;
            for (int j = cols - 1; j >= 0; j--) {
                if (grid[i][j] == 1)
                    totalSum += x;
                x *= 2;
            }
        }
        return totalSum;
    }

    void flipCol(int[][] grid, int col) {
        for (int i = 0; i < grid.length; i++) {
            grid[i][col] ^= 1;
        }
    }

    public int matrixScore(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;

        for (int i = 0; i < rows; i++) {
            if (grid[i][0] == 0) {
                for (int j = 0; j < cols; j++)
                    grid[i][j] ^= 1;
            }
        }

        for (int i = 0; i < cols; i++) {
            int count0 = 0, count1 = 0;
            for (int j = 0; j < rows; j++) {
                if (grid[j][i] == 0) count0++;
                else count1++;
            }
            if (count0 > count1)
                flipCol(grid, i);
        }

        return calDeci(grid);
    }
}
