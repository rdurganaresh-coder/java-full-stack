package leetcode.matrix.lc_3546_equal_sum_grid_partition_i.java;

// Problem: Equal Sum Grid Partition I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/equal-sum-grid-partition-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3546 - Equal Sum Grid Partition I (Medium)
 *
 * You are given an m x n matrix grid of positive integers. Your task is to determine if it is possible to
 * make either one horizontal or one vertical cut on the grid such that:
 *
 * - Each of the two resulting sections formed by the cut is non-empty.
 *
 * - The sum of the elements in both sections is equal.
 *
 * Return true if such a partition exists; otherwise return false.
 *
 * Example 1:
 *
 * Input: grid = [[1,4],[2,3]]
 *
 * Output: true
 *
 * Explanation:
 *
 * A horizontal cut between row 0 and row 1 results in two non-empty sections, each with a sum of 5. Thus,
 * the answer is true.
 *
 * Example 2:
 *
 * Input: grid = [[1,3],[2,4]]
 *
 * Output: false
 *
 * Explanation:
 *
 * No horizontal or vertical cut results in two non-empty sections with equal sums. Thus, the answer is false.
 *
 * Constraints:
 *
 * - 1 <= m == grid.length <= 10^5
 *
 * - 1 <= n == grid[i].length <= 10^5
 *
 * - 2 <= m * n <= 10^5
 *
 * - 1 <= grid[i][j] <= 10^5
 */
public class Solution3546_EqualSumGridPartitionI_Approach1 {

    public boolean canPartitionGrid(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        long[][] sum = new long[m + 1][n + 1];
        long total = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                sum[i + 1][j + 1] =
                    sum[i + 1][j] + sum[i][j + 1] - sum[i][j] + grid[i][j];
                total += grid[i][j];
            }
        }
        for (int i = 0; i < m - 1; i++) {
            if (total == sum[i + 1][n] * 2) {
                return true;
            }
        }
        for (int i = 0; i < n - 1; i++) {
            if (total == sum[m][i + 1] * 2) {
                return true;
            }
        }
        return false;
    }
}
