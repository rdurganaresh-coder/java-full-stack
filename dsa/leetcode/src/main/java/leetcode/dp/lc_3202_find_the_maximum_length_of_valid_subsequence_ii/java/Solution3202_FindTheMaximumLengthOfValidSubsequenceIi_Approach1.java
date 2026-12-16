package leetcode.dp.lc_3202_find_the_maximum_length_of_valid_subsequence_ii.java;

// Problem: Find the Maximum Length of Valid Subsequence II
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-the-maximum-length-of-valid-subsequence-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3202 - Find the Maximum Length of Valid Subsequence II (Medium)
 *
 * You are given an integer array nums and a positive integer k.
 *
 * A subsequence sub of nums with length x is called valid if it satisfies:
 *
 * - (sub[0] + sub[1]) % k == (sub[1] + sub[2]) % k == ... == (sub[x - 2] + sub[x - 1]) % k.
 *
 * Return the length of the longest valid subsequence of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5], k = 2
 *
 * Output: 5
 *
 * Explanation:
 *
 * The longest valid subsequence is [1, 2, 3, 4, 5].
 *
 * Example 2:
 *
 * Input: nums = [1,4,2,3,1,4], k = 3
 *
 * Output: 4
 *
 * Explanation:
 *
 * The longest valid subsequence is [1, 4, 1, 4].
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^3
 *
 * - 1 <= nums[i] <= 10^7
 *
 * - 1 <= k <= 10^3
 */
public class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach1 {

    public int maximumLength(int[] nums, int k) {
        int[][] dp = new int[k][k];
        int res = 0;
        for (int num : nums) {
            num %= k;
            for (int prev = 0; prev < k; prev++) {
                dp[prev][num] = dp[num][prev] + 1;
                res = Math.max(res, dp[prev][num]);
            }
        }
        return res;
    }
}
