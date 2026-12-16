package leetcode.dp.lc_1458_max_dot_product_of_two_subsequences.java;

// Problem: Max Dot Product of Two Subsequences
// Approach 3/3: 💤 You don't understand? You'll understand NOW! 💤
// Source: https://leetcode.com/problems/max-dot-product-of-two-subsequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1458 - Max Dot Product of Two Subsequences (Hard)
 *
 * Given two arrays nums1 and nums2.
 *
 * Return the maximum dot product between non-empty subsequences of nums1 and nums2 with the same length.
 *
 * A subsequence of an array is a new array which is formed from the original array by deleting some (can be
 * none) of the characters without disturbing the relative positions of the remaining characters. (ie,
 * [2,3,5] is a subsequence of [1,2,3,4,5] while [1,5,3] is not).
 *
 * Example 1:
 *
 * Input: nums1 = [2,1,-2,5], nums2 = [3,0,-6]
 * Output: 18
 * Explanation: Take subsequence [2,-2] from nums1 and subsequence [3,-6] from nums2.
 * Their dot product is (2*3 + (-2)*(-6)) = 18.
 *
 * Example 2:
 *
 * Input: nums1 = [3,-2], nums2 = [2,-6,7]
 * Output: 21
 * Explanation: Take subsequence [3] from nums1 and subsequence [7] from nums2.
 * Their dot product is (3*7) = 21.
 *
 * Example 3:
 *
 * Input: nums1 = [-1,-1], nums2 = [1,1]
 * Output: -1
 * Explanation: Take subsequence [-1] from nums1 and subsequence [1] from nums2.
 * Their dot product is -1.
 *
 * Constraints:
 *
 * - 1 <= nums1.length, nums2.length <= 500
 *
 * - -1000 <= nums1[i], nums2[i] <= 1000
 */
public class Solution1458_MaxDotProductOfTwoSubsequences_Approach3 {
    public int maxDotProduct(int[] nums1, int[] nums2) {
        int n = nums1.length, m = nums2.length;
        
        int[][] dp = new int[n + 1][m + 1];

        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int product = nums1[i - 1] * nums2[j - 1];
                
                int max = product;
                int candidate = product + dp[i - 1][j - 1];
                if (candidate > max) max = candidate;
                if (dp[i - 1][j] > max) max = dp[i - 1][j];
                if (dp[i][j - 1] > max) max = dp[i][j - 1];
                dp[i][j] = max;
            }
        }
        
        return dp[n][m];
    }
}
