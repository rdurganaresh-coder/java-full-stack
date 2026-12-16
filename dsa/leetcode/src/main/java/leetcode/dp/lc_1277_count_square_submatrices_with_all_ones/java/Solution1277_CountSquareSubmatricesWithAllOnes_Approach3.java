package leetcode.dp.lc_1277_count_square_submatrices_with_all_ones.java;

// Problem: Count Square Submatrices with All Ones
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/count-square-submatrices-with-all-ones/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1277 - Count Square Submatrices with All Ones (Medium)
 *
 * Given a m * n matrix of ones and zeros, return how many square submatrices have all ones.
 *
 * Example 1:
 *
 * Input: matrix =
 * [
 *   [0,1,1,1],
 *   [1,1,1,1],
 *   [0,1,1,1]
 * ]
 * Output: 15
 * Explanation:
 * There are 10 squares of side 1.
 * There are 4 squares of side 2.
 * There is  1 square of side 3.
 * Total number of squares = 10 + 4 + 1 = 15.
 *
 * Example 2:
 *
 * Input: matrix =
 * [
 *   [1,0,1],
 *   [1,1,0],
 *   [1,1,0]
 * ]
 * Output: 7
 * Explanation:
 * There are 6 squares of side 1.
 * There is 1 square of side 2.
 * Total number of squares = 6 + 1 = 7.
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 300
 *
 * - 1 <= arr[0].length <= 300
 *
 * - 0 <= arr[i][j] <= 1
 */
public class Solution1277_CountSquareSubmatricesWithAllOnes_Approach3 {

    public int countSquares(int[][] matrix) {
        int row = matrix.length, col = matrix[0].length, result = 0, prev = 0;
        int[] dp = new int[col + 1];

        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (matrix[i - 1][j - 1] == 1) {
                    int temp = dp[j];
                    dp[j] = 1 + Math.min(prev, Math.min(dp[j - 1], dp[j]));
                    prev = temp;
                    result += dp[j];
                } else {
                    dp[j] = 0;
                }
            }
        }
        return result;
    }
}
