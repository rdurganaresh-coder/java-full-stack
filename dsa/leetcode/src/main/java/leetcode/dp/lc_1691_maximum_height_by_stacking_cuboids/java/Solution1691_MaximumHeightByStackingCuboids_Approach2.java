package leetcode.dp.lc_1691_maximum_height_by_stacking_cuboids.java;

// Problem: Maximum Height by Stacking Cuboids
// Approach 2/3: The best I can prove (Took myself serious time to do so) 
// Source: https://leetcode.com/problems/maximum-height-by-stacking-cuboids/

import java.util.*;

/**
Key Observation for solving the problem:
1.  If cuboid A is stackable on cuboid B in some arbitirary arangement
    Say (a1, a2, a3) and (b1, b2, b3)
    Then if we arrange both cuboids such that their dimensions are in sorted order
    -> (as, am, al) and (bs, bm, bl), they will be still stackable.

    Proof: 
        Given: A is stackable on B
            Meaning, a1 <= b1, a2 <= b2 and a3 <= b3.
        To Proove : Sorted arrangement of A is still stackable on sorted arrangment of B.
            Meaning, as <= bs, am <= bm and al <= bl.

        Lets Go !
        1. Prooving that as <= bs
            as = Min(a1, a2, a3)
            bs = Min(b1, b2, b3)
            Since for every number x in A, there is a corresponding number y in B,
            such that x <= y.
            So for the smallest number in A, as, there should be a corresponding 
            gte number in B.
            So what about rest of the numbers in B, can they be smaller than as ?
            No, this is because am and al are gte than as, and rest of the two numbers
            in B are both gte than am and al respectively. So they are also gte than as. 

            This prooves that the smallest number in A, as <= bs, smallest in B
        2. Prooving that al <= bl
            al = Max(a1, a2, a3)
            bl = Max(b1, b2, b3)
            For the greatest number in A, there should be a gte number in B. 
            This ensures that there is some number in B, y >= al.
            Then this is obvious that, the greatest number in b, bl >= al.

        3. Prooving that am <= bm
            There are two numbers in A, which are gte am, i.e, am and al.
            am has corresponding number x in B, such that x >= am
            al has a corressponding number y in B, such that y >= al
            This means, that out of 3 numbers in B, there are atleast two numbers
            which are gte to am. The third number in B, say z.
            if z is not gte to am, then sorting xyz will keep z at first, 
            making x or y mid, meaning bm >= am.
            if z it gte to am, then every number in B is gte am. 
            Meaning bm >= am.
*/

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
public class Solution1691_MaximumHeightByStackingCuboids_Approach2 {
    public int maxHeight(int[][] cuboids) {
        // rearrange each cuboid such that their dimensions are sorted
        int n = cuboids.length;
        for(int i=0; i < n; i++){
            Arrays.sort(cuboids[i]);
        }
        // This is because we want to maximize total height.
        // We will keep height as the largest dimension of each cuboid
        // This also reduces the search space of the problem (as we don't have to try different orientations)
        // Also this doesn't change stackability of two cuboids

        // Now sort cuboids based on each dimension
        Arrays.sort(cuboids, (a, b) -> {
            if(a[0] != b[0]){
                return Integer.compare(b[0], a[0]);
            }
            if(a[1] != b[1]){
                return Integer.compare(b[1], a[1]);
            }
            return Integer.compare(b[2], a[2]);
        });
        // After doing this, we know that for i < j, 
        // j may or may not be stackable on i, 
        // but we are sure that i cannot be stacked on j.
        // as one of the dimension on of i is greater than that of j 

        // rest is LIS

        int[] dp = new int[n];
        int ans = 0;
        for(int i=n-1; i >= 0; i--){
            dp[i] = cuboids[i][2];
            for(int j=i+1; j < n; j++){
                if( (cuboids[j][0] <= cuboids[i][0])
                && (cuboids[j][1] <= cuboids[i][1]) 
                && (cuboids[j][2] <= cuboids[i][2])){
                    dp[i] = Math.max(dp[i], cuboids[i][2] + dp[j]);
                }
            }
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }
}
