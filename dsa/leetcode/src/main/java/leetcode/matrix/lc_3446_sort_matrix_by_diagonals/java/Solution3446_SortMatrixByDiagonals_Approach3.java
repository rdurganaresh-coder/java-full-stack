package leetcode.matrix.lc_3446_sort_matrix_by_diagonals.java;

// Problem: Sort Matrix by Diagonals
// Approach 3/3: Easy & Detailed Approch ✅ | HashMap 🔥 | C++ | Java | Python | JS 🎯 
// Source: https://leetcode.com/problems/sort-matrix-by-diagonals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3446 - Sort Matrix by Diagonals (Medium)
 *
 * You are given an n x n square matrix of integers grid. Return the matrix such that:
 *
 * - The diagonals in the bottom-left triangle (including the middle diagonal) are sorted in non-increasing
 * order.
 *
 * - The diagonals in the top-right triangle are sorted in non-decreasing order.
 *
 * Example 1:
 *
 * Input: grid = [[1,7,3],[9,8,2],[4,5,6]]
 *
 * Output: [[8,2,3],[9,6,7],[4,5,1]]
 *
 * Explanation:
 *
 * The diagonals with a black arrow (bottom-left triangle) should be sorted in non-increasing order:
 *
 * - [1, 8, 6] becomes [8, 6, 1].
 *
 * - [9, 5] and [4] remain unchanged.
 *
 * The diagonals with a blue arrow (top-right triangle) should be sorted in non-decreasing order:
 *
 * - [7, 2] becomes [2, 7].
 *
 * - [3] remains unchanged.
 *
 * Example 2:
 *
 * Input: grid = [[0,1],[1,2]]
 *
 * Output: [[2,1],[1,0]]
 *
 * Explanation:
 *
 * The diagonals with a black arrow must be non-increasing, so [0, 2] is changed to [2, 0]. The other
 * diagonals are already in the correct order.
 *
 * Example 3:
 *
 * Input: grid = [[1]]
 *
 * Output: [[1]]
 *
 * Explanation:
 *
 * Diagonals with exactly one element are already in order, so no changes are needed.
 *
 * Constraints:
 *
 * - grid.length == grid[i].length == n
 *
 * - 1 <= n <= 10
 *
 * - -10^5 <= grid[i][j] <= 10^5
 */
public class Solution3446_SortMatrixByDiagonals_Approach3 {
    public int[][] sortMatrix(int[][] matrix) {
        // Map to store diagonals, where key is the difference of row and column index
        Map<Integer, List<Integer>> diagonalMap = new HashMap<>();
        int rows = matrix.length, cols = matrix[0].length;

        // Traverse the matrix and group elements by their diagonal (row - col)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                diagonalMap.putIfAbsent(key, new ArrayList<>());
                diagonalMap.get(key).add(matrix[i][j]);
            }
        }

        // Sort each diagonal: negative keys (upper diagonals) in ascending order,
        // positive keys (lower diagonals) in descending order
        for (Map.Entry<Integer, List<Integer>> entry : diagonalMap.entrySet()) {
            List<Integer> values = entry.getValue();
            if (entry.getKey() < 0) {
                Collections.sort(values);
            } else {
                values.sort(Collections.reverseOrder());
            }
        }

        // Populate the sorted values back into the matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                int key = i - j;
                matrix[i][j] = diagonalMap.get(key).remove(0);
            }
        }

        return matrix;
    }
}
