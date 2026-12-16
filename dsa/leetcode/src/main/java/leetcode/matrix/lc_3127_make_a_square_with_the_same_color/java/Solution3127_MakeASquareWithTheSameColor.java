package leetcode.matrix.lc_3127_make_a_square_with_the_same_color.java;

// Problem: Make a Square with the Same Color
// Approach 1/1: EASY JAVA CODE
// Source: https://leetcode.com/problems/make-a-square-with-the-same-color/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3127 - Make a Square with the Same Color (Easy)
 *
 * You are given a 2D matrix grid of size 3 x 3 consisting only of characters 'B' and 'W'. Character 'W'
 * represents the white color, and character 'B' represents the black color.
 *
 * Your task is to change the color of at most one cell so that the matrix has a 2 x 2 square where all
 * cells are of the same color.
 *
 * Return true if it is possible to create a 2 x 2 square of the same color, otherwise, return false.
 *
 * Example 1:
 *
 * Input: grid = [["B","W","B"],["B","W","W"],["B","W","B"]]
 *
 * Output: true
 *
 * Explanation:
 *
 * It can be done by changing the color of the grid[0][2].
 *
 * Example 2:
 *
 * Input: grid = [["B","W","B"],["W","B","W"],["B","W","B"]]
 *
 * Output: false
 *
 * Explanation:
 *
 * It cannot be done by changing at most one cell.
 *
 * Example 3:
 *
 * Input: grid = [["B","W","B"],["B","W","W"],["B","W","W"]]
 *
 * Output: true
 *
 * Explanation:
 *
 * The grid already contains a 2 x 2 square of the same color.
 *
 * Constraints:
 *
 * - grid.length == 3
 *
 * - grid[i].length == 3
 *
 * - grid[i][j] is either 'W' or 'B'.
 */
public class Solution3127_MakeASquareWithTheSameColor {
    public boolean canMakeSquare(char[][] grid) {
        for(int i = 0 ; i < grid.length-1 ; i++){
            for(int j = 0 ; j < grid[0].length-1; j++){
                int black = 0;
                if(grid[i][j]  == 'B'){
                    black++;
                }
                if(grid[i+1][j]  == 'B'){
                    black++;
                }
                if(grid[i][j+1]  == 'B'){
                    black++;
                }
                if(grid[i+1][j+1]  == 'B'){
                    black++;
                }
                if(black >=3 || black<=1){
                    return true;
                }
            }
        }
        return false;
    }
}
