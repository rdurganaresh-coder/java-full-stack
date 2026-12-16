package leetcode.dp.lc_0931_minimum_falling_path_sum.java;

// Problem: Minimum Falling Path Sum
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-falling-path-sum/

import java.util.*;

/*----------------------------------
  Time Complexity: O(n^2)
  Space Complexity: (1)
----------------------------------*/ 

/**
 * [PROBLEM STATEMENT]
 * #931 - Minimum Falling Path Sum (Medium)
 *
 * Given an n x n array of integers matrix, return the minimum sum of any falling path through matrix.
 *
 * A falling path starts at any element in the first row and chooses the element in the next row that is
 * either directly below or diagonally left/right. Specifically, the next element from position (row, col)
 * will be (row + 1, col - 1), (row + 1, col), or (row + 1, col + 1).
 *
 * Example 1:
 *
 * Input: matrix = [[2,1,3],[6,5,4],[7,8,9]]
 * Output: 13
 * Explanation: There are two falling paths with a minimum sum as shown.
 *
 * Example 2:
 *
 * Input: matrix = [[-19,57],[-40,-5]]
 * Output: -59
 * Explanation: The falling path with a minimum sum is shown.
 *
 * Constraints:
 *
 * - n == matrix.length == matrix[i].length
 *
 * - 1 <= n <= 100
 *
 * - -100 <= matrix[i][j] <= 100
 */
public class Solution0931_MinimumFallingPathSum_Approach2 {
    public int minFallingPathSum(int[][] matrix) {
        int N = matrix.length;

        for(int r = 1; r < N; r++){
            for(int c = 0; c < N; c++){
                int mid = matrix[r-1][c];
                int left = (c > 0)? matrix[r-1][c-1]: Integer.MAX_VALUE;
                int right = (c < N-1)? matrix[r-1][c+1]: Integer.MAX_VALUE;
                matrix[r][c] = matrix[r][c] + Math.min(left, Math.min(mid, right));
            }
        }
        int res = Integer.MAX_VALUE;
        for(int i = 0; i < N; i++){
            res = Math.min(res, matrix[N-1][i]);
        }
        return res;
    }
}

/*----------------------------------
  Time Complexity: O(n^2)
  Space Complexity: (n^2)
----------------------------------*/  

class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n+1][n+1];

        for(int i = n-1; i >= 0; i--){
            for(int j = 0; j < n; j++){
                if(j == 0)
                    dp[i][j] = matrix[i][j] + Math.min(dp[i+1][j], dp[i+1][j+1]);
                else if (j == n-1) {
                    dp[i][j] = matrix[i][j] + Math.min(dp[i+1][j-1], dp[i+1][j]);
                } else{
                    int min = dp[i+1][j-1];
                    if(dp[i+1][j] < min)
                        min = dp[i+1][j];
                    if(dp[i+1][j+1] < min)
                        min = dp[i+1][j+1];

                    dp[i][j] = matrix[i][j] + min;
                }
            }
        }
        int res = Integer.MAX_VALUE;
        for(int i=0; i<n; i++)
            res = Math.min(res, dp[0][i]);

        return res;    
    }
}
