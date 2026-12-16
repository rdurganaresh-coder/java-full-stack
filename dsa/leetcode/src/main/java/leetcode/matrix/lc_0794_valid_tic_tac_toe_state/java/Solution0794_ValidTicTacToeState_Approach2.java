package leetcode.matrix.lc_0794_valid_tic_tac_toe_state.java;

// Problem: Valid Tic-Tac-Toe State
// Approach 2/2: Solution ✅ JAVA🔥Beats 100% |🔥0 ms |🔥O(1) |🔥O(1)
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
public class Solution0794_ValidTicTacToeState_Approach2 {
    private String[] board;
    private int xMoves = 0, oMoves = 0;

    public boolean validTicTacToe(String[] board) {
        this.board = board;

        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) {
                char ch = board[i].charAt(j);
                if (ch == 'X')
                    ++xMoves; // count player moves
                else if (ch == 'O')
                    ++oMoves;
            }

        return boardValidation();
    }

    private boolean boardValidation() {
        //X goes first means X-Moves will always >= O-Moves
        if (oMoves > xMoves)
            return false;

        //players take turns means the difference will always 0 or 1
        if (xMoves > oMoves + 1)
            return false;

        boolean xWin = winner('X');
        boolean oWin = winner('O');

        //both players can't win
        if (xWin && oWin)
            return false;

        //game ends when one player wins
        if (xWin && xMoves == oMoves) // if player X wins the X moves will be more than O
            return false;

        //game ends when one player wins
        if (oWin && xMoves > oMoves) // if player O wins the X Moves will be equal to O
            return false;

        return true;
    }

    private boolean winner(char player) {
        if (board[0].charAt(0) == player && board[1].charAt(1) == player && board[2].charAt(2) == player)
            return true;
        if (board[0].charAt(2) == player && board[1].charAt(1) == player && board[2].charAt(0) == player)
            return true;

        for (int i = 0; i < 3; i++) {
            if (board[i].charAt(0) == player && board[i].charAt(1) == player && board[i].charAt(2) == player)
                return true;
            if (board[0].charAt(i) == player && board[1].charAt(i) == player && board[2].charAt(i) == player)
                return true;
        }

        return false;
    }
}
