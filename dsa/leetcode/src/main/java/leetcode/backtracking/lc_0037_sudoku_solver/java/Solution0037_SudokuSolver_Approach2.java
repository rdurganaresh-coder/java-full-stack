package leetcode.backtracking.lc_0037_sudoku_solver.java;

// Problem: Sudoku Solver
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/sudoku-solver/

import java.util.*;

//this problem is easier than it looks
//mix of search a 2d matrix and valid sudoku

/**
 * [PROBLEM STATEMENT]
 * #37 - Sudoku Solver (Hard)
 *
 * Write a program to solve a Sudoku puzzle by filling the empty cells.
 *
 * A sudoku solution must satisfy all of the following rules:
 *
 * - Each of the digits 1-9 must occur exactly once in each row.
 *
 * - Each of the digits 1-9 must occur exactly once in each column.
 *
 * - Each of the digits 1-9 must occur exactly once in each of the 9 3x3 sub-boxes of the grid.
 *
 * The '.' character indicates empty cells.
 *
 * Example 1:
 *
 * Input: board = [["5","3",".",".","7",".",".",".","."],["6",".",".","1","9","5",".",".","."],[".","9","8",
 * ".",".",".",".","6","."],["8",".",".",".","6",".",".",".","3"],["4",".",".","8",".","3",".",".","1"],["7"
 * ,".",".",".","2",".",".",".","6"],[".","6",".",".",".",".","2","8","."],[".",".",".","4","1","9",".",".",
 * "5"],[".",".",".",".","8",".",".","7","9"]]
 * Output: [["5","3","4","6","7","8","9","1","2"],["6","7","2","1","9","5","3","4","8"],["1","9","8","3","4"
 * ,"2","5","6","7"],["8","5","9","7","6","1","4","2","3"],["4","2","6","8","5","3","7","9","1"],["7","1","3
 * ","9","2","4","8","5","6"],["9","6","1","5","3","7","2","8","4"],["2","8","7","4","1","9","6","3","5"],["
 * 3","4","5","2","8","6","1","7","9"]]
 * Explanation: The input board is shown above and the only valid solution is shown below:
 *
 * Constraints:
 *
 * - board.length == 9
 *
 * - board[i].length == 9
 *
 * - board[i][j] is a digit or '.'.
 *
 * - It is guaranteed that the input board has only one solution.
 */
public class Solution0037_SudokuSolver_Approach2 {

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public boolean solve(char[][] board) {
        //traverse the complete sudoku and look for empty value
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                //look for '.' (empty block)
                if (board[i][j] == '.') {
                    //try filling all values
                    for (char c = '1'; c <= '9'; c++) {
                        //check if we can put that value at that place
                        //we will have a function for this which will check all the
                        //three conditions for a valid sudoku
                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;
                            //check whether the new board is solvable and just return true if it is
                            //so, we can just have only one sudoku combination.
                            //else backtrack, i.e., make it '.' again.
                            if (solve(board)) return true; else board[i][j] =
                                '.';
                        }
                    }
                    //if the board[i][j] is empty and we checked all values and
                    //nothing from '0' to '9' can be added then return false
                    //as this is unsolvable
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {
            //row check
            if (board[row][i] == c) return false;
            //col check
            if (board[i][col] == c) return false;
            //boxes check
            //for this draw a sudoku and see by marking boxes and choosing a random postion
            //this is hard to explain but try this one
            //you'll get to the formula by yourself
            if (
                board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c
            ) return false;
        }
        return true;
    }
}
