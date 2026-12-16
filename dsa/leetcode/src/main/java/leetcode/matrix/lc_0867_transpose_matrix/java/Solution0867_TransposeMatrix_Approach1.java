package leetcode.matrix.lc_0867_transpose_matrix.java;

// Problem: Transpose Matrix
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/transpose-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #867 - Transpose Matrix (Easy)
 *
 * Given a 2D integer array matrix, return the transpose of matrix.
 *
 * The transpose of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and
 * column indices.
 *
 * Example 1:
 *
 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: [[1,4,7],[2,5,8],[3,6,9]]
 *
 * Example 2:
 *
 * Input: matrix = [[1,2,3],[4,5,6]]
 * Output: [[1,4],[2,5],[3,6]]
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - 1 <= m * n <= 10^5
 *
 * - -10^9 <= matrix[i][j] <= 10^9
 */
public class Solution0867_TransposeMatrix_Approach1 {
    public int[][] transpose(int[][] A) {
        int R = A.length, C = A[0].length;
        int[][] ans = new int[C][R];
        for (int r = 0; r < R; ++r)
            for (int c = 0; c < C; ++c) {
                ans[c][r] = A[r][c];
            }
        return ans;
    }
}
