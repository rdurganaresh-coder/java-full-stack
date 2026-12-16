package leetcode.matrix.lc_0289_game_of_life.java;

// Problem: Game of Life
// Approach 1/1: [Beats 100%🔥] | In-place Constant Space🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/game-of-life/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #289 - Game of Life (Medium)
 *
 * According to Wikipedia's article: "The Game of Life, also known simply as Life, is a cellular automaton
 * devised by the British mathematician John Horton Conway in 1970."
 *
 * The board is made up of an m x n grid of cells, where each cell has an initial state: live (represented
 * by a 1) or dead (represented by a 0). Each cell interacts with its eight neighbors (horizontal, vertical,
 * diagonal) using the following four rules (taken from the above Wikipedia article):
 *
 * - Any live cell with fewer than two live neighbors dies as if caused by under-population.
 *
 * - Any live cell with two or three live neighbors lives on to the next generation.
 *
 * - Any live cell with more than three live neighbors dies, as if by over-population.
 *
 * - Any dead cell with exactly three live neighbors becomes a live cell, as if by reproduction.
 *
 * The next state of the board is determined by applying the above rules simultaneously to every cell in the
 * current state of the m x n grid board. In this process, births and deaths occur simultaneously.
 *
 * Given the current state of the board, update the board to reflect its next state.
 *
 * Note that you do not need to return anything.
 *
 * Example 1:
 *
 * Input: board = [[0,1,0],[0,0,1],[1,1,1],[0,0,0]]
 * Output: [[0,0,0],[1,0,1],[0,1,1],[0,1,0]]
 *
 * Example 2:
 *
 * Input: board = [[1,1],[1,0]]
 * Output: [[1,1],[1,1]]
 *
 * Constraints:
 *
 * - m == board.length
 *
 * - n == board[i].length
 *
 * - 1 <= m, n <= 25
 *
 * - board[i][j] is 0 or 1.
 *
 * Follow up:
 *
 * - Could you solve it in-place? Remember that the board needs to be updated simultaneously: You cannot
 * update some cells first and then use their updated values to update other cells.
 *
 * - In this question, we represent the board using a 2D array. In principle, the board is infinite, which
 * would cause problems when the active area encroaches upon the border of the array (i.e., live cells reach
 * the border). How would you address these problems?
 */
public class Solution0289_GameOfLife {
    public void gameOfLife(int[][] board) {
        int n = board.length;
        int m = board[0].length;

        // First pass: **Mark** temporary state changes
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                int liveNeighbors = countLiveNeighbors(board, i, j);

                if (board[i][j] == 1) { // Current cell is live
                    if (liveNeighbors < 2 || liveNeighbors > 3) {
                        board[i][j] = 2; // live -> dead
                    }
                } else { // Current cell is dead
                    if (liveNeighbors == 3) {
                        board[i][j] = 3; // dead -> live
                    }
                }
            }
        }

        // Second pass: **Finalize** state changes
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == 2) {
                    board[i][j] = 0; // Finalize live -> dead
                } else if (board[i][j] == 3) {
                    board[i][j] = 1; // Finalize dead -> live
                }
            }
        }
    }

    private int countLiveNeighbors(int[][] board, int i, int j) {
        int count = 0;
        int n = board.length;
        int m = board[0].length;

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int d = 0; d < 8; d++) {
            int ni = i + dx[d];
            int nj = j + dy[d];

            if (ni >= 0 && ni < n && nj >= 0 && nj < m) {
                // Neighbors that were originally live
                if (board[ni][nj] == 1 || board[ni][nj] == 2) {
                    count++;
                }
            }
        }
        return count;
    }
}
