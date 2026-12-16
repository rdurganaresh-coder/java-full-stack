package gfg.backtracking.gfg_1716_n_queen_problem_backtracking_3.java;

// Problem: N Queen Problem Backtracking 3
// Source: https://www.geeksforgeeks.org/n-queen-problem-backtracking-3/

import java.util.*;
import java.util.ArrayList;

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
public class Solution1716_NQueenProblemBacktracking3_Approach2 {

    // Recursive function to place queens
    static void placeQueens(int i, int[] cols, int[] leftDiagonal,
                                   int[] rightDiagonal, ArrayList<Integer> cur,
                                   ArrayList<ArrayList<Integer>> result) {
        int n = cols.length;

        // base case: If all queens are placed
        if (i == n) {
            result.add(new ArrayList<>(cur));
            return;
        }

        // Consider the row and try placing
        // queen in all columns one by one
        for (int j = 0; j < n; j++) {

            // Check if the queen can be placed
            if (cols[j] == 1 || rightDiagonal[i + j] == 1 ||
                leftDiagonal[i - j + n - 1] == 1)
                continue;

            // mark the cell occupied
            cols[j] = 1;
            rightDiagonal[i + j] = 1;
            leftDiagonal[i - j + n - 1] = 1;
            cur.add(j + 1);

            placeQueens(i + 1, cols, leftDiagonal, rightDiagonal, cur, result);

            // remove the queen from current cell
            cur.remove(cur.size() - 1);
            cols[j] = 0;
            rightDiagonal[i + j] = 0;
            leftDiagonal[i - j + n - 1] = 0;
        }
    }

    // Function to find the solution
    // to the N-Queens problem
    static ArrayList<ArrayList<Integer>> nQueen(int n) {

        // array to mark the occupied cells
        int[] cols = new int[n];
        int[] leftDiagonal = new int[n * 2];
        int[] rightDiagonal = new int[n * 2];
        ArrayList<Integer> cur = new ArrayList<>();
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Place queens
        placeQueens(0, cols, leftDiagonal, rightDiagonal, cur, result);

        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        ArrayList<ArrayList<Integer>> ans = nQueen(n);
        for (ArrayList<Integer> a : ans) {
            for (int i : a) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}
