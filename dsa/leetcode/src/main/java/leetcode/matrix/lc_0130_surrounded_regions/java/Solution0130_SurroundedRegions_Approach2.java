package leetcode.matrix.lc_0130_surrounded_regions.java;

// Problem: Surrounded Regions
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/surrounded-regions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #130 - Surrounded Regions (Medium)
 *
 * You are given an m x n matrix board containing letters 'X' and 'O', capture regions that are surrounded:
 *
 * - Connect: A cell is connected to adjacent cells horizontally or vertically.
 *
 * - Region: To form a region connect every 'O' cell.
 *
 * - Surround: A region is surrounded if none of the 'O' cells in that region are on the edge of the board.
 * Such regions are completely enclosed by 'X' cells.
 *
 * To capture a surrounded region, replace all 'O's with 'X's in-place within the original board. You do not
 * need to return anything.
 *
 * Example 1:
 *
 * Input: board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]
 *
 * Output: [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]
 *
 * Explanation:
 *
 * In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot
 * be surrounded.
 *
 * Example 2:
 *
 * Input: board = [["X"]]
 *
 * Output: [["X"]]
 *
 * Constraints:
 *
 * - m == board.length
 *
 * - n == board[i].length
 *
 * - 1 <= m, n <= 200
 *
 * - board[i][j] is 'X' or 'O'.
 */
public class Solution0130_SurroundedRegions_Approach2 {

    public void solve(char[][] board) {
        int nRows = board.length;
        int nCols = board[0].length;

        // 1a) Capture unsurrounded regions - top and bottom row (O -> T)
        for (int i = 0; i < nCols; i++) {
            if (board[0][i] == 'O') dfs(board, 0, i);
            if (board[nRows - 1][i] == 'O') dfs(board, nRows - 1, i);
        }

        // 1b) Capture unsurrounded regions - Left and right columns (O -> T)
        for (int i = 0; i < nRows; i++) {
            if (board[i][0] == 'O') dfs(board, i, 0);
            if (board[i][nCols - 1] == 'O') dfs(board, i, nCols - 1);
        }

        for (int r = 0; r < nRows; r++) {
            for (int c = 0; c < nCols; c++) {
                if (board[r][c] == 'O') board[r][c] = 'X'; // 2) Capture surrounded regions (O -> X)
                if (board[r][c] == 'T') board[r][c] = 'O'; // 3) Uncapture unsurrounded regions (T- O)
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        int nRows = board.length;
        int nCols = board[0].length;
        if (
            r < 0 || c < 0 || r >= nRows || c >= nCols || board[r][c] != 'O'
        ) return;

        board[r][c] = 'T';
        dfs(board, r + 1, c);
        dfs(board, r - 1, c);
        dfs(board, r, c + 1);
        dfs(board, r, c - 1);
    }
}
