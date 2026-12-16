package leetcode.dp.lc_1289_minimum_falling_path_sum_ii.java;

// Problem: Minimum Falling Path Sum II
// Approach 3/3: Official Editorial #3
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
public class Solution1289_MinimumFallingPathSumIi_Approach3 {
    public int minFallingPathSum(int[][] grid) {
        // Initialize a two-dimensional array to cache the result of each sub-problem
        int[][] memo = new int[grid.length][grid.length];

        // Fill the base case
        for (int col = 0; col < grid.length; col++) {
            memo[grid.length - 1][col] = grid[grid.length - 1][col];
        }

        // Fill the recursive cases
        for (int row = grid.length - 2; row >= 0; row--) {
            for (int col = 0; col < grid.length; col++) {
                // Select minimum from valid cells of next row
                int nextMinimum = Integer.MAX_VALUE;
                for (int nextRowCol = 0; nextRowCol < grid.length; nextRowCol++) {
                    if (nextRowCol != col) {
                        nextMinimum = Math.min(nextMinimum, memo[row + 1][nextRowCol]);
                    }
                }

                // Minimum cost from this cell
                memo[row][col] = grid[row][col] + nextMinimum;
            }
        }

        // Find the minimum from the first row
        int answer = Integer.MAX_VALUE;
        for (int col = 0; col < grid.length; col++) {
            answer = Math.min(answer, memo[0][col]);
        }

        // Return the answer
        return answer;
    }
}
