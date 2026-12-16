package leetcode.matrix.lc_3142_check_if_grid_satisfies_conditions.java;

// Problem: Check if Grid Satisfies Conditions
// Approach 1/2: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/check-if-grid-satisfies-conditions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3142 - Check if Grid Satisfies Conditions (Easy)
 *
 * You are given a 2D matrix grid of size m x n. You need to check if each cell grid[i][j] is:
 *
 * - Equal to the cell below it, i.e. grid[i][j] == grid[i + 1][j] (if it exists).
 *
 * - Different from the cell to its right, i.e. grid[i][j] != grid[i][j + 1] (if it exists).
 *
 * Return true if all the cells satisfy these conditions, otherwise, return false.
 *
 * Example 1:
 *
 * Input: grid = [[1,0,2],[1,0,2]]
 *
 * Output: true
 *
 * Explanation:
 *
 * All the cells in the grid satisfy the conditions.
 *
 * Example 2:
 *
 * Input: grid = [[1,1,1],[0,0,0]]
 *
 * Output: false
 *
 * Explanation:
 *
 * All cells in the first row are equal.
 *
 * Example 3:
 *
 * Input: grid = [[1],[2],[3]]
 *
 * Output: false
 *
 * Explanation:
 *
 * Cells in the first column have different values.
 *
 * Constraints:
 *
 * - 1 <= n, m <= 10
 *
 * - 0 <= grid[i][j] <= 9
 */
public class Solution3142_CheckIfGridSatisfiesConditions_Approach1 {
    public boolean satisfiesConditions(int[][] grid) {
        // 1. Get the dimensions of the grid.  We need to know how big it is. 📏
        int rows = grid.length;         // Get the number of rows.
        int cols = grid[0].length;      // Get the number of columns (assuming all rows have the same length).

        // 2. Loop through EVERY cell in the grid. We have to check them all! 🧐
        for (int i = 0; i < rows; i++) {         // Loop through each row (i is the row number).
            for (int j = 0; j < cols; j++) {    // Loop through each column in the current row (j is the column number).

                // 3. Check the Vertical Rule (if there's a cell below). 👇
                if (i + 1 < rows && grid[i][j] != grid[i + 1][j]) {
                    // If there's a cell below (i+1 is a valid row) AND the values are NOT equal...
                    return false;  // ...then the grid breaks the rules!  Return false immediately. 💔
                }

                // 4. Check the Horizontal Rule (if there's a cell to the right). ➡️
                if (j + 1 < cols && grid[i][j] == grid[i][j + 1]) {
                    // If there's a cell to the right (j+1 is a valid column) AND the values ARE equal...
                    return false;  // ...then the grid breaks the rules! Return false immediately. 💔
                }
            }
        }

        // 5. If we made it through all the cells without finding a problem... 🎉
        return true; // ...then the grid follows the rules! Return true. ✅
    }
}
