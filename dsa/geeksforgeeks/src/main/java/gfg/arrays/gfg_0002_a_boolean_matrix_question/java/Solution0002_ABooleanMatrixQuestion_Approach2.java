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
public class Solution0002_ABooleanMatrixQuestion_Approach2 {
    static void booleanMatrix(int mat[][]) {
        int rows = mat.length;
        int cols = mat[0].length;

        // Arrays to keep track of rows and columns to be marked
        boolean[] rowMarker = new boolean[rows];
        boolean[] colMarker = new boolean[cols];

        // First pass: Mark the rows and columns to be updated
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] == 1) {
                    rowMarker[i] = true;
                    colMarker[j] = true;
                }
            }
        }

        // Second pass: Update the matrix
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (rowMarker[i] || colMarker[j]) {
                    mat[i][j] = 1;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] arr = { 
            { 1, 0, 0, 1 },
            { 0, 0, 1, 0 },
            { 0, 0, 0, 0 } 
        };
        booleanMatrix(arr);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
