package leetcode.matrix.lc_0867_transpose_matrix.java;

// Problem: Transpose Matrix
// Approach 2/2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡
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
public class Solution0867_TransposeMatrix_Approach2 {
    public int[][] transpose(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[][] trans = new int[col][row];

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                trans[i][j] = matrix[j][i];
            }
        }

        return trans;
    }
}
