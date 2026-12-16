package leetcode.matrix.lc_0782_transform_to_chessboard.java;

// Problem: Transform to Chessboard
// Approach 1/1: Java | O(n²) | XOR Validation + Greedy Swap Counting 
// Source: https://leetcode.com/problems/transform-to-chessboard/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #782 - Transform to Chessboard (Hard)
 *
 * You are given an n x n binary grid board. In each move, you can swap any two rows with each other, or any
 * two columns with each other.
 *
 * Return the minimum number of moves to transform the board into a chessboard board. If the task is
 * impossible, return -1.
 *
 * A chessboard board is a board where no 0's and no 1's are 4-directionally adjacent.
 *
 * Example 1:
 *
 * Input: board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]]
 * Output: 2
 * Explanation: One potential sequence of moves is shown.
 * The first move swaps the first and second column.
 * The second move swaps the second and third row.
 *
 * Example 2:
 *
 * Input: board = [[0,1],[1,0]]
 * Output: 0
 * Explanation: Also note that the board with 0 in the top left corner, is also a valid chessboard.
 *
 * Example 3:
 *
 * Input: board = [[1,0],[1,0]]
 * Output: -1
 * Explanation: No matter what sequence of moves you make, you cannot end with a valid chessboard.
 *
 * Constraints:
 *
 * - n == board.length
 *
 * - n == board[i].length
 *
 * - 2 <= n <= 30
 *
 * - board[i][j] is either 0 or 1.
 */
public class Solution0782_TransformToChessboard {
    public int movesToChessboard(int[][] board) {
        int n = board.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if ((board[0][0] ^ board[i][0] ^ board[0][j] ^ board[i][j]) == 1) {
                    return -1;
                }
            }
        }

        int rowOnes = 0;
        int colOnes = 0;
        int rowMatches = 0;
        int colMatches = 0;

        for (int i = 0; i < n; i++) {
            rowOnes += board[0][i];
            colOnes += board[i][0];

            if (board[i][0] == (i & 1)) {
                rowMatches++;
            }

            if (board[0][i] == (i & 1)) {
                colMatches++;
            }
        }

        if (rowOnes != n / 2 && rowOnes != (n + 1) / 2) {
            return -1;
        }

        if (colOnes != n / 2 && colOnes != (n + 1) / 2) {
            return -1;
        }

        if ((n & 1) == 0) {
            rowMatches = Math.min(rowMatches, n - rowMatches);
            colMatches = Math.min(colMatches, n - colMatches);
        } else {
            if ((rowMatches & 1) == 1) {
                rowMatches = n - rowMatches;
            }

            if ((colMatches & 1) == 1) {
                colMatches = n - colMatches;
            }
        }

        return (rowMatches + colMatches) / 2;
    }
}
