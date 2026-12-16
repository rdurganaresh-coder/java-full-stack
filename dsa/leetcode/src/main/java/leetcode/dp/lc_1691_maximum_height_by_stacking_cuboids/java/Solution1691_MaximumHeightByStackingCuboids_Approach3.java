package leetcode.dp.lc_1691_maximum_height_by_stacking_cuboids.java;

// Problem: Maximum Height by Stacking Cuboids
// Approach 3/3: 2/10/26 - Sorting + DP
// Source: https://leetcode.com/problems/maximum-height-by-stacking-cuboids/

import java.util.*;

// Why sorting works:
//
// First, we sort the 3 dimensions of every cuboid.
// This gives every cuboid one fixed orientation.
// The dimensions are now ordered from largest to smallest.
//
// This means we don't need to try all 6 rotations of every cuboid.
// If one cuboid can be placed on another, their sorted dimensions
// will also satisfy the same 3-dimensional comparison.
//
// Example:
// [4, 2, 3] -> [4, 3, 2]
// We always use this one representation instead of trying
// [4,2,3], [4,3,2], [2,4,3], etc.
//
// Why sort the cuboids themselves?
//
// We sort cuboids in decreasing order of their dimensions.
// If cuboid A can contain cuboid B, A will appear before B
// in this sorted order.
//
// Example:
// A = [5, 4, 3]
// B = [4, 3, 2]
//
// Since A is larger in every dimension, A comes before B.
//
// Therefore, a valid stack can always be constructed by
// moving from left to right in this sorted array.
//
// We don't need to try every possible ordering of the cuboids.
// The sorting gives us the only order that can contain a valid stack.
//
// We still consider every possible subset using take/skip DP:
//
// Take    -> put the current cuboid on the previous cuboid
// Skip    -> don't use the current cuboid
//
// So:
// Sorting dimensions  -> removes the need to try rotations
// Sorting cuboids     -> removes the need to try permutations
// Take/skip DP        -> considers all possible subsets
/**
 * [PROBLEM STATEMENT]
 * #1691 - Maximum Height by Stacking Cuboids (Hard)
 *
 * Given n cuboids where the dimensions of the i^th cuboid is cuboids[i] = [width_i, length_i, height_i]
 * (0-indexed). Choose a subset of cuboids and place them on each other.
 *
 * You can place cuboid i on cuboid j if width_i <= width_j and length_i <= length_j and height_i <=
 * height_j. You can rearrange any cuboid's dimensions by rotating it to put it on another cuboid.
 *
 * Return the maximum height of the stacked cuboids.
 *
 * Example 1:
 *
 * Input: cuboids = [[50,45,20],[95,37,53],[45,23,12]]
 * Output: 190
 * Explanation:
 * Cuboid 1 is placed on the bottom with the 53x37 side facing down with height 95.
 * Cuboid 0 is placed next with the 45x20 side facing down with height 50.
 * Cuboid 2 is placed next with the 23x12 side facing down with height 45.
 * The total height is 95 + 50 + 45 = 190.
 *
 * Example 2:
 *
 * Input: cuboids = [[38,25,45],[76,35,3]]
 * Output: 76
 * Explanation:
 * You can't place any of the cuboids on the other.
 * We choose cuboid 1 and rotate it so that the 35x3 side is facing down and its height is 76.
 *
 * Example 3:
 *
 * Input: cuboids = [[7,11,17],[7,17,11],[11,7,17],[11,17,7],[17,7,11],[17,11,7]]
 * Output: 102
 * Explanation:
 * After rearranging the cuboids, you can see that all cuboids have the same dimension.
 * You can place the 11x7 side down on all cuboids so their heights are 17.
 * The maximum height of stacked cuboids is 6 * 17 = 102.
 *
 * Constraints:
 *
 * - n == cuboids.length
 *
 * - 1 <= n <= 100
 *
 * - 1 <= width_i, length_i, height_i <= 100
 */
public class Solution1691_MaximumHeightByStackingCuboids_Approach3 {
    Integer[][] dp;
    public int maxHeight(int[][] cuboids) {
        int n = cuboids.length;

        dp = new Integer[n+1][n+1];

        for(int i=0;i<n;i++){
            Arrays.sort(cuboids[i]);

            int temp = cuboids[i][0];
            cuboids[i][0] = cuboids[i][2];
            cuboids[i][2] = temp;
        }
        
        Arrays.sort(cuboids,(a,b)->{
            if(a[0] != b[0])
                return b[0] - a[0];
            if(a[1] != b[1])
                return b[1] - a[1];
            return b[2] - a[2];
        });

        return dfs(cuboids,n,-1,0);
    }

    private int dfs(int[][] cuboids,int n,int pI,int i){
        if(i >= n)
            return 0;

        if(dp[pI+1][i] != null)
            return dp[pI+1][i];
        
        int take = 0 , notTake = 0;

        int[] prevA = new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MAX_VALUE};
        if(pI != -1)
            prevA = cuboids[pI];
        
        notTake = dfs(cuboids,n,pI,i+1);

        if(prevA[0] >= cuboids[i][0] && prevA[1] >= cuboids[i][1] && prevA[2] >= cuboids[i][2])
            take = cuboids[i][0] + dfs(cuboids,n,i,i+1);
        
        return dp[pI+1][i] = Math.max(take,notTake);
    }
}
