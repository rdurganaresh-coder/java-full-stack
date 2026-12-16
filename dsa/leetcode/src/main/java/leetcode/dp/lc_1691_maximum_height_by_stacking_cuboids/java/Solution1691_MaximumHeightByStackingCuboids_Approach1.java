package leetcode.dp.lc_1691_maximum_height_by_stacking_cuboids.java;

// Problem: Maximum Height by Stacking Cuboids
// Approach 1/3: 1691. Maximum Height by Stacking Cuboids | Intuition + Approach | Java
// Source: https://leetcode.com/problems/maximum-height-by-stacking-cuboids/

import java.util.*;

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
public class Solution1691_MaximumHeightByStackingCuboids_Approach1 {
    public int maxHeight(int[][] cuboids) {
        int n=cuboids.length;
        //as per given qeustion we can rearrange then dimensions of a particular cuboid
        //Step 1:sort dimensions of each cuboid so that we can rotate them freely
        for (int[] cuboid : cuboids) {
            Arrays.sort(cuboid); // sort dimensions of each cuboid
        }
        //since we have to put cuboid stack in a manner that below is bigger in every side of cuboid above it
        //Step 2:sort cuboids based on dimensions for LIS
        Arrays.sort(cuboids, (a,b)->{
            if (a[0] != b[0]) return b[0] - a[0];
            if (a[1] != b[1]) return b[1] - a[1];
            return b[2]-a[2];
        });
        //this matches with behaviour of Longest Increasing Subsequence where we have to find longest subsequence which is increasing, but the case is we have to 3D in place of 1D now
        // Step 3: Apply LIS in 3D based on conditions
        int[] dp=new int[n];
        int max=0;

        for(int i=0; i<n; i++){
            dp[i] = cuboids[i][2]; //at least we can place cuboid i alone:default set if can't change later
            for(int j=0; j<i; j++){
                if (canPlace(cuboids[i], cuboids[j])) {
                    dp[i]=Math.max(dp[i], dp[j]+cuboids[i][2]);
                }
            }
            max = Math.max(max, dp[i]);
        }

        return max;
    }

    //chheck if 'a' can be placed on 'b'
    private boolean canPlace(int[] a, int[] b) {
        return a[0]<=b[0] && a[1]<=b[1] && a[2]<=b[2];
    }
}
