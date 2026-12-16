package leetcode.matrix.lc_0073_set_matrix_zeroes.java;

// Problem: Set Matrix Zeroes
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/set-matrix-zeroes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #73 - Set Matrix Zeroes (Medium)
 *
 * Given an m x n integer matrix matrix, if an element is 0, set its entire row and column to 0's.
 *
 * You must do it in place.
 *
 * Example 1:
 *
 * Input: matrix = [[1,1,1],[1,0,1],[1,1,1]]
 * Output: [[1,0,1],[0,0,0],[1,0,1]]
 *
 * Example 2:
 *
 * Input: matrix = [[0,1,2,0],[3,4,5,2],[1,3,1,5]]
 * Output: [[0,0,0,0],[0,4,5,0],[0,3,1,0]]
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[0].length
 *
 * - 1 <= m, n <= 200
 *
 * - -2^31 <= matrix[i][j] <= 2^31 - 1
 *
 * Follow up:
 *
 * - A straightforward solution using O(mn) space is probably a bad idea.
 *
 * - A simple improvement uses O(m + n) space, but still not the best solution.
 *
 * - Could you devise a constant space solution?
 */
public class Solution0073_SetMatrixZeroes_Approach3 {

    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean firstRow = false;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    matrix[0][j] = 0;
                    if (i == 0) {
                        firstRow = true;
                    } else {
                        matrix[i][0] = 0;
                    }
                }
            }
        }

        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols; j++) {
                if (matrix[0][j] == 0 || matrix[i][0] == 0) {
                    matrix[i][j] = 0;
                }
            }
        }

        if (matrix[0][0] == 0) {
            for (int i = 0; i < rows; i++) {
                matrix[i][0] = 0;
            }
        }

        if (firstRow) {
            for (int j = 0; j < cols; j++) {
                matrix[0][j] = 0;
            }
        }
    }
}
