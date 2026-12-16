package leetcode.dp.lc_3578_count_partitions_with_max_min_difference_at_most_k.java;

// Problem: Count Partitions With Max-Min Difference at Most K
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-partitions-with-max-min-difference-at-most-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3578 - Count Partitions With Max-Min Difference at Most K (Medium)
 *
 * You are given an integer array nums and an integer k. Your task is to partition nums into one or more
 * non-empty contiguous segments such that in each segment, the difference between its maximum and minimum
 * elements is at most k.
 *
 * Return the total number of ways to partition nums under this condition.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: nums = [9,4,1,3,7], k = 4
 *
 * Output: 6
 *
 * Explanation:
 *
 * There are 6 valid partitions where the difference between the maximum and minimum elements in each
 * segment is at most k = 4:
 *
 * - [[9], [4], [1], [3], [7]]
 *
 * - [[9], [4], [1], [3, 7]]
 *
 * - [[9], [4], [1, 3], [7]]
 *
 * - [[9], [4, 1], [3], [7]]
 *
 * - [[9], [4, 1], [3, 7]]
 *
 * - [[9], [4, 1, 3], [7]]
 *
 * Example 2:
 *
 * Input: nums = [3,3,4], k = 0
 *
 * Output: 2
 *
 * Explanation:
 *
 * There are 2 valid partitions that satisfy the given conditions:
 *
 * - [[3], [3], [4]]
 *
 * - [[3, 3], [4]]
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 5 * 10^4
 *
 * - 1 <= nums[i] <= 10^9
 *
 * - 0 <= k <= 10^9
 */
public class Solution3578_CountPartitionsWithMaxMinDifferenceAtMostK_Approach1 {

    public int countPartitions(int[] nums, int k) {
        int n = nums.length;
        long mod = (long) 1e9 + 7;
        long[] dp = new long[n + 1];
        long[] prefix = new long[n + 1];
        TreeMap<Integer, Integer> cnt = new TreeMap<>();

        dp[0] = 1;
        prefix[0] = 1;
        for (int i = 0, j = 0; i < n; i++) {
            cnt.put(nums[i], cnt.getOrDefault(nums[i], 0) + 1);
            // adjust window
            while (j <= i && cnt.lastKey() - cnt.firstKey() > k) {
                cnt.put(nums[j], cnt.get(nums[j]) - 1);
                if (cnt.get(nums[j]) == 0) {
                    cnt.remove(nums[j]);
                }
                j++;
            }

            dp[i + 1] = (prefix[i] - (j > 0 ? prefix[j - 1] : 0) + mod) % mod;
            prefix[i + 1] = (prefix[i] + dp[i + 1]) % mod;
        }

        return (int) dp[n];
    }
}
