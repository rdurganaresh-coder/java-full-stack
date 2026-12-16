package leetcode.matrix.lc_1572_matrix_diagonal_sum.java;

// Problem: Matrix Diagonal Sum
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/matrix-diagonal-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1572 - Matrix Diagonal Sum (Easy)
 *
 * Given a square matrix mat, return the sum of the matrix diagonals.
 *
 * Only include the sum of all the elements on the primary diagonal and all the elements on the secondary
 * diagonal that are not part of the primary diagonal.
 *
 * Example 1:
 *
 * Input: mat = [[1,2,3],
 *               [4,5,6],
 *               [7,8,9]]
 * Output: 25
 * Explanation: Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
 * Notice that element mat[1][1] = 5 is counted only once.
 *
 * Example 2:
 *
 * Input: mat = [[1,1,1,1],
 *               [1,1,1,1],
 *               [1,1,1,1],
 *               [1,1,1,1]]
 * Output: 8
 *
 * Example 3:
 *
 * Input: mat = [[5]]
 * Output: 5
 *
 * Constraints:
 *
 * - n == mat.length == mat[i].length
 *
 * - 1 <= n <= 100
 *
 * - 1 <= mat[i][j] <= 100
 */
public class Solution1572_MatrixDiagonalSum_Approach1 {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            // Add elements from primary diagonal.
            ans += mat[i][i];
            // Add elements from secondary diagonal.
            ans += mat[n - 1 - i][i];
        }
        // If n is odd, subtract the middle element as its added twice.
        if (n % 2 != 0) {
            ans -= mat[n / 2][n / 2];
        }

        return ans;
    }
}
