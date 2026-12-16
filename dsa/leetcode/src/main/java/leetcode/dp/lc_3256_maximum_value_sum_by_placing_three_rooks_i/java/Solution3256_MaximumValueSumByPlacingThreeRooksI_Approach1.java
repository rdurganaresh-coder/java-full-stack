package leetcode.dp.lc_3256_maximum_value_sum_by_placing_three_rooks_i.java;

// Problem: Maximum Value Sum by Placing Three Rooks I
// Approach 1/2: 🚀 [C++/Python/Java] Optimal O(M * N) Prefix/Suffix Top-3 Pruning | 100% Speed 🔥
// Source: https://leetcode.com/problems/maximum-value-sum-by-placing-three-rooks-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3256 - Maximum Value Sum by Placing Three Rooks I (Hard)
 *
 * You are given a m x n 2D array board representing a chessboard, where board[i][j] represents the value of
 * the cell (i, j).
 *
 * Rooks in the same row or column attack each other. You need to place three rooks on the chessboard such
 * that the rooks do not attack each other.
 *
 * Return the maximum sum of the cell values on which the rooks are placed.
 *
 * Example 1:
 *
 * Input: board = [[-3,1,1,1],[-3,1,-3,1],[-3,2,1,1]]
 *
 * Output: 4
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 2), (1, 3), and (2, 1) for a sum of 1 + 1 + 2 = 4.
 *
 * Example 2:
 *
 * Input: board = [[1,2,3],[4,5,6],[7,8,9]]
 *
 * Output: 15
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 0), (1, 1), and (2, 2) for a sum of 1 + 5 + 9 = 15.
 *
 * Example 3:
 *
 * Input: board = [[1,1,1],[1,1,1],[1,1,1]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * We can place the rooks in the cells (0, 2), (1, 1), and (2, 0) for a sum of 1 + 1 + 1 = 3.
 *
 * Constraints:
 *
 * - 3 <= m == board.length <= 100
 *
 * - 3 <= n == board[i].length <= 100
 *
 * - -10^9 <= board[i][j] <= 10^9
 */
public class Solution3256_MaximumValueSumByPlacingThreeRooksI_Approach1 {
    public long maximumValueSum(int[][] board) {
        int m = board.length, n = board[0].length;
        long[][][] rowTop = new long[m][3][2];
        for (int r = 0; r < m; r++) {
            long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;
            int c1 = -1, c2 = -1, c3 = -1;
            for (int c = 0; c < n; c++) {
                long v = board[r][c];
                if (v > max1) {
                    max3 = max2; c3 = c2;
                    max2 = max1; c2 = c1;
                    max1 = v; c1 = c;
                } else if (v > max2) {
                    max3 = max2; c3 = c2;
                    max2 = v; c2 = c;
                } else if (v > max3) {
                    max3 = v; c3 = c;
                }
            }
            rowTop[r][0] = new long[]{max1, c1};
            rowTop[r][1] = new long[]{max2, c2};
            rowTop[r][2] = new long[]{max3, c3};
        }

        long[][][] pref = new long[m][3][2];
        pref[0] = rowTop[0];
        for (int i = 1; i < m; i++) pref[i] = mergeTop3(pref[i - 1], rowTop[i]);

        long[][][] suff = new long[m][3][2];
        suff[m - 1] = rowTop[m - 1];
        for (int i = m - 2; i >= 0; i--) suff[i] = mergeTop3(suff[i + 1], rowTop[i]);

        long ans = Long.MIN_VALUE;
        for (int i = 1; i < m - 1; i++) {
            for (int p = 0; p < 3; p++) {
                long v1 = pref[i - 1][p][0], c1 = pref[i - 1][p][1];
                for (int q = 0; q < 3; q++) {
                    long v2 = rowTop[i][q][0], c2 = rowTop[i][q][1];
                    if (c2 == c1) continue;
                    for (int r = 0; r < 3; r++) {
                        long v3 = suff[i + 1][r][0], c3 = suff[i + 1][r][1];
                        if (c3 != c1 && c3 != c2) ans = Math.max(ans, v1 + v2 + v3);
                    }
                }
            }
        }
        return ans;
    }

    private long[][] mergeTop3(long[][] a, long[][] b) {
        long[][] comb = new long[6][2];
        System.arraycopy(a, 0, comb, 0, 3);
        System.arraycopy(b, 0, comb, 3, 3);
        Arrays.sort(comb, (x, y) -> Long.compare(y[0], x[0]));
        long[][] res = new long[3][2];
        int count = 0;
        for (long[] item : comb) {
            boolean exists = false;
            for (int k = 0; k < count; k++) {
                if (res[k][1] == item[1]) { exists = true; break; }
            }
            if (!exists) {
                res[count++] = item;
                if (count == 3) break;
            }
        }
        return res;
    }
}
