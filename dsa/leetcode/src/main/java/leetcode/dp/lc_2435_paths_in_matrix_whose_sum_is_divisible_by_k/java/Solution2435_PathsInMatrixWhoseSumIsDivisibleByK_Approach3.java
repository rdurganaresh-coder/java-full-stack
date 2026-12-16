package leetcode.dp.lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k.java;

// Problem: Paths in Matrix Whose Sum Is Divisible by K
// Approach 3/3: From Recursion to 3D DP: A Beginner’s Visual Guide (with Images)
// Source: https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2435 - Paths in Matrix Whose Sum Is Divisible by K (Hard)
 *
 * You are given a 0-indexed m x n integer matrix grid and an integer k. You are currently at position (0,
 * 0) and you want to reach position (m - 1, n - 1) moving only down or right.
 *
 * Return the number of paths where the sum of the elements on the path is divisible by k. Since the answer
 * may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: grid = [[5,2,4],[3,0,5],[0,7,2]], k = 3
 * Output: 2
 * Explanation: There are two paths where the sum of the elements on the path is divisible by k.
 * The first path highlighted in red has a sum of 5 + 2 + 4 + 5 + 2 = 18 which is divisible by 3.
 * The second path highlighted in blue has a sum of 5 + 3 + 0 + 5 + 2 = 15 which is divisible by 3.
 *
 * Example 2:
 *
 * Input: grid = [[0,0]], k = 5
 * Output: 1
 * Explanation: The path highlighted in red has a sum of 0 + 0 = 0 which is divisible by 5.
 *
 * Example 3:
 *
 * Input: grid = [[7,3,4,9],[2,3,6,2],[2,3,7,0]], k = 1
 * Output: 10
 * Explanation: Every integer is divisible by 1 so the sum of the elements on every possible path is
 * divisible by k.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 5 * 10^4
 *
 * - 1 <= m * n <= 5 * 10^4
 *
 * - 0 <= grid[i][j] <= 100
 *
 * - 1 <= k <= 50
 */
public class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3 {
    int m,n,k;
    final int mod= 1_000_000_007;
    /*NOTE: (a+b)%k == ((a%k)+(b%k))%k; */
    Integer dp[][][];

    public boolean isValid(int i, int j){
        return i>=0 && i<m && j>=0 && j<n;
    }

    public int numberOfPaths(int[][] grid, int k) {
        m=grid.length;
        n=grid[0].length;
        this.k=k;
        dp= new Integer[m][n][k];
        return solve(0,0,0,grid);   
    }

    public int solve(int i, int j, int sum, int grid[][]){
        if(!isValid(i,j)) return 0;
        
        sum=(sum+grid[i][j])%k;

        if(i==m-1 && j==n-1) {
            return sum%k==0?1:0;
        }
        if(dp[i][j][sum]!=null) return dp[i][j][sum]%mod;
       
        int down=solve(i+1,j,sum,grid);
        int right=solve(i,j+1,sum,grid);

        return dp[i][j][sum]=(down+right)%mod;
    }

}
