package leetcode.two_pointers.lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i.java;

// Problem: Minimum Number of Flips to Make Binary Grid Palindromic I
// Approach 1/1: Simple || Almost 96% Beats || Easy to Understand
// Source: https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3239 - Minimum Number of Flips to Make Binary Grid Palindromic I (Medium)
 *
 * You are given an m x n binary matrix grid.
 *
 * A row or column is considered palindromic if its values read the same forward and backward.
 *
 * You can flip any number of cells in grid from 0 to 1, or from 1 to 0.
 *
 * Return the minimum number of cells that need to be flipped to make either all rows palindromic or all
 * columns palindromic.
 *
 * Example 1:
 *
 * Input: grid = [[1,0,0],[0,0,0],[0,0,1]]
 *
 * Output: 2
 *
 * Explanation:
 *
 * Flipping the highlighted cells makes all the rows palindromic.
 *
 * Example 2:
 *
 * Input: grid = [[0,1],[0,1],[0,0]]
 *
 * Output: 1
 *
 * Explanation:
 *
 * Flipping the highlighted cell makes all the columns palindromic.
 *
 * Example 3:
 *
 * Input: grid = [[1],[0]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * All rows are already palindromic.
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
public class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI {
    public int minFlips(int[][] grid) {
        int rowcount = 0;
        for(int i = 0; i < grid.length; i++) {
            int start = 0, end = grid[i].length - 1;

            while(start < end) {
                if(grid[i][start] != grid[i][end]) rowcount++;
                start++; end--;
            }
        }

        int columncount = 0;
        for(int i = 0; i < grid[0].length; i++) {
            int start = 0, end = grid.length - 1;

            while(start < end) {
                if(grid[start][i] != grid[end][i]) columncount++;
                start++; end--;
            }
        }

        if(rowcount > columncount) return columncount;
        else return rowcount;
    }
}
