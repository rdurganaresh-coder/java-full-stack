package leetcode.trees.lc_0673_number_of_longest_increasing_subsequence.java;

// Problem: Number of Longest Increasing Subsequence
// Approach 2/3: Official Editorial #2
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
public class Solution0673_NumberOfLongestIncreasingSubsequence_Approach2 {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] length = new int[n];
        int[] count = new int[n];
        int maxLength = 0;
        int result = 0;
        for (int i = 0; i < n; i++) {
            calculateDP(i, nums, length, count);
            maxLength = Math.max(maxLength, length[i]);
        }

        for (int i = 0; i < n; i++) {
            if (length[i] == maxLength) {
                result += count[i];
            }
        }

        return result;
    }

    private void calculateDP(int i, int[] nums, int[] length, int[] count) {
        if (length[i] != 0) {
            return;
        }

        length[i] = 1;
        count[i] = 1;

        for (int j = 0; j < i; j++) {
            if (nums[j] < nums[i]) {
                calculateDP(j, nums, length, count);
                if (length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1;
                    count[i] = 0;
                }
                if (length[j] + 1 == length[i]) {
                    count[i] += count[j];
                }
            }
        }
    }
}
