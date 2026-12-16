package leetcode.dp.lc_3473_sum_of_k_subarrays_with_length_at_least_m.java;

// Problem: Sum of K Subarrays With Length at Least M
// Approach 3/3: Java || DP Optimisation using suffix max and prefix sum|| Space Optimised
// Source: https://leetcode.com/problems/sum-of-k-subarrays-with-length-at-least-m/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3473 - Sum of K Subarrays With Length at Least M (Medium)
 *
 * You are given an integer array nums and two integers, k and m.
 *
 * Return the maximum sum of k non-overlapping subarrays of nums, where each subarray has a length of at least m.
 *
 * Example 1:
 *
 * Input: nums = [1,2,-1,3,3,4], k = 2, m = 2
 *
 * Output: 13
 *
 * Explanation:
 *
 * The optimal choice is:
 *
 * - Subarray nums[3..5] with sum 3 + 3 + 4 = 10 (length is 3 >= m).
 *
 * - Subarray nums[0..1] with sum 1 + 2 = 3 (length is 2 >= m).
 *
 * The total sum is 10 + 3 = 13.
 *
 * Example 2:
 *
 * Input: nums = [-10,3,-1,-2], k = 4, m = 1
 *
 * Output: -10
 *
 * Explanation:
 *
 * The optimal choice is choosing each element as a subarray. The output is (-10) + 3 + (-1) + (-2) = -10.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2000
 *
 * - -10^4 <= nums[i] <= 10^4
 *
 * - 1 <= k <= floor(nums.length / m)
 *
 * - 1 <= m <= 3
 */
public class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach3 {
    static int l = Integer.MIN_VALUE;
    public int maxSum(int[] nums, int K, int m) {
        int n = nums.length;
        int[] pre = new int[n];
        for (int i = 0; i < n; i++) pre[i] = (i == 0 ? 0 : pre[i - 1]) + nums[i];
        int[][] dp = new int[2][n + 1];
        for (int k = 0; k <= K; k++) {
            int sMax = l;
            for (int i = n; i >= 0; i--) {
                if (i == n) dp[k & 1][i] = (k == 0 ? 0 : l);
                else dp[k & 1][i] = dp[k & 1][i + 1];
                if (i <= n - m && k > 0 && dp[(k - 1) & 1][i + m] != l) {
                    sMax = Math.max(sMax, dp[(k - 1) & 1][i + m] + pre[i + m - 1]);
                    dp[k & 1][i] = Math.max(dp[k & 1][i], sMax - (i == 0 ? 0 : pre[i - 1]));
                }
            }
        }
        return dp[K & 1][0];
    }
}
