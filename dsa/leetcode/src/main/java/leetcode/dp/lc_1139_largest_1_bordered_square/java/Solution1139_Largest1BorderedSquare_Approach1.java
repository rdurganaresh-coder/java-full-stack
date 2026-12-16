package leetcode.dp.lc_1139_largest_1_bordered_square.java;

// Problem: Largest 1-Bordered Square
// Approach 1/3: O(n * m * min(n,m)) Time || Prefix DP || Simple & Intuitive Explanation || Clean Code
// Source: https://leetcode.com/problems/largest-1-bordered-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1139 - Largest 1-Bordered Square (Medium)
 *
 * Given a 2D grid of 0s and 1s, return the number of elements in the largest square subgrid that has all 1s
 * on its border, or 0 if such a subgrid doesn't exist in the grid.
 *
 * Example 1:
 *
 * Input: grid = [[1,1,1],[1,0,1],[1,1,1]]
 * Output: 9
 *
 * Example 2:
 *
 * Input: grid = [[1,1,0,0]]
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= grid.length <= 100
 *
 * - 1 <= grid[0].length <= 100
 *
 * - grid[i][j] is 0 or 1
 */
public class Solution1139_Largest1BorderedSquare_Approach1 {
    public int largest1BorderedSquare(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int rowPrefix[][] = new int[n][m];
        int colPrefix[][] = new int[n][m];
        for(int i=0; i<n; ++i) {
            for(int j=0; j<m; ++j) {
                if(grid[i][j] == 1) {
                    rowPrefix[i][j] = 1 + (j>0 ? rowPrefix[i][j-1] : 0);
                    colPrefix[i][j] = 1 + (i>0 ? colPrefix[i-1][j] : 0);
                }
            }
        }

        int maxSide = 0;
        for(int i=0; i<n; ++i) {
            for(int j=0; j<m; ++j) {
                int bottom = rowPrefix[i][j];
                int right = colPrefix[i][j];
                int k = Math.min(bottom, right);
                while(k > maxSide) {
                    int top = rowPrefix[i-k+1][j];
                    int left = colPrefix[i][j-k+1];
                    if(top >= k && left >= k) {
                        maxSide = k;
                        break;
                    }
                    --k;
                }
            }
        }
        int maxArea = maxSide * maxSide;

        return maxArea;
    }
}
