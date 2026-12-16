package leetcode.matrix.lc_2536_increment_submatrices_by_one.java;

// Problem: Increment Submatrices by One
// Approach 3/3: ⚡️Solution of the Day || 🎯96.92% Beats ||💤All in One Solution
// Source: https://leetcode.com/problems/increment-submatrices-by-one/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2536 - Increment Submatrices by One (Medium)
 *
 * You are given a positive integer n, indicating that we initially have an n x n 0-indexed integer matrix
 * mat filled with zeroes.
 *
 * You are also given a 2D integer array query. For each query[i] = [row1_i, col1_i, row2_i, col2_i], you
 * should do the following operation:
 *
 * - Add 1 to every element in the submatrix with the top left corner (row1_i, col1_i) and the bottom right
 * corner (row2_i, col2_i). That is, add 1 to mat[x][y] for all row1_i <= x <= row2_i and col1_i <= y <=
 * col2_i.
 *
 * Return the matrix mat after performing every query.
 *
 * Example 1:
 *
 * Input: n = 3, queries = [[1,1,2,2],[0,0,1,1]]
 * Output: [[1,1,0],[1,2,1],[0,1,1]]
 * Explanation: The diagram above shows the initial matrix, the matrix after the first query, and the matrix
 * after the second query.
 * - In the first query, we add 1 to every element in the submatrix with the top left corner (1, 1) and
 * bottom right corner (2, 2).
 * - In the second query, we add 1 to every element in the submatrix with the top left corner (0, 0) and
 * bottom right corner (1, 1).
 *
 * Example 2:
 *
 * Input: n = 2, queries = [[0,0,1,1]]
 * Output: [[1,1],[1,1]]
 * Explanation: The diagram above shows the initial matrix and the matrix after the first query.
 * - In the first query we add 1 to every element in the matrix.
 *
 * Constraints:
 *
 * - 1 <= n <= 500
 *
 * - 1 <= queries.length <= 10^4
 *
 * - 0 <= row1_i <= row2_i < n
 *
 * - 0 <= col1_i <= col2_i < n
 */
public class Solution2536_IncrementSubmatricesByOne_Approach3 {
    public int[][] rangeAddQueries(int n, int[][] Q) {
        int[][] res = new int[n][n];
        for (var q : Q) {
            int r0 = q[0], c0 = q[1], r1 = q[2]+1, c1 = q[3]+1;
            res[r0][c0]++;
            if (c1 < n) res[r0][c1]--;
            if (r1 < n) {
                res[r1][c0]--;
                if (c1 < n) res[r1][c1]++;
            }
        }

        for (int i = 0; i < n; i++) for (int j = 1; j < n; j++)
            res[i][j] += res[i][j-1];

        for (int i = 1; i < n; i++) for (int j = 0; j < n; j++)
            res[i][j] += res[i-1][j];

        return res;
    }
}
