package leetcode.dp.lc_1139_largest_1_bordered_square.java;

// Problem: Largest 1-Bordered Square
// Approach 2/3: Easiest Java Solution!!!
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
public class Solution1139_Largest1BorderedSquare_Approach2 {
    public int largest1BorderedSquare(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans=0;
        for(int i=0;i<m;i++)
            {
                for(int j=0;j<n;j++)
                    {
                        for(int k=1;k<=m;k++)
                            {
                                if(i+k <= m && j+k <= n)
                                {
                                boolean res = solve(grid,m,n,i,j,k);
                                  if(res)
                                     ans=Math.max(ans,k*k);
                                }
                            }
                    }
            }
        return ans;
    }
    public boolean solve(int grid[][],int m,int n,int r,int c,int k)
    {
        for(int i=r;i<r+k;i++)
            {
                for(int j=c;j<c+k;j++)
                    {
                        if(i==r || i==r+k-1 || j==c || j==c+k-1)
                        {
                            if(grid[i][j]==0)return false;
                        }
                    }
            }
        return true;
    }
}
