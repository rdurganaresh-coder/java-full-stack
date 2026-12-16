package leetcode.matrix.lc_3212_count_submatrices_with_equal_frequency_of_x_and_y.java;

// Problem: Count Submatrices With Equal Frequency of X and Y
// Approach 3/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/count-submatrices-with-equal-frequency-of-x-and-y/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3212 - Count Submatrices With Equal Frequency of X and Y (Medium)
 *
 * Given a 2D character matrix grid, where grid[i][j] is either 'X', 'Y', or '.', return the number of
 * submatrices that contain:
 *
 * - grid[0][0]
 *
 * - an equal frequency of 'X' and 'Y'.
 *
 * - at least one 'X'.
 *
 * Example 1:
 *
 * Input: grid = [["X","Y","."],["Y",".","."]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Example 2:
 *
 * Input: grid = [["X","X"],["X","Y"]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No submatrix has an equal frequency of 'X' and 'Y'.
 *
 * Example 3:
 *
 * Input: grid = [[".","."],[".","."]]
 *
 * Output: 0
 *
 * Explanation:
 *
 * No submatrix has at least one 'X'.
 *
 * Constraints:
 *
 * - 1 <= grid.length, grid[i].length <= 1000
 *
 * - grid[i][j] is either 'X', 'Y', or '.'.
 */
public class Solution3212_CountSubmatricesWithEqualFrequencyOfXAndY_Approach3 {
    public int numberOfSubmatrices(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        
        int[][] diff = new int[m+1][n+1];          // → diff[i][j] = (#X - #Y) in submatrix (0,0) to (i-1,j-1)
        boolean[][] has_x = new boolean[m+1][n+1]; // → does that submatrix contain at least one X?
        
        int count = 0;
}
