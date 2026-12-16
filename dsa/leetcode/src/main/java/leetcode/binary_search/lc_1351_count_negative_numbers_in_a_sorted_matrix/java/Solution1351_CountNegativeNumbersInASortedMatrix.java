package leetcode.binary_search.lc_1351_count_negative_numbers_in_a_sorted_matrix.java;

// Problem: Count Negative Numbers in a Sorted Matrix
// Approach 1/1: B K's Solution (100% Beats🚀|| 0ms Code💢|| Handwritten Explanations🎯)
// Source: https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1351 - Count Negative Numbers in a Sorted Matrix (Easy)
 *
 * Given a m x n matrix grid which is sorted in non-increasing order both row-wise and column-wise, return
 * the number of negative numbers in grid.
 *
 * Example 1:
 *
 * Input: grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
 * Output: 8
 * Explanation: There are 8 negatives number in the matrix.
 *
 * Example 2:
 *
 * Input: grid = [[3,2],[1,0]]
 * Output: 0
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 100
 *
 * - -100 <= grid[i][j] <= 100
 *
 * Follow up: Could you find an O(n + m) solution?
 */
public class Solution1351_CountNegativeNumbersInASortedMatrix {
    public int countNegatives(int[][] grid) {
        int count = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] < 0) {
                    count += grid[i].length - j;
                    break;
                }
            }
        }       
        return count;
    }
}
