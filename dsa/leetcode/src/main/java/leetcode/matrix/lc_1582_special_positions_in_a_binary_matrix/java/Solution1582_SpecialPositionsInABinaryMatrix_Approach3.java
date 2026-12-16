package leetcode.matrix.lc_1582_special_positions_in_a_binary_matrix.java;

// Problem: Special Positions in a Binary Matrix
// Approach 3/3: The Only-One Rule (Row[i]=1 & Col[j]=1) | Beats 100%
// Source: https://leetcode.com/problems/special-positions-in-a-binary-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1582 - Special Positions in a Binary Matrix (Easy)
 *
 * Given an m x n binary matrix mat, return the number of special positions in mat.
 *
 * A position (i, j) is called special if mat[i][j] == 1 and all other elements in row i and column j are 0
 * (rows and columns are 0-indexed).
 *
 * Example 1:
 *
 * Input: mat = [[1,0,0],[0,0,1],[1,0,0]]
 * Output: 1
 * Explanation: (1, 2) is a special position because mat[1][2] == 1 and all other elements in row 1 and
 * column 2 are 0.
 *
 * Example 2:
 *
 * Input: mat = [[1,0,0],[0,1,0],[0,0,1]]
 * Output: 3
 * Explanation: (0, 0), (1, 1) and (2, 2) are special positions.
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n <= 100
 *
 * - mat[i][j] is either 0 or 1.
 */
public class Solution1582_SpecialPositionsInABinaryMatrix_Approach3 {
    public int numSpecial(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[] row = new int[m];
        int[] col = new int[n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1) {
                    row[i]++;
                    col[j]++;
                }
            }
        }

        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == 1 && row[i] == 1 && col[j] == 1) {
                    ans++;
                }
            }
        }

        return ans;
    }
}
