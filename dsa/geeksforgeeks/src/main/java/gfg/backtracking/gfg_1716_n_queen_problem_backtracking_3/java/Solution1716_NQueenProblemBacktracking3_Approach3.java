package gfg.backtracking.gfg_1716_n_queen_problem_backtracking_3.java;

// Problem: N Queen Problem Backtracking 3
// Source: https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/

import java.util.*;

/**
 * Given a number n, place n queens on an nxn chessboard so that no two attack each other (same row,
 * column, or diagonal). Return all valid arrangements, where each solution shows the column position
 * of the queen in each row.
 * Examples:
 * Input:  n = 4Output: [[2, 4, 1, 3], [3, 1, 4, 2]]Explanation:  We mainly print column numbers (from
 * first to last row) of every possible configuration.
 * Input: n = 3Output: Explanation: There are no possible solutions for n = 3
 * Table of Content
 * [Naive Approach] - Using Backtracking
 * [Expected Approach 1] Backtracking with Hashing
 * [Expected Approach 2] Backtracking with Bit-masking - O(n!) Time and O(n) Space
 */
public class Solution1716_NQueenProblemBacktracking3_Approach3 {

    // Function to check if the current placement is safe
    static boolean isSafe(int row, int col, int rows, int ld, int rd, int n) {
        return !(((rows >> row) & 1) == 1) && !(((ld >> (row + col)) & 1) == 1) 
                && !(((rd >> (row - col + n)) & 1) == 1);
    }

    // Recursive function to generate all possible permutations
    static void nQueenUtil(int col, int n, ArrayList<Integer> board, 
        ArrayList<ArrayList<Integer>> res, int rows, int ld, int rd) {

        // If all queens are placed, add into res
        if (col > n) {
            res.add(new ArrayList<>(board));
            return;
        }

        // Try placing a queen in each row
        // of the current column
        for (int row = 1; row <= n; ++row) {

            // Check if it's safe to place the queen
            if (isSafe(row, col, rows, ld, rd, n)) {

                // Place the queen
                board.add(row);

                // Recur to place the next queen
                nQueenUtil(col + 1, n, board, res, 
                    rows | (1 << row), (ld | (1 << (row + col))), 
                    (rd | (1 << (row - col + n))));

                // Backtrack: remove the queen
                board.remove(board.size() - 1);
            }
        }
    }

    // Main function to find all distinct 
    // res to the n-queens puzzle
    static ArrayList<ArrayList<Integer>> nQueen(int n) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();

        // Current board configuration
        ArrayList<Integer> board = new ArrayList<>();

        // Start solving from the first column
        nQueenUtil(1, n, board, res, 0, 0, 0);
        return res;
    }

    public static void main(String[] args) {
        int n = 4;
        ArrayList<ArrayList<Integer>> res = nQueen(n);

        for (ArrayList<Integer> solution : res) {
            System.out.print("[");
            for (int j = 0; j < n; ++j) {
                System.out.print(solution.get(j));
                if (j != n - 1) System.out.print(" ");
            }
            System.out.println("]");
        }
    }
}
