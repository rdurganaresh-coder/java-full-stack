package leetcode.dp.lc_3473_sum_of_k_subarrays_with_length_at_least_m.java;

// Problem: Sum of K Subarrays With Length at Least M
// Approach 2/3: [C++ & Java] DP solution with state transition - Explained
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
public class Solution3473_SumOfKSubarraysWithLengthAtLeastM_Approach2 {
    int[][][] dp;
    
    int solve(int[] nums, int m, int k, int i, int status){ 
        if(i >= nums.length && k == 0) return 0;          // when reach end with k == 0 means we found all blocks and return 0 as valid sub array sets
        if(i >= nums.length || k < 0) return -20000000;   // we reach end with out k == 0 or we got k less than 0 which is invalid selection, so return a smallest value so that this flow is considered as invalid and don't consider as the answer.
        if(dp[i][k][status] != -1) return dp[i][k][status];
        int res = -20000000;
        if(status == 1 ) res = Math.max(res, nums[i] + solve(nums, m, k, i+1, 1));  // continue taking sum of current item 
    
        if(i+m <= nums.length){         // start a new sub array -> so take sum of m items and cont recursion
            int sum = 0;
            for(int t = i; t < i+m; ++t) sum += nums[t];
            res = Math.max(res, sum + solve(nums, m, k-1, i+m, 1));
        }
        return dp[i][k][status] = Math.max(res, solve(nums, m, k, i+1, 0));  // skip the current item and set status to zero as we are breaking the last sub array.
    }
    
    public int maxSum(int[] nums, int k, int m) {
        dp = new int[2001][k+1][2];
        Arrays.stream(dp).forEach(grid -> Arrays.stream(grid).forEach(row -> Arrays.fill(row, -1)));
        return solve(nums, m, k, 0, 0);
    }
}
