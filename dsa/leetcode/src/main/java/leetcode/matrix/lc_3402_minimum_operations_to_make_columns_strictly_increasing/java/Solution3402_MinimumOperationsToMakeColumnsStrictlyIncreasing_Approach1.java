package leetcode.matrix.lc_3402_minimum_operations_to_make_columns_strictly_increasing.java;

// Problem: Minimum Operations to Make Columns Strictly Increasing
// Approach 1/3: 🪟[C++/Java/Python/JavaScript]✅| ⚡BEST SOLUTION 🗝️| BEATS 💯⌛
// Source: https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3402 - Minimum Operations to Make Columns Strictly Increasing (Easy)
 *
 * You are given a m x n matrix grid consisting of non-negative integers.
 *
 * In one operation, you can increment the value of any grid[i][j] by 1.
 *
 * Return the minimum number of operations needed to make all columns of grid strictly increasing.
 *
 * Example 1:
 *
 * Input: grid = [[3,2],[1,3],[3,4],[0,1]]
 *
 * Output: 15
 *
 * Explanation:
 *
 * - To make the 0^th column strictly increasing, we can apply 3 operations on grid[1][0], 2 operations on
 * grid[2][0], and 6 operations on grid[3][0].
 *
 * - To make the 1^st column strictly increasing, we can apply 4 operations on grid[3][1].
 *
 * Example 2:
 *
 * Input: grid = [[3,2,1],[2,1,0],[1,2,3]]
 *
 * Output: 12
 *
 * Explanation:
 *
 * - To make the 0^th column strictly increasing, we can apply 2 operations on grid[1][0], and 4 operations
 * on grid[2][0].
 *
 * - To make the 1^st column strictly increasing, we can apply 2 operations on grid[1][1], and 2 operations
 * on grid[2][1].
 *
 * - To make the 2^nd column strictly increasing, we can apply 2 operations on grid[1][2].
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 50
 *
 * - 0 <= grid[i][j] < 2500
 */
public class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach1 {
    public int minimumOperations(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int operations = 0;

        for (int col = 0; col < n; col++) {
            for (int row = 1; row < m; row++) {
                if (grid[row][col] <= grid[row - 1][col]) {
                    operations += grid[row - 1][col] - grid[row][col] + 1;
                    grid[row][col] = grid[row - 1][col] + 1;
                }
            }
        }
        return operations;
    }
}
