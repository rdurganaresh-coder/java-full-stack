package leetcode.dp.lc_1043_partition_array_for_maximum_sum.java;

// Problem: Partition Array for Maximum Sum
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/partition-array-for-maximum-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1043 - Partition Array for Maximum Sum (Medium)
 *
 * Given an integer array arr, partition the array into (contiguous) subarrays of length at most k. After
 * partitioning, each subarray has their values changed to become the maximum value of that subarray.
 *
 * Return the largest sum of the given array after partitioning. Test cases are generated so that the answer
 * fits in a 32-bit integer.
 *
 * Example 1:
 *
 * Input: arr = [1,15,7,9,2,5,10], k = 3
 * Output: 84
 * Explanation: arr becomes [15,15,15,9,10,10,10]
 *
 * Example 2:
 *
 * Input: arr = [1,4,1,5,7,3,6,1,9,9,3], k = 4
 * Output: 83
 *
 * Example 3:
 *
 * Input: arr = [1], k = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= arr.length <= 500
 *
 * - 0 <= arr[i] <= 10^9
 *
 * - 1 <= k <= arr.length
 */
public class Solution1043_PartitionArrayForMaximumSum_Approach2 {
    public int maxSumAfterPartitioning(int[] arr, int k) {
        int N = arr.length;

        int[] dp = new int[N + 1];
        Arrays.fill(dp, 0);

        for (int start = N - 1; start >= 0; start--) {
            int currMax = 0;
            int end = Math.min(N, start + k);

            for (int i = start; i < end; i++) {
                currMax = Math.max(currMax, arr[i]);
                // Store the maximum of all options for the current subarray.
                dp[start] = Math.max(dp[start], dp[i + 1] + currMax * (i - start + 1));
            }
        }
        return dp[0];
    }
}
