package leetcode.matrix.lc_2428_maximum_sum_of_an_hourglass.java;

// Problem: Maximum Sum of an Hourglass
// Approach 1/2: Maximum sum of an hourglass 
// Source: https://leetcode.com/problems/maximum-sum-of-an-hourglass/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2428 - Maximum Sum of an Hourglass (Medium)
 *
 * You are given an m x n integer matrix grid.
 *
 * We define an hourglass as a part of the matrix with the following form:
 *
 * Return the maximum sum of the elements of an hourglass.
 *
 * Note that an hourglass cannot be rotated and must be entirely contained within the matrix.
 *
 * Example 1:
 *
 * Input: grid = [[6,2,1,3],[4,2,1,5],[9,2,8,7],[4,1,2,9]]
 * Output: 30
 * Explanation: The cells shown above represent the hourglass with the maximum sum: 6 + 2 + 1 + 2 + 9 + 2 +
 * 8 = 30.
 *
 * Example 2:
 *
 * Input: grid = [[1,2,3],[4,5,6],[7,8,9]]
 * Output: 35
 * Explanation: There is only one hourglass in the matrix, with the sum: 1 + 2 + 3 + 5 + 7 + 8 + 9 = 35.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 3 <= m, n <= 150
 *
 * - 0 <= grid[i][j] <= 10^6
 */
public class Solution2428_MaximumSumOfAnHourglass_Approach1 {
    public int maxSum(int[][] grid) {
        int m  = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for(int i=0;i<=(m-3);i++){
            for(int j = 0;j<=(n-3);j++){
                int sum = solve(i,j,grid);
                ans  = Math.max(ans,sum);
            }
        }
        return ans;
    }
    public int solve(int r,int c,int grid[][]){
        int sum = 0;
        for (int i = r;i<(r+3);i++){
            for(int j = c;j<(c+3);j++){
                if((i==r+1&&j==c)||(i==r+1&&j==c+2)){
                    continue;
                }
                sum+=grid[i][j];
            }
        }
        return sum;
    }
}
