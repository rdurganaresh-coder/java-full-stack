package leetcode.dp.lc_2209_minimum_white_tiles_after_covering_with_carpets.java;

// Problem: Minimum White Tiles After Covering With Carpets
// Approach 1/1: Easy to Undertand(psum+DP)
// Source: https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2209 - Minimum White Tiles After Covering With Carpets (Hard)
 *
 * You are given a 0-indexed binary string floor, which represents the colors of tiles on a floor:
 *
 * - floor[i] = '0' denotes that the i^th tile of the floor is colored black.
 *
 * - On the other hand, floor[i] = '1' denotes that the i^th tile of the floor is colored white.
 *
 * You are also given numCarpets and carpetLen. You have numCarpets black carpets, each of length carpetLen
 * tiles. Cover the tiles with the given carpets such that the number of white tiles still visible is
 * minimum. Carpets may overlap one another.
 *
 * Return the minimum number of white tiles still visible.
 *
 * Example 1:
 *
 * Input: floor = "10110101", numCarpets = 2, carpetLen = 2
 * Output: 2
 * Explanation:
 * The figure above shows one way of covering the tiles with the carpets such that only 2 white tiles are
 * visible.
 * No other way of covering the tiles with the carpets can leave less than 2 white tiles visible.
 *
 * Example 2:
 *
 * Input: floor = "11111", numCarpets = 2, carpetLen = 3
 * Output: 0
 * Explanation:
 * The figure above shows one way of covering the tiles with the carpets such that no white tiles are visible.
 * Note that the carpets are able to overlap one another.
 *
 * Constraints:
 *
 * - 1 <= carpetLen <= floor.length <= 1000
 *
 * - floor[i] is either '0' or '1'.
 *
 * - 1 <= numCarpets <= 1000
 */
public class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets {
    public int minimumWhiteTiles(String floor, int numCarpets, int carpetLen) {
        int n=floor.length();
        int []psum=new int[n];
        psum[0]=floor.charAt(0)-'0';
        for(int i=1;i<floor.length();i++){
            psum[i]=psum[i-1]+floor.charAt(i)-'0';
        }
        int dp[][]=new int[n+1][numCarpets+1];
        for(int i=n-1;i>=0;i--){
            dp[i][0]=dp[i+1][0]+floor.charAt(i)-'0';
        }
        for(int i=n-1;i>=0;i--){
            for(int j=1;j<=numCarpets;j++){
                int x=dp[i+1][j]+floor.charAt(i)-'0';
                int l=i+carpetLen;
                int y=dp[Math.min(n,l)][j-1];
                dp[i][j]=Math.min(x,y);

            }
            
        }
        return dp[0][numCarpets];
        
    }
}
