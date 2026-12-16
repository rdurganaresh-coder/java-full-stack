package leetcode.matrix.lc_0999_available_captures_for_rook.java;

// Problem: Available Captures for Rook
// Approach 1/1: Available Captures For Rook | DFS Solution | O(1) Time & Space |💯% Efficient C++/Java Solution
// Source: https://leetcode.com/problems/available-captures-for-rook/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #999 - Available Captures for Rook (Easy)
 *
 * You are given an 8 x 8 matrix representing a chessboard. There is exactly one white rook represented by
 * 'R', some number of white bishops 'B', and some number of black pawns 'p'. Empty squares are represented
 * by '.'.
 *
 * A rook can move any number of squares horizontally or vertically (up, down, left, right) until it reaches
 * another piece or the edge of the board. A rook is attacking a pawn if it can move to the pawn's square in
 * one move.
 *
 * Note: A rook cannot move through other pieces, such as bishops or pawns. This means a rook cannot attack
 * a pawn if there is another piece blocking the path.
 *
 * Return the number of pawns the white rook is attacking.
 *
 * Example 1:
 *
 * Input: board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","R",".",
 * ".",".","p"],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."],[".",".",".","p",".","."
 * ,".","."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * In this example, the rook is attacking all the pawns.
 *
 * Example 2:
 *
 * Input: board = [[".",".",".",".",".",".","."],[".","p","p","p","p","p",".","."],[".","p","p","B","p","p",
 * ".","."],[".","p","B","R","B","p",".","."],[".","p","p","B","p","p",".","."],[".","p","p","p","p","p","."
 * ,"."],[".",".",".",".",".",".",".","."],[".",".",".",".",".",".",".","."]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * The bishops are blocking the rook from attacking any of the pawns.
 *
 * Example 3:
 *
 * Input: board = [[".",".",".",".",".",".",".","."],[".",".",".","p",".",".",".","."],[".",".",".","p",".",
 * ".",".","."],["p","p",".","R",".","p","B","."],[".",".",".",".",".",".",".","."],[".",".",".","B",".","."
 * ,".","."],[".",".",".","p",".",".",".","."],[".",".",".",".",".",".",".","."]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The rook is attacking the pawns at positions b5, d6, and f5.
 *
 * Constraints:
 *
 * - board.length == 8
 *
 * - board[i].length == 8
 *
 * - board[i][j] is either 'R', '.', 'B', or 'p'
 *
 * - There is exactly one cell with board[i][j] == 'R'
 */
public class Solution0999_AvailableCapturesForRook {
    public int dfs(char[][] board  , int x , int y) {
        int cnt = 0;
        for (int i = x - 1; i >= 0; i--) {
            if (board[i][y] == 'p') {
                cnt++;
                break;
            }
            if (board[i][y] == 'B') break;
        }
        for (int i = x + 1; i < 8; i++) {
            if (board[i][y] == 'p') {
                cnt++;
                break;
            }
            if (board[i][y] == 'B') break;
        }
        for (int j = y - 1; j >= 0; j--) {
            if (board[x][j] == 'p') {
                cnt++;
                break;
            }
            if (board[x][j] == 'B') break;
        }
        for (int j = y + 1; j < 8; j++) {
            if (board[x][j] == 'p') {
                cnt++;
                break;
            }
            if (board[x][j] == 'B') break;
        }
        return cnt;
    }

    public int numRookCaptures(char[][] board) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (board[i][j] == 'R') {
                    return dfs(board , i , j);
                }
            }
        }
        return 0;
    }
}
