package leetcode.matrix.lc_1886_determine_whether_matrix_can_be_obtained_by_rotation.java;

// Problem: Determine Whether Matrix Can Be Obtained By Rotation
// Approach 2/2: ✅ Transpose + Reverse Rows | Visualization 
// Source: https://leetcode.com/problems/determine-whether-matrix-can-be-obtained-by-rotation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1886 - Determine Whether Matrix Can Be Obtained By Rotation (Easy)
 *
 * Given two n x n binary matrices mat and target, return true if it is possible to make mat equal to target
 * by rotating mat in 90-degree increments, or false otherwise.
 *
 * Example 1:
 *
 * Input: mat = [[0,1],[1,0]], target = [[1,0],[0,1]]
 * Output: true
 * Explanation: We can rotate mat 90 degrees clockwise to make mat equal target.
 *
 * Example 2:
 *
 * Input: mat = [[0,1],[1,1]], target = [[1,0],[0,1]]
 * Output: false
 * Explanation: It is impossible to make mat equal to target by rotating mat.
 *
 * Example 3:
 *
 * Input: mat = [[0,0,0],[0,1,0],[1,1,1]], target = [[1,1,1],[0,1,0],[0,0,0]]
 * Output: true
 * Explanation: We can rotate mat 90 degrees clockwise two times to make mat equal target.
 *
 * Constraints:
 *
 * - n == mat.length == target.length
 *
 * - n == mat[i].length == target[i].length
 *
 * - 1 <= n <= 10
 *
 * - mat[i][j] and target[i][j] are either 0 or 1.
 */
public class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach2 {
    public boolean findRotation(int[][] mat, int[][] target) {
        for (int i = 0; i < 4; i++) {
            if (isEqual(mat, target)) return true;
            rotate(mat);
        }
        return false;
    }

    private void rotate(int[][] mat) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[i][n - 1 - j];
                mat[i][n - 1 - j] = temp;
            }
        }
    }

    private boolean isEqual(int[][] mat, int[][] target) {
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {
                if (mat[i][j] != target[i][j]) return false;
            }
        }
        return true;
    }
}
