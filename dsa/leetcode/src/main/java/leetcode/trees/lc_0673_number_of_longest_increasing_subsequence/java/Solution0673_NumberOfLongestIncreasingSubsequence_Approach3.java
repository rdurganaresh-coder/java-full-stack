package leetcode.trees.lc_0673_number_of_longest_increasing_subsequence.java;

// Problem: Number of Longest Increasing Subsequence
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/number-of-longest-increasing-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #673 - Number of Longest Increasing Subsequence (Medium)
 *
 * Given an integer array nums, return the number of longest increasing subsequences.
 *
 * Notice that the sequence has to be strictly increasing.
 *
 * Example 1:
 *
 * Input: nums = [1,3,5,4,7]
 * Output: 2
 * Explanation: The two longest increasing subsequences are [1, 3, 4, 7] and [1, 3, 5, 7].
 *
 * Example 2:
 *
 * Input: nums = [2,2,2,2,2]
 * Output: 5
 * Explanation: The length of the longest increasing subsequence is 1, and there are 5 increasing
 * subsequences of length 1, so output 5.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2000
 *
 * - -10^6 <= nums[i] <= 10^6
 *
 * - The answer is guaranteed to fit inside a 32-bit integer.
 */
public class Solution0673_NumberOfLongestIncreasingSubsequence_Approach3 {
    public int findNumberOfLIS(int[] nums) {
        int[][] dp = new int[nums.length][2];
        int LISLength = 0;
        int LISCount = 0;
        for (int i = nums.length - 1; i >= 0; i--) {
            int maxLength = 1;
            int maxCount = 1;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] > nums[i]) {
                    int length = dp[j][0];
                    int count = dp[j][1];
                    if (length + 1 > maxLength) {
                        maxLength = length + 1;
                        maxCount = count;
                    } else if (length + 1 == maxLength) {
                        maxCount += count;
                    }
                }
            }
            if (maxLength > LISLength) {
                LISLength = maxLength;
                LISCount = maxCount;
            } else if (maxLength == LISLength) {
                LISCount += maxCount;
            }
            dp[i] = new int[] { maxLength, maxCount };
        }
        return LISCount;
    }
}
