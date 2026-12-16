package leetcode.matrix.lc_1314_matrix_block_sum.java;

// Problem: Matrix Block Sum
// Approach 1/1: EASY SOLUTION
// Source: https://leetcode.com/problems/matrix-block-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1314 - Matrix Block Sum (Medium)
 *
 * Given a m x n matrix mat and an integer k, return a matrix answer where each answer[i][j] is the sum of
 * all elements mat[r][c] for:
 *
 * - i - k <= r <= i + k,
 *
 * - j - k <= c <= j + k, and
 *
 * - (r, c) is a valid position in the matrix.
 *
 * Example 1:
 *
 * Input: mat = [[1,2,3],[4,5,6],[7,8,9]], k = 1
 * Output: [[12,21,16],[27,45,33],[24,39,28]]
 *
 * Example 2:
 *
 * Input: mat = [[1,2,3],[4,5,6],[7,8,9]], k = 2
 * Output: [[45,45,45],[45,45,45],[45,45,45]]
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n, k <= 100
 *
 * - 1 <= mat[i][j] <= 100
 */
public class Solution1314_MatrixBlockSum {
    public int[][] matrixBlockSum(int[][] mat, int k) {
       int[][] arr= new int[mat.length][mat[0].length];
       for(int i=0;i<mat.length;i++)
       {
        for(int j=0;j<mat[0].length;j++)
        {
            int sum=0;
            for(int r=Math.max(0,i-k);r<=i+k && r<mat.length;r++)
            {
                for(int c=Math.max(j-k,0);c<=j+k && c<mat[0].length;c++)
                {
                    sum= sum + mat[r][c];
                }
            }
            arr[i][j] = sum;
        }
       }
       return arr; 
    }
}
