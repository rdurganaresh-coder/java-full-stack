package leetcode.dp.lc_0221_maximal_square.java;

// Problem: Maximal Square
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximal-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #221 - Maximal Square (Medium)
 *
 * Given an m x n binary matrix filled with 0's and 1's, find the largest square containing only 1's and
 * return its area.
 *
 * Example 1:
 *
 * Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
 * Output: 4
 *
 * Example 2:
 *
 * Input: matrix = [["0","1"],["1","0"]]
 * Output: 1
 *
 * Example 3:
 *
 * Input: matrix = [["0"]]
 * Output: 0
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[i].length
 *
 * - 1 <= m, n <= 300
 *
 * - matrix[i][j] is '0' or '1'.
 */
public class Solution0221_MaximalSquare {
    // dp bottom up
    public int maximalSquare(char[][] matrix) {
        int[][] dp = new int[matrix.length + 1][matrix[0].length + 1];
        int maxLen = 0;
        for (int row = matrix.length - 1; row >= 0; row--) {
            for (int col = matrix[0].length - 1; col >= 0; col--) {
                if (matrix[row][col] == '1') {
                    dp[row][col] = 1 + Math.min(Math.min(dp[row + 1][col], dp[row][col + 1]), dp[row + 1][col + 1]);
                    maxLen = Math.max(maxLen, dp[row][col]);
                }
            }
        }

        return maxLen * maxLen;
    }
}
