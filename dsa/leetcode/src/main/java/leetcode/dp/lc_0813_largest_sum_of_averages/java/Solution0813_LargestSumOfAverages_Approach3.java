package leetcode.dp.lc_0813_largest_sum_of_averages.java;

// Problem: Largest Sum of Averages
// Approach 3/3: Easy solution using Recursion all possible ways with memoization (DP) || JAVA 
// Source: https://leetcode.com/problems/largest-sum-of-averages/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #813 - Largest Sum of Averages (Medium)
 *
 * You are given an integer array nums and an integer k. You can partition the array into at most k non-
 * empty adjacent subarrays. The score of a partition is the sum of the averages of each subarray.
 *
 * Note that the partition must use every integer in nums, and that the score is not necessarily an integer.
 *
 * Return the maximum score you can achieve of all the possible partitions. Answers within 10^-6 of the
 * actual answer will be accepted.
 *
 * Example 1:
 *
 * Input: nums = [9,1,2,3,9], k = 3
 * Output: 20.00000
 * Explanation:
 * The best choice is to partition nums into [9], [1, 2, 3], [9]. The answer is 9 + (1 + 2 + 3) / 3 + 9 = 20.
 * We could have also partitioned nums into [9, 1], [2], [3, 9], for example.
 * That partition would lead to a score of 5 + 2 + 6 = 13, which is worse.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5,6,7], k = 4
 * Output: 20.50000
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 10^4
 *
 * - 1 <= k <= nums.length
 */
public class Solution0813_LargestSumOfAverages_Approach3 {
    double[][] memo;
    double[] prefix;
    int n;

    public double largestSumOfAverages(int[] nums, int k) {
        n = nums.length;
        memo = new double[n][k + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(memo[i], -1.0);
        }

        // 0-based prefix
        prefix = new double[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }

        return dfs(0, k, nums);
    }

    private double dfs(int i, int k, int[] nums) {
        if (memo[i][k] >= 0) return memo[i][k];
        if (k == 1) { // only one group left: take avg of rest
            double sum = prefix[n - 1] - (i > 0 ? prefix[i - 1] : 0);
            return sum / (n - i);
        }

        double ans = 0;
        for (int j = i; j < n; j++) {
            double sum = prefix[j] - (i > 0 ? prefix[i - 1] : 0);
            double avg = sum / (j - i + 1);

            if (j + 1 < n) { // leave space for remaining groups
                ans = Math.max(ans, avg + dfs(j + 1, k - 1, nums));
            }
        }

        return memo[i][k] = ans;
    }
}
