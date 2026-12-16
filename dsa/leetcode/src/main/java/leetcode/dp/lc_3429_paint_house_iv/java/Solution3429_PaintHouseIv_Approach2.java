package leetcode.dp.lc_3429_paint_house_iv.java;

// Problem: Paint House IV
// Approach 2/3: ✅DP & Tabulation | JAVA & C++| Easy Explanation!
// Source: https://leetcode.com/problems/paint-house-iv/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3429 - Paint House IV (Medium)
 *
 * You are given an even integer n representing the number of houses arranged in a straight line, and a 2D
 * array cost of size n x 3, where cost[i][j] represents the cost of painting house i with color j + 1.
 *
 * The houses will look beautiful if they satisfy the following conditions:
 *
 * - No two adjacent houses are painted the same color.
 *
 * - Houses equidistant from the ends of the row are not painted the same color. For example, if n = 6,
 * houses at positions (0, 5), (1, 4), and (2, 3) are considered equidistant.
 *
 * Return the minimum cost to paint the houses such that they look beautiful.
 *
 * Example 1:
 *
 * Input: n = 4, cost = [[3,5,7],[6,2,9],[4,8,1],[7,3,5]]
 *
 * Output: 9
 *
 * Explanation:
 *
 * The optimal painting sequence is [1, 2, 3, 2] with corresponding costs [3, 2, 1, 3]. This satisfies the
 * following conditions:
 *
 * - No adjacent houses have the same color.
 *
 * - Houses at positions 0 and 3 (equidistant from the ends) are not painted the same color (1 != 2).
 *
 * - Houses at positions 1 and 2 (equidistant from the ends) are not painted the same color (2 != 3).
 *
 * The minimum cost to paint the houses so that they look beautiful is 3 + 2 + 1 + 3 = 9.
 *
 * Example 2:
 *
 * Input: n = 6, cost = [[2,4,6],[5,3,8],[7,1,9],[4,6,2],[3,5,7],[8,2,4]]
 *
 * Output: 18
 *
 * Explanation:
 *
 * The optimal painting sequence is [1, 3, 2, 3, 1, 2] with corresponding costs [2, 8, 1, 2, 3, 2]. This
 * satisfies the following conditions:
 *
 * - No adjacent houses have the same color.
 *
 * - Houses at positions 0 and 5 (equidistant from the ends) are not painted the same color (1 != 2).
 *
 * - Houses at positions 1 and 4 (equidistant from the ends) are not painted the same color (3 != 1).
 *
 * - Houses at positions 2 and 3 (equidistant from the ends) are not painted the same color (2 != 3).
 *
 * The minimum cost to paint the houses so that they look beautiful is 2 + 8 + 1 + 2 + 3 + 2 = 18.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - n is even.
 *
 * - cost.length == n
 *
 * - cost[i].length == 3
 *
 * - 0 <= cost[i][j] <= 10^5
 */
public class Solution3429_PaintHouseIv_Approach2 {
    long dp[][][] ;
    public long minCost(int n, int[][] cost) {
        dp = new long[n][4][4];
        for(long[][] mat : dp){
            for(long[] row : mat) Arrays.fill(row , -1);
        }
        return solve(0 , 3 , 3 , n , cost);
    }
    long solve(int i , int prev1 , int prev2 , int n , int[][] cost){
        if( i >= n/2) return 0 ; 
        if(dp[i][prev1][prev2] != -1) return dp[i][prev1][prev2];

        long result = Long.MAX_VALUE ;

        for(int j = 0 ; j < 3 ; j++){
            if(j != prev1) // this line save further computation 
            //Saving TLE
            for(int k = 0 ; k < 3 ; k++){
                if(j != k && j != prev1 && k != prev2){
                    result = Math.min(result , cost[i][j] + cost[n-1-i][k] 
                    + solve(i+1 , j , k , n , cost));
                }
            }
        }

        return dp[i][prev1][prev2] = result ;
    }



    public long minCostII(int n, int[][] cost) {
        int numPairs = n / 2;
        List<int[]> pairs = new ArrayList<>(numPairs);
        
        for (int p = 0; p < numPairs; p++) {
            pairs.add(cost[p]);
        }

        long INF = (long)1e18;
        long[][] dpPrev = new long[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // System.out.println("OK");
                dpPrev[i][j] = INF;
            }
        }

        int i = 0 ;
        int j = n - 1;
        for (int c1 = 0; c1 < 3; c1++) {
            for (int c2 = 0; c2 < 3; c2++) {
                if (c1 != c2) {
                    long value = (long) cost[i][c1] + (long) cost[j][c2];
                    dpPrev[c1][c2] = value;
                }
            }
        }

        for (int p = 1; p < numPairs; p++) {
            i = p;
            j = n - 1 - p;
            long[][] dpCurr = new long[3][3];

            for (int c1 = 0; c1 < 3; c1++) {
                for (int c2 = 0; c2 < 3; c2++) {
                    dpCurr[c1][c2] = INF;
                }
            }

            for (int prevC1 = 0; prevC1 < 3; prevC1++) {
                for (int prevC2 = 0; prevC2 < 3; prevC2++) {
                    if (dpPrev[prevC1][prevC2] == INF) continue;

                    for (int c1 = 0; c1 < 3; c1++) {
                        for (int c2 = 0; c2 < 3; c2++) {
                            if (c1 != c2 && c1 != prevC1 && c2 != prevC2) {
                                long val = dpPrev[prevC1][prevC2] + (long) cost[i][c1] + (long) cost[j][c2] ;
                                dpCurr[c1][c2] = Math.min(dpCurr[c1][c2], val);
                            }
                        }
                    }
                }
            }

            for (int c1 = 0; c1 < 3; c1++) {
                for (int c2 = 0; c2 < 3; ++c2) {
                    dpPrev[c1][c2] = dpCurr[c1][c2];
                }
            }
        }

        long result = INF;
        for (int c1 = 0; c1 < 3; c1++) {
            for (int c2 = 0; c2 < 3; ++c2) {
                result = Math.min(result, dpPrev[c1][c2]);
            }
        }
        
        return result;
    }
}
