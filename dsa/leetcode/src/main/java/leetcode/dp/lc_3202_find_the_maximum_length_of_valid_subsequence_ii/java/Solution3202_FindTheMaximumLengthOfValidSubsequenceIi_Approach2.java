package leetcode.dp.lc_3202_find_the_maximum_length_of_valid_subsequence_ii.java;

// Problem: Find the Maximum Length of Valid Subsequence II
// Approach 2/3: ✔️ Easy Solution & ENG + HING Explained ✔️ | 🔥Beats 100% 🔥 | 🌟 O(N * K) 🌟 | 🔥 2-DP + MA 🔥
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
public class Solution3202_FindTheMaximumLengthOfValidSubsequenceIi_Approach2 
{
    public int maximumLength(int[] nums, int k) 
    {
        // Step 1: Prepare a 2D DP table to track remainder transitions
        int[][] dp = new int[k][k]; // dp[prev_rem][curr_rem]
        int maxLength = 0;

        // Step 2: Loop through each number in the array
        for (int num : nums) 
        {
            int current_rem = num % k;

            // Step 3: Try to extend previous sequences
            for (int prev_rem = 0; prev_rem < k; prev_rem++) 
            {
                // Step 4: Update DP table to build longer valid subsequence
                dp[prev_rem][current_rem] = dp[current_rem][prev_rem] + 1;

                // Step 5: Keep track of the maximum length found
                if (dp[prev_rem][current_rem] > maxLength) 
                {
                    maxLength = dp[prev_rem][current_rem];
                }
            }
        }

        // Step 6: Return the final result
        return maxLength;
    }
}
