package leetcode.matrix.lc_2596_check_knight_tour_configuration.java;

// Problem: Check Knight Tour Configuration
// Approach 1/1: Easy || clean || Explanation || Kinght -tour
// Source: https://leetcode.com/problems/check-knight-tour-configuration/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2596 - Check Knight Tour Configuration (Medium)
 *
 * There is a knight on an n x n chessboard. In a valid configuration, the knight starts at the top-left
 * cell of the board and visits every cell on the board exactly once.
 *
 * You are given an n x n integer matrix grid consisting of distinct integers from the range [0, n * n - 1]
 * where grid[row][col] indicates that the cell (row, col) is the grid[row][col]^th cell that the knight
 * visited. The moves are 0-indexed.
 *
 * Return true if grid represents a valid configuration of the knight's movements or false otherwise.
 *
 * Note that a valid knight move consists of moving two squares vertically and one square horizontally, or
 * two squares horizontally and one square vertically. The figure below illustrates all the possible eight
 * moves of a knight from some cell.
 *
 * Example 1:
 *
 * Input: grid = [[0,11,16,5,20],[17,4,19,10,15],[12,1,8,21,6],[3,18,23,14,9],[24,13,2,7,22]]
 * Output: true
 * Explanation: The above diagram represents the grid. It can be shown that it is a valid configuration.
 *
 * Example 2:
 *
 * Input: grid = [[0,3,6],[5,8,1],[2,7,4]]
 * Output: false
 * Explanation: The above diagram represents the grid. The 8^th move of the knight is not valid considering
 * its position after the 7^th move.
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 3 <= n <= 7
 *
 * - 0 <= grid[row][col] < n * n
 *
 * - All integers in grid are unique.
 */
public class Solution2596_CheckKnightTourConfiguration {
    public boolean checkValidGrid(int[][] grid) {

        if(grid[0][0] != 0) return false;
        return checkValid(grid, 0,0,grid.length, 0);
    }
    private boolean checkValid(int[][] grid, int r, int c, int n, int expectedVal){
        // base case for false value
        if(r < 0 || c < 0 || r >= n || c >= n || grid[r][c] != expectedVal){ 
            return false;
        }
        // base case for true value
        if(expectedVal == n*n -1) return true;

        // Total knight moves are 8
        boolean ans1 = checkValid(grid, r - 2, c + 1, n, expectedVal + 1);
        boolean ans2 = checkValid(grid, r - 1, c + 2, n, expectedVal + 1);
        boolean ans3 = checkValid(grid, r + 1, c + 2, n, expectedVal + 1);
        boolean ans4 = checkValid(grid, r + 2, c + 1, n, expectedVal + 1);
        boolean ans5 = checkValid(grid, r + 2, c - 1, n, expectedVal + 1);
        boolean ans6 = checkValid(grid, r + 1, c - 2, n, expectedVal + 1);
        boolean ans7 = checkValid(grid, r - 1, c - 2, n, expectedVal + 1);
        boolean ans8 = checkValid(grid, r - 2, c - 1, n, expectedVal + 1);

        return ans1 || ans2 || ans3 || ans4 || ans5 || ans6 || ans7 || ans8;
    }
    
}
