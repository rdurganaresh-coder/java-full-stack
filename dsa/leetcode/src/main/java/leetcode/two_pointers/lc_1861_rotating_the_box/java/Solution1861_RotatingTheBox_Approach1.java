package leetcode.two_pointers.lc_1861_rotating_the_box.java;

// Problem: Rotating the Box
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/rotating-the-box/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1861 - Rotating the Box (Medium)
 *
 * You are given an m x n matrix of characters boxGrid representing a side-view of a box. Each cell of the
 * box is one of the following:
 *
 * - A stone '#'
 *
 * - A stationary obstacle '*'
 *
 * - Empty '.'
 *
 * The box is rotated 90 degrees clockwise, causing some of the stones to fall due to gravity. Each stone
 * falls down until it lands on an obstacle, another stone, or the bottom of the box. Gravity does not
 * affect the obstacles' positions, and the inertia from the box's rotation does not affect the stones'
 * horizontal positions.
 *
 * It is guaranteed that each stone in boxGrid rests on an obstacle, another stone, or the bottom of the box.
 *
 * Return an n x m matrix representing the box after the rotation described above.
 *
 * Example 1:
 *
 * Input: boxGrid = [["#",".","#"]]
 * Output: [["."],
 *          ["#"],
 *          ["#"]]
 *
 * Example 2:
 *
 * Input: boxGrid = [["#",".","*","."],
 *               ["#","#","*","."]]
 * Output: [["#","."],
 *          ["#","#"],
 *          ["*","*"],
 *          [".","."]]
 *
 * Example 3:
 *
 * Input: boxGrid = [["#","#","*",".","*","."],
 *               ["#","#","#","*",".","."],
 *               ["#","#","#",".","#","."]]
 * Output: [[".","#","#"],
 *          [".","#","#"],
 *          ["#","#","*"],
 *          ["#","*","."],
 *          ["#",".","*"],
 *          ["#",".","."]]
 *
 * Constraints:
 *
 * - m == boxGrid.length
 *
 * - n == boxGrid[i].length
 *
 * - 1 <= m, n <= 500
 *
 * - boxGrid[i][j] is either '#', '*', or '.'.
 */
public class Solution1861_RotatingTheBox_Approach1 {

    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        char[][] result = new char[n][m];

        // Create the transpose of the input grid in `result`
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = box[j][i];
            }
        }

        // Reverse each row in the transpose grid to complete the 90° rotation
        for (int i = 0; i < n; i++) {
            reverse(result[i]);
        }

        // Apply gravity to let stones fall to the lowest possible empty cell in each column
        for (int j = 0; j < m; j++) {
            // Process each cell in column `j` from bottom to top
            for (int i = n - 1; i >= 0; i--) {
                if (result[i][j] == '.') { // Found an empty cell; check if a stone can fall into it
                    int nextRowWithStone = -1;

                    // Look for a stone directly above the empty cell `result[i][j]`
                    for (int k = i - 1; k >= 0; k--) {
                        if (result[k][j] == '*') break; // Obstacle blocks any stones above
                        if (result[k][j] == '#') { // Stone found with no obstacles in between
                            nextRowWithStone = k;
                            break;
                        }
                    }

                    // If a stone was found above, let it fall into the empty cell `result[i][j]`
                    if (nextRowWithStone != -1) {
                        result[nextRowWithStone][j] = '.';
                        result[i][j] = '#';
                    }
                }
            }
        }
        return result;
    }

    // Helper function to reverse an array
    private void reverse(char[] row) {
        int left = 0;
        int right = row.length - 1;
        while (left < right) {
            char temp = row[left];
            row[left] = row[right];
            row[right] = temp;
            left++;
            right--;
        }
    }
}
