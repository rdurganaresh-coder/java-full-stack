package leetcode.dp.lc_1289_minimum_falling_path_sum_ii.java;

// Problem: Minimum Falling Path Sum II
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/minimum-falling-path-sum-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1289 - Minimum Falling Path Sum II (Hard)
 *
 * Given an n x n integer matrix grid, return the minimum sum of a falling path with non-zero shifts.
 *
 * A falling path with non-zero shifts is a choice of exactly one element from each row of grid such that no
 * two elements chosen in adjacent rows are in the same column.
 *
 * Example 1:
 *
 * Input: grid = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: 13
 * Explanation:
 * The possible falling paths are:
 * [1,5,9], [1,5,7], [1,6,7], [1,6,8],
 * [2,4,8], [2,4,9], [2,6,7], [2,6,8],
 * [3,4,8], [3,4,9], [3,5,7], [3,5,9]
 * The falling path with the smallest sum is [1,5,7], so the answer is 13.
 *
 * Example 2:
 *
 * Input: grid = [[7]]
 * Output: 7
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 1 <= n <= 200
 *
 * - -99 <= grid[i][j] <= 99
 */
public class Solution1289_MinimumFallingPathSumIi_Approach2 {
    // Initialize a hash map to cache the result of each sub-problem
    Map<Pair<Integer, Integer>, Integer> memo = new HashMap<>();

    public int minFallingPathSum(int[][] grid) {
        // We can select any element from the first row. We will select
        // the element which leads to minimum sum.
        int answer = Integer.MAX_VALUE;
        for (int col = 0; col < grid.length; col++) {
            answer = Math.min(answer, optimal(0, col, grid));
        }

        // Return the minimum sum
        return answer;
    }

    // The optimal(row, col) function returns the minimum sum of a
    // falling path with non-zero shifts, starting from grid[row][col]
    int optimal(int row, int col, int[][] grid) {
        // If the last row, then return the value of the cell itself
        if (row == grid.length - 1) {
            return grid[row][col];
        }

        // If the result of this sub-problem is already cached
        if (memo.containsKey(new Pair<>(row, col))) {
            return memo.get(new Pair<>(row, col));
        }

        // Select grid[row][col], and move on to next row. For next
        // row, choose the cell that leads to the minimum sum
        int nextMinimum = Integer.MAX_VALUE;
        for (int nextRowCol = 0; nextRowCol < grid.length; nextRowCol++) {
            if (nextRowCol != col) {
                nextMinimum = Math.min(nextMinimum, optimal(row + 1, nextRowCol, grid));
            }
        }

        // Minimum cost from this cell
        memo.put(new Pair<>(row, col), grid[row][col] + nextMinimum);
        return memo.get(new Pair<>(row, col));
    }
}
