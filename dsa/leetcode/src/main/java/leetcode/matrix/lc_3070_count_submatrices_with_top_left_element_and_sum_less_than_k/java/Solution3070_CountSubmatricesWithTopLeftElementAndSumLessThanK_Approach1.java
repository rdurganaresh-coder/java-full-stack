package leetcode.matrix.lc_3070_count_submatrices_with_top_left_element_and_sum_less_than_k.java;

// Problem: Count Submatrices with Top-Left Element and Sum Less Than k
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3070 - Count Submatrices with Top-Left Element and Sum Less Than k (Medium)
 *
 * You are given a 0-indexed integer matrix grid and an integer k.
 *
 * Return the number of submatrices that contain the top-left element of the grid, and have a sum less than
 * or equal to k.
 *
 * Example 1:
 *
 * Input: grid = [[7,6,3],[6,6,1]], k = 18
 * Output: 4
 * Explanation: There are only 4 submatrices, shown in the image above, that contain the top-left element of
 * grid, and have a sum less than or equal to 18.
 *
 * Example 2:
 *
 * Input: grid = [[7,2,9],[1,5,0],[2,6,6]], k = 20
 * Output: 6
 * Explanation: There are only 6 submatrices, shown in the image above, that contain the top-left element of
 * grid, and have a sum less than or equal to 20.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= n, m <= 1000
 *
 * - 0 <= grid[i][j] <= 1000
 *
 * - 1 <= k <= 10^9
 */
public class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1 {

    public int countSubmatrices(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[] cols = new int[n];
        int res = 0;

        for (int i = 0; i < m; i++) {
            int rows = 0;
            for (int j = 0; j < n; j++) {
                cols[j] += grid[i][j];
                rows += cols[j];
                if (rows <= k) {
                    res++;
                }
            }
        }

        return res;
    }
}
