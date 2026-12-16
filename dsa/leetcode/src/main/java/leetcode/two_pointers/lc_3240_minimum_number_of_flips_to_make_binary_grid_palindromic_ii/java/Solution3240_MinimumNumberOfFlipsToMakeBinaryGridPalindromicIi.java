package leetcode.two_pointers.lc_3240_minimum_number_of_flips_to_make_binary_grid_palindromic_ii.java;

// Problem: Minimum Number of Flips to Make Binary Grid Palindromic II
// Approach 1/1: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊
// Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3240 - Minimum Number of Flips to Make Binary Grid Palindromic II (Medium)
 *
 * You are given an m x n binary matrix grid.
 *
 * A row or column is considered palindromic if its values read the same forward and backward.
 *
 * You can flip any number of cells in grid from 0 to 1, or from 1 to 0.
 *
 * Return the minimum number of cells that need to be flipped to make all rows and columns palindromic, and
 * the total number of 1's in grid divisible by 4.
 *
 * Example 1:
 *
 * Input: grid = [[1,0,0],[0,1,0],[0,0,1]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: grid = [[0,1],[0,1],[0,0]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * Example 3:
 *
 * Input: grid = [[1],[1]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m * n <= 2 * 10^5
 *
 * - 0 <= grid[i][j] <= 1
 */
public class Solution3240_MinimumNumberOfFlipsToMakeBinaryGridPalindromicIi {
    public int minFlips(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        int req = 0;
        int colI = 0;
        int colJ = col-1;
        while(colI < colJ){

            int rowI = 0;
            int rowJ = row-1;
            while(rowI < rowJ){
                
                int zero = 0;
                if(grid[rowI][colI] == 0) zero++;
                if(grid[rowJ][colI] == 0) zero++;
                if(grid[rowI][colJ] == 0) zero++;
                if(grid[rowJ][colJ] == 0) zero++;

                req += Math.min(Math.abs(zero-4), zero);

                rowI++;
                rowJ--;
            }

            colI++;
            colJ--;
        }

        int chgOne = 0;
        int extraOne = 0;
        int midOne = 0;
        if(col%2 != 0){
            int mid = col/2;
            int i = 0;
            int j = row-1;

            while(i <= j){
                if(grid[i][mid] != grid[j][mid]) chgOne += 2;
                else if(i != j && grid[i][mid] == 1) extraOne += 2;

                if(i == j && grid[i][mid] == 1) midOne = 1;
                i++;
                j--;
            }
        }

        if(row%2 != 0){
            int mid = row/2;
            int i = 0;
            int j = col-1;

            while(i <= j){
                if(grid[mid][i] != grid[mid][j]) chgOne += 2;
                else if(i != j && grid[mid][i] == 1) extraOne += 2;

                if(i == j && col%2 == 0 && grid[mid][i] == 1) midOne = 1;
                i++;
                j--;
            }
        }
        if(midOne == 1) req++;

        if((extraOne+chgOne)%4 == 0 || chgOne > 0) return req+(chgOne/2);
        else return req+2;
    }
}
