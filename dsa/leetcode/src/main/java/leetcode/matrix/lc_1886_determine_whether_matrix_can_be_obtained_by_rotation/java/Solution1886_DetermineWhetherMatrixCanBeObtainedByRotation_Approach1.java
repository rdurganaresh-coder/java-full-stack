package leetcode.matrix.lc_1886_determine_whether_matrix_can_be_obtained_by_rotation.java;

// Problem: Determine Whether Matrix Can Be Obtained By Rotation
// Approach 1/2: Official Editorial #1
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
public class Solution1886_DetermineWhetherMatrixCanBeObtainedByRotation_Approach1 {

    public boolean findRotation(int[][] mat, int[][] target) {
        int n = mat.length;
        // at most 4 rotations
        for (int k = 0; k < 4; k++) {
            // rotation operation
            for (int i = 0; i < n / 2; i++) {
                for (int j = 0; j < (n + 1) / 2; j++) {
                    int temp = mat[i][j];
                    mat[i][j] = mat[n - 1 - j][i];
                    mat[n - 1 - j][i] = mat[n - 1 - i][n - 1 - j];
                    mat[n - 1 - i][n - 1 - j] = mat[j][n - 1 - i];
                    mat[j][n - 1 - i] = temp;
                }
            }

            if (isEqual(mat, target)) {
                return true;
            }
        }
        return false;
    }

    private boolean isEqual(int[][] mat, int[][] target) {
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (mat[i][j] != target[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}
