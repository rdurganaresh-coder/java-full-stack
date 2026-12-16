package leetcode.two_pointers.lc_1861_rotating_the_box.java;

// Problem: Rotating the Box
// Approach 3/3: Official Editorial #3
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
public class Solution1861_RotatingTheBox_Approach3 {

    public char[][] rotateTheBox(char[][] box) {
        int m = box.length;
        int n = box[0].length;
        char[][] result = new char[n][m];

        // Initialize the result grid with '.'
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                result[i][j] = '.';
            }
        }

        // Apply gravity to let stones fall to the lowest possible empty cell in each column
        for (int i = 0; i < m; i++) {
            int lowestRowWithEmptyCell = n - 1;
            // Process each cell in row `i` in reversed order
            for (int j = n - 1; j >= 0; j--) {
                // Found a stone - let it fall to the lowest empty cell
                if (box[i][j] == '#') {
                    // Place it in the correct position in the rotated grid
                    result[lowestRowWithEmptyCell][m - i - 1] = '#';
                    lowestRowWithEmptyCell--;
                }
                // Found an obstacle - reset `lowestRowWithEmptyCell` to the row directly above it
                if (box[i][j] == '*') {
                    // Place the obstacle in the correct position in the rotated grid
                    result[j][m - i - 1] = '*';
                    lowestRowWithEmptyCell = j - 1;
                }
            }
        }
        return result;
    }
}
