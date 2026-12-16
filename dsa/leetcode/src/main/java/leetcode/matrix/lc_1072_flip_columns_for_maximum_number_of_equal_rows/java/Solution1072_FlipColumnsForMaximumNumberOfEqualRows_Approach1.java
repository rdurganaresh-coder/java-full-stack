package leetcode.matrix.lc_1072_flip_columns_for_maximum_number_of_equal_rows.java;

// Problem: Flip Columns For Maximum Number of Equal Rows
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/flip-columns-for-maximum-number-of-equal-rows/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1072 - Flip Columns For Maximum Number of Equal Rows (Medium)
 *
 * You are given an m x n binary matrix matrix.
 *
 * You can choose any number of columns in the matrix and flip every cell in that column (i.e., Change the
 * value of the cell from 0 to 1 or vice versa).
 *
 * Return the maximum number of rows that have all values equal after some number of flips.
 *
 * Example 1:
 *
 * Input: matrix = [[0,1],[1,1]]
 * Output: 1
 * Explanation: After flipping no values, 1 row has all values equal.
 *
 * Example 2:
 *
 * Input: matrix = [[0,1],[1,0]]
 * Output: 2
 * Explanation: After flipping values in the first column, both rows have equal values.
 *
 * Example 3:
 *
 * Input: matrix = [[0,0,0],[0,0,1],[1,1,0]]
 * Output: 2
 * Explanation: After flipping values in the first two columns, the last two rows have equal values.
 *
 * Constraints:
 *
 * - m == matrix.length
 *
 * - n == matrix[i].length
 *
 * - 1 <= m, n <= 300
 *
 * - matrix[i][j] is either 0 or 1.
 */
public class Solution1072_FlipColumnsForMaximumNumberOfEqualRows_Approach1 {

    public int maxEqualRowsAfterFlips(int[][] matrix) {
        int numCols = matrix[0].length;
        int maxIdenticalRows = 0;

        for (int[] currentRow : matrix) {
            // Create array to store flipped version of current row
            int[] flippedRow = new int[numCols];
            int identicalRowCount = 0;

            // Create flipped version of current row (0->1, 1->0)
            for (int col = 0; col < numCols; col++) {
                flippedRow[col] = 1 - currentRow[col];
            }

            // Check every row against current row and its flipped version
            for (int[] compareRow : matrix) {
                // If row matches either original or flipped pattern, increment counter
                if (
                    Arrays.equals(compareRow, currentRow) ||
                    Arrays.equals(compareRow, flippedRow)
                ) {
                    identicalRowCount++;
                }
            }

            maxIdenticalRows = Math.max(maxIdenticalRows, identicalRowCount);
        }

        return maxIdenticalRows;
    }
}
