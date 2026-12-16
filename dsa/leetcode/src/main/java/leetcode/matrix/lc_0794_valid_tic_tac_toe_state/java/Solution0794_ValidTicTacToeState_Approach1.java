package leetcode.matrix.lc_0794_valid_tic_tac_toe_state.java;

// Problem: Valid Tic-Tac-Toe State
// Approach 1/2: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/valid-tic-tac-toe-state/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #794 - Valid Tic-Tac-Toe State (Medium)
 *
 * Given a Tic-Tac-Toe board as a string array board, return true if and only if it is possible to reach
 * this board position during the course of a valid tic-tac-toe game.
 *
 * The board is a 3 x 3 array that consists of characters ' ', 'X', and 'O'. The ' ' character represents an
 * empty square.
 *
 * Here are the rules of Tic-Tac-Toe:
 *
 * - Players take turns placing characters into empty squares ' '.
 *
 * - The first player always places 'X' characters, while the second player always places 'O' characters.
 *
 * - 'X' and 'O' characters are always placed into empty squares, never filled ones.
 *
 * - The game ends when there are three of the same (non-empty) character filling any row, column, or diagonal.
 *
 * - The game also ends if all squares are non-empty.
 *
 * - No more moves can be played if the game is over.
 *
 * Example 1:
 *
 * Input: board = ["O  ","   ","   "]
 * Output: false
 * Explanation: The first player always plays "X".
 *
 * Example 2:
 *
 * Input: board = ["XOX"," X ","   "]
 * Output: false
 * Explanation: Players take turns making moves.
 *
 * Example 3:
 *
 * Input: board = ["XOX","O O","XOX"]
 * Output: true
 *
 * Constraints:
 *
 * - board.length == 3
 *
 * - board[i].length == 3
 *
 * - board[i][j] is either 'X', 'O', or ' '.
 */
public class Solution0794_ValidTicTacToeState_Approach1 {
    public boolean validTicTacToe(String[] board) {
        int countX = 0, countO = 0;
        
        for (String row : board) {
            for (char cell : row.toCharArray()) {
                if (cell == 'X') countX++;
                if (cell == 'O') countO++;
            }
        }
        
        if (countO > countX || countX > countO + 1) return false;
        
        boolean xWins = isWinner(board, 'X');
        boolean oWins = isWinner(board, 'O');

        if (xWins && oWins) return false;
        if (xWins && countX != countO + 1) return false;
        if (oWins && countX != countO) return false;
        
        return true;
    }
    
    private boolean isWinner(String[] board, char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i].equals("" + player + player + player) || 
                (board[0].charAt(i) == player &&
                 board[1].charAt(i) == player &&
                 board[2].charAt(i) == player)) {
                return true;
            }
        }
        return (board[0].charAt(0) == player &&
                board[1].charAt(1) == player &&
                board[2].charAt(2) == player) ||
               (board[0].charAt(2) == player &&
                board[1].charAt(1) == player &&
                board[2].charAt(0) == player);
    }
}
