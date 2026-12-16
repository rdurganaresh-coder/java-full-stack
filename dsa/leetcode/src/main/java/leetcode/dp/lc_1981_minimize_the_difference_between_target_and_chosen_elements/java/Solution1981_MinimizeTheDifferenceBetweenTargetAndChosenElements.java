package leetcode.dp.lc_1981_minimize_the_difference_between_target_and_chosen_elements.java;

// Problem: Minimize the Difference Between Target and Chosen Elements
// Approach 1/1: 🚀 Backtracking + Memoization (DP) | Optimized Row-wise Selection
// Source: https://leetcode.com/problems/minimize-the-difference-between-target-and-chosen-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1981 - Minimize the Difference Between Target and Chosen Elements (Medium)
 *
 * You are given an m x n integer matrix mat and an integer target.
 *
 * Choose one integer from each row in the matrix such that the absolute difference between target and the
 * sum of the chosen elements is minimized.
 *
 * Return the minimum absolute difference.
 *
 * The absolute difference between two numbers a and b is the absolute value of a - b.
 *
 * Example 1:
 *
 * Input: mat = [[1,2,3],[4,5,6],[7,8,9]], target = 13
 * Output: 0
 * Explanation: One possible choice is to:
 * - Choose 1 from the first row.
 * - Choose 5 from the second row.
 * - Choose 7 from the third row.
 * The sum of the chosen elements is 13, which equals the target, so the absolute difference is 0.
 *
 * Example 2:
 *
 * Input: mat = [[1],[2],[3]], target = 100
 * Output: 94
 * Explanation: The best possible choice is to:
 * - Choose 1 from the first row.
 * - Choose 2 from the second row.
 * - Choose 3 from the third row.
 * The sum of the chosen elements is 6, and the absolute difference is 94.
 *
 * Example 3:
 *
 * Input: mat = [[1,2,9,8,7]], target = 6
 * Output: 1
 * Explanation: The best choice is to choose 7 from the first row.
 * The absolute difference is 1.
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n <= 70
 *
 * - 1 <= mat[i][j] <= 70
 *
 * - 1 <= target <= 800
 */
public class Solution1981_MinimizeTheDifferenceBetweenTargetAndChosenElements {
    int min=Integer.MAX_VALUE;
    boolean[][] dp;
    public int minimizeTheDifference(int[][] mat, int target) {
        int maxSum = 0;
        for (int i = 0; i < mat.length; i++) {
            int max = 0;
            for (int j = 0; j < mat[0].length; j++) {
                max = Math.max(max, mat[i][j]);
            }
            maxSum += max;
        }
        dp = new boolean[mat.length][maxSum];
        backtrack(mat,0,0,target);
        return min;
    }
    public void backtrack(int[][] mat,int r,int sum,int t)
    {
        if(r==mat.length)
        {
            int res = Math.abs(sum-t);
            min = Math.min(min,res);
            return;
        }
        if(dp[r][sum])
            return;
        dp[r][sum] = true;
        for(int c=0;c<mat[0].length;c++)
        {
            backtrack(mat,r+1,sum+mat[r][c],t);
        }
    }
}
