package leetcode.matrix.lc_2661_first_completely_painted_row_or_column.java;

// Problem: First Completely Painted Row or Column
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/first-completely-painted-row-or-column/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2661 - First Completely Painted Row or Column (Medium)
 *
 * You are given a 0-indexed integer array arr, and an m x n integer matrix mat. arr and mat both contain
 * all the integers in the range [1, m * n].
 *
 * Go through each index i in arr starting from index 0 and paint the cell in mat containing the integer arr[i].
 *
 * Return the smallest index i at which either a row or a column will be completely painted in mat.
 *
 * Example 1:
 *
 * Input: arr = [1,3,4,2], mat = [[1,4],[2,3]]
 * Output: 2
 * Explanation: The moves are shown in order, and both the first row and second column of the matrix become
 * fully painted at arr[2].
 *
 * Example 2:
 *
 * Input: arr = [2,8,7,4,1,3,5,6,9], mat = [[3,2,5],[1,4,6],[8,7,9]]
 * Output: 3
 * Explanation: The second column becomes fully painted at arr[3].
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n = mat[i].length
 *
 * - arr.length == m * n
 *
 * - 1 <= m, n <= 10^5
 *
 * - 1 <= m * n <= 10^5
 *
 * - 1 <= arr[i], mat[r][c] <= m * n
 *
 * - All the integers of arr are unique.
 *
 * - All the integers of mat are unique.
 */
public class Solution2661_FirstCompletelyPaintedRowOrColumn_Approach1 {

    public int firstCompleteIndex(int[] arr, int[][] mat) {
        int numRows = mat.length, numCols = mat[0].length;
        Map<Integer, Pair<Integer, Integer>> numToPos = new HashMap<>();
        // Populate the numToPos map by iterating over the matrix
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                int value = mat[row][col];
                numToPos.put(value, new Pair(row, col));
            }
        }

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            Pair<Integer, Integer> pos = numToPos.get(num);
            int row = pos.getKey();
            int col = pos.getValue();
            mat[row][col] = -mat[row][col]; // mark as seen

            // Check if the row or column is completely painted
            if (checkRow(row, mat) || checkColumn(col, mat)) {
                return i;
            }
        }

        return -1; // This line will never be reached as per the problem statement
    }

    private boolean checkRow(int row, int[][] mat) {
        // Return true if row is completely seen
        for (int col = 0; col < mat[0].length; col++) {
            if (mat[row][col] > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean checkColumn(int col, int[][] mat) {
        // Return true if col is completely seen
        for (int row = 0; row < mat.length; row++) {
            if (mat[row][col] > 0) {
                return false;
            }
        }
        return true;
    }
}
