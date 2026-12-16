package gfg.arrays.gfg_0002_a_boolean_matrix_question.java;

// Problem: A Boolean Matrix Question
// Source: https://www.geeksforgeeks.org/a-boolean-matrix-question/

import java.util.*;
/**
 * Given a boolean matrix mat[][] where each cell contains either 0 or 1, modify the matrix such that
 * if a matrix cell mat[i][j] is 1 then all the cells in its ith row and jth column will become 1.
 * Examples:
 * Input: mat= [[1, 0],                            [0, 0]]Output: [[1, 1],              [1, 0]]
 * Input: mat= [[1, 0, 0, 1],                            [0, 0, 1, 0],                           [0, 0,
 * 0, 0]]Output: [[1, 1, 1, 1],               [1, 1, 1, 1],              [1, 0, 1, 1]]
 * Table of Content
 * [Naive Approach] - Marking the Matrix - O((n x m) x (n+m)) Time and O(1) Space
 * [Better Approach] - Extra Space - O(n x m) Time and O(n + m) Space
 * [Expected Approach] - Without  Extra Space - O(n x m) Time and O(1) Space
 */
public class Solution0002_ABooleanMatrixQuestion_Approach1 {
    static void booleanMatrix(int[][] mat) {
        int rows = mat.length, cols = mat[0].length;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 1) {
                  
                    // Replace all the zeros in jth column by -1
                    for (int idx = 0; idx < rows; idx++) {
                        if (mat[idx][j] == 0) {
                            mat[idx][j] = -1;
                        }
                    }

                    // Replace all the zeros in ith row by -1
                    for (int idx = 0; idx < cols; idx++) {
                        if (mat[i][idx] == 0) {
                            mat[i][idx] = -1;
                        }
                    }
                }
            }
        }

        // Replace all the -1 by 1
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == -1) {
                    mat[i][j] = 1;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] mat = {{1, 0, 0, 1}, {0, 0, 1, 0}, {0, 0, 0, 0}};
        booleanMatrix(mat);
        for (int[] row : mat) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
