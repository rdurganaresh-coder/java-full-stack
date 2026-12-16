package leetcode.arrays.lc_2718_sum_of_matrix_after_queries.java;

// Problem: Sum of Matrix After Queries
// Approach 1/1: Starter Template
// Source: https://leetcode.com/problems/sum-of-matrix-after-queries/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2718 - Sum of Matrix After Queries (Medium)
 *
 * You are given an integer n and a 0-indexed 2D array queries where queries[i] = [type_i, index_i, val_i].
 *
 * Initially, there is a 0-indexed n x n matrix filled with 0's. For each query, you must apply one of the
 * following changes:
 *
 * - if type_i == 0, set the values in the row with index_i to val_i, overwriting any previous values.
 *
 * - if type_i == 1, set the values in the column with index_i to val_i, overwriting any previous values.
 *
 * Return the sum of integers in the matrix after all queries are applied.
 *
 * Example 1:
 *
 * Input: n = 3, queries = [[0,0,1],[1,2,2],[0,2,3],[1,0,4]]
 * Output: 23
 * Explanation: The image above describes the matrix after each query. The sum of the matrix after all
 * queries are applied is 23.
 *
 * Example 2:
 *
 * Input: n = 3, queries = [[0,0,4],[0,1,2],[1,0,1],[0,2,3],[1,2,1]]
 * Output: 17
 * Explanation: The image above describes the matrix after each query. The sum of the matrix after all
 * queries are applied is 17.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 *
 * - 1 <= queries.length <= 5 * 10^4
 *
 * - queries[i].length == 3
 *
 * - 0 <= type_i <= 1
 *
 * - 0 <= index_i < n
 *
 * - 0 <= val_i <= 10^5
 */
public class Solution2718_SumOfMatrixAfterQueries {
    public long matrixSumQueries(int n, int[][] queries) {
        
    }
}
