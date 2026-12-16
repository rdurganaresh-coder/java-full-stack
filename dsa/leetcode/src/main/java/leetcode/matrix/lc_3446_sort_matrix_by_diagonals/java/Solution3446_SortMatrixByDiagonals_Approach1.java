package leetcode.matrix.lc_3446_sort_matrix_by_diagonals.java;

// Problem: Sort Matrix by Diagonals
// Approach 1/3: Official Editorial #1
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
public class Solution3446_SortMatrixByDiagonals_Approach1 {

    public int[][] sortMatrix(int[][] grid) {
        int n = grid.length;

        for (int i = 0; i < n; i++) {
            List<Integer> tmp = new ArrayList<>();
            for (int j = 0; i + j < n; j++) {
                tmp.add(grid[i + j][j]);
            }
            tmp.sort(Collections.reverseOrder());
            for (int j = 0; i + j < n; j++) {
                grid[i + j][j] = tmp.get(j);
            }
        }

        for (int j = 1; j < n; j++) {
            List<Integer> tmp = new ArrayList<>();
            for (int i = 0; j + i < n; i++) {
                tmp.add(grid[i][j + i]);
            }
            Collections.sort(tmp);
            for (int i = 0; j + i < n; i++) {
                grid[i][j + i] = tmp.get(i);
            }
        }

        return grid;
    }
}
