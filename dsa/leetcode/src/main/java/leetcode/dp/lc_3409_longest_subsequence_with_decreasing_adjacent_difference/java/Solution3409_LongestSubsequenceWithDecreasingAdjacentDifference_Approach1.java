package leetcode.dp.lc_3409_longest_subsequence_with_decreasing_adjacent_difference.java;

// Problem: Longest Subsequence With Decreasing Adjacent Difference
// Approach 1/3: 132 ms !!! 2D DP approach with O(n * (300 + 300)) = O(n) Linear Time Complexity
// Source: https://leetcode.com/problems/longest-subsequence-with-decreasing-adjacent-difference/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3409 - Longest Subsequence With Decreasing Adjacent Difference (Medium)
 *
 * You are given an array of integers nums.
 *
 * Your task is to find the length of the longest subsequence seq of nums, such that the absolute
 * differences between consecutive elements form a non-increasing sequence of integers. In other words, for
 * a subsequence seq_0, seq_1, seq_2, ..., seq_m of nums, |seq_1 - seq_0| >= |seq_2 - seq_1| >= ... >=
 * |seq_m - seq_m - 1|.
 *
 * Return the length of such a subsequence.
 *
 * Example 1:
 *
 * Input: nums = [16,6,3]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The longest subsequence is [16, 6, 3] with the absolute adjacent differences [10, 3].
 *
 * Example 2:
 *
 * Input: nums = [6,5,3,4,2,1]
 *
 * Output: 4
 *
 * Explanation:
 *
 * The longest subsequence is [6, 4, 2, 1] with the absolute adjacent differences [2, 2, 1].
 *
 * Example 3:
 *
 * Input: nums = [10,20,10,19,10,20]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The longest subsequence is [10, 20, 10, 19, 10] with the absolute adjacent differences [10, 10, 9, 9].
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 300
 */
public class Solution3409_LongestSubsequenceWithDecreasingAdjacentDifference_Approach1 {
    public int longestSubsequence(int[] nums) {
         // Create a 2D array for dynamic programming
        int[][] dp = new int[302][302];
        
        // Iterate through the array from right to left
        for (int i = nums.length - 1; i >= 0; --i) {
            int num = nums[i];
            
            // For each possible next number
            for (int next = 1; next <= 300; ++next) {
                int diff = Math.abs(next - num);
                dp[num][diff] = Math.max(dp[num][diff], dp[next][diff] + 1);
            }
            
            // Update dp values for current number
            for (int j = 1; j <= 300; ++j) {
                dp[num][j] = Math.max(dp[num][j], dp[num][j - 1]);
            }
        }
        
        // Find the maximum value in dp array
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i <= 301; ++i) {
            for (int j = 0; j <= 301; ++j) {
                ans = Math.max(ans, dp[i][j]);
            }
        }
        
        return ans;
    }
}
