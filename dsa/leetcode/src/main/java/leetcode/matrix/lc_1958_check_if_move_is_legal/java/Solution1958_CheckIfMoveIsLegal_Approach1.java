package leetcode.matrix.lc_1958_check_if_move_is_legal.java;

// Problem: Check if Move is Legal
// Approach 1/2: 1958. Check if Move is Legal
// Source: https://leetcode.com/problems/check-if-move-is-legal/

import java.util.*;

package Graphs.Medium;

// Solution Class
/**
 * [PROBLEM STATEMENT]
 * #1958 - Check if Move is Legal (Medium)
 *
 * You are given a 0-indexed 8 x 8 grid board, where board[r][c] represents the cell (r, c) on a game board.
 * On the board, free cells are represented by '.', white cells are represented by 'W', and black cells are
 * represented by 'B'.
 *
 * Each move in this game consists of choosing a free cell and changing it to the color you are playing as
 * (either white or black). However, a move is only legal if, after changing it, the cell becomes the
 * endpoint of a good line (horizontal, vertical, or diagonal).
 *
 * A good line is a line of three or more cells (including the endpoints) where the endpoints of the line
 * are one color, and the remaining cells in the middle are the opposite color (no cells in the line are
 * free). You can find examples for good lines in the figure below:
 *
 * Given two integers rMove and cMove and a character color representing the color you are playing as (white
 * or black), return true if changing cell (rMove, cMove) to color color is a legal move, or false if it is
 * not legal.
 *
 * Example 1:
 *
 * Input: board = [[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."],[".",".",".","W",".",
 * ".",".","."],[".",".",".","W",".",".",".","."],["W","B","B",".","W","W","W","B"],[".",".",".","B",".","."
 * ,".","."],[".",".",".","B",".",".",".","."],[".",".",".","W",".",".",".","."]], rMove = 4, cMove = 3,
 * color = "B"
 * Output: true
 * Explanation: '.', 'W', and 'B' are represented by the colors blue, white, and black respectively, and
 * cell (rMove, cMove) is marked with an 'X'.
 * The two good lines with the chosen cell as an endpoint are annotated above with the red rectangles.
 *
 * Example 2:
 *
 * Input: board = [[".",".",".",".",".",".",".","."],[".","B",".",".","W",".",".","."],[".",".","W",".",".",
 * ".",".","."],[".",".",".","W","B",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".",".","B","W"
 * ,".","."],[".",".",".",".",".",".","W","."],[".",".",".",".",".",".",".","B"]], rMove = 4, cMove = 4,
 * color = "W"
 * Output: false
 * Explanation: While there are good lines with the chosen cell as a middle cell, there are no good lines
 * with the chosen cell as an endpoint.
 *
 * Constraints:
 *
 * - board.length == board[r].length == 8
 *
 * - 0 <= rMove, cMove < 8
 *
 * - board[rMove][cMove] == '.'
 *
 * - color is either 'B' or 'W'.
 */
public class Solution1958_CheckIfMoveIsLegal_Approach1 {
  // All 8 directions: 4 cardinal + 4 diagonal
  private static final int[][] direction = {
      { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 },
      { 1, 1 }, { 1, -1 }, { -1, 1 }, { -1, -1 }
  };

  // Method to determine if placing color at (rMove, cMove) is a legal move
  public boolean checkMove(char[][] board, int rMove, int cMove, char color) {
    // Guard: placed cell must be free (implied by constraints)
    if (board[rMove][cMove] != '.') {
      return false;
    }

    // Check all 8 directions for at least one valid good line
    for (int[] dir : direction) {
      if (this.isGoodLine(board, rMove + dir[0], cMove + dir[1], color, dir, 0)) {
        return true;
      }
    }

    return false;
  }

  // Walk in direction dir; return true if a good line is found
  // move = number of opponent pieces passed so far
  private boolean isGoodLine(char[][] board, int row, int col, char color, int[] dir, int move) {
    // Out of bounds: line is broken
    if (row < 0 || row >= 8 || col < 0 || col >= 8) {
      return false;
    }

    // Free cell: line is broken
    if (board[row][col] == '.') {
      return false;
    }

    // Same-color terminator: valid only if at least one opponent piece was passed
    if (board[row][col] == color) {
      return move >= 1;
    }

    // Opponent piece: continue walking
    return this.isGoodLine(board, row + dir[0], col + dir[1], color, dir, move + 1);
  }
}

// Main Class
public class _1958_Check_if_Move_is_Legal {
  // Main method to test checkMove
  public static void main(String[] args) {
    char[][] board = new char[][] {
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' },
        { 'W', 'B', 'B', '.', 'W', 'W', 'W', 'B' },
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'B', '.', '.', '.', '.' },
        { '.', '.', '.', 'W', '.', '.', '.', '.' }
    };
    int rMove = 4;
    int cMove = 3;
    char color = 'B';

    boolean result = new Solution1958_CheckIfMoveIsLegal_Approach1().checkMove(board, rMove, cMove, color);

    System.out.println("There is" + (result ? " " : " not ") + "a good line in the board.");
  }
}
