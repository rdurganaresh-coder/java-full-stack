package leetcode.dp.lc_1425_constrained_subsequence_sum.java;

// Problem: Constrained Subsequence Sum
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/constrained-subsequence-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1425 - Constrained Subsequence Sum (Hard)
 *
 * Given an integer array nums and an integer k, return the maximum sum of a non-empty subsequence of that
 * array such that for every two consecutive integers in the subsequence, nums[i] and nums[j], where i < j,
 * the condition j - i <= k is satisfied.
 *
 * A subsequence of an array is obtained by deleting some number of elements (can be zero) from the array,
 * leaving the remaining elements in their original order.
 *
 * Example 1:
 *
 * Input: nums = [10,2,-10,5,20], k = 2
 * Output: 37
 * Explanation: The subsequence is [10, 2, 5, 20].
 *
 * Example 2:
 *
 * Input: nums = [-1,-2,-3], k = 1
 * Output: -1
 * Explanation: The subsequence must be non-empty, so we choose the largest number.
 *
 * Example 3:
 *
 * Input: nums = [10,-2,-10,-5,20], k = 2
 * Output: 23
 * Explanation: The subsequence is [10, -2, -5, 20].
 *
 * Constraints:
 *
 * - 1 <= k <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 */
public class Solution1425_ConstrainedSubsequenceSum_Approach2 {
    public int constrainedSubsetSum(int[] nums, int k) {
        TreeMap<Integer, Integer> window = new TreeMap();
        window.put(0, 0);
        
        int dp[] = new int[nums.length];
        
        for (int i = 0; i < nums.length; i++) {
            dp[i] = nums[i] + window.lastKey();
            window.put(dp[i], window.getOrDefault(dp[i], 0) + 1);
            
            if (i >= k) {
                window.put(dp[i - k], window.get(dp[i - k]) - 1);
                if (window.get(dp[i - k]) == 0) {
                    window.remove(dp[i - k]);
                }
            }
        }
        
        int ans = Integer.MIN_VALUE;
        for (int num : dp) {
            ans = Math.max(ans, num);
        }
        
        return ans;
    }
}
