package leetcode.dp.lc_2464_minimum_subarrays_in_a_valid_split.java;

// Problem: Minimum Subarrays in a Valid Split
// Approach 1/1: Official Editorial #1
// Source: https://leetcode.com/problems/minimum-subarrays-in-a-valid-split/

import java.util.*;

public class Solution2464_MinimumSubarraysInAValidSplit {

    static final int INF = 1000000000;

    public int validSubarraySplit(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, INF);
        dp[0] = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (gcd(nums[i - 1], nums[j - 1]) > 1) {
                    dp[i] = Math.min(dp[i], dp[j - 1] + 1);
                }
            }
        }
        return dp[n] == INF ? -1 : dp[n];
    }

    public static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
