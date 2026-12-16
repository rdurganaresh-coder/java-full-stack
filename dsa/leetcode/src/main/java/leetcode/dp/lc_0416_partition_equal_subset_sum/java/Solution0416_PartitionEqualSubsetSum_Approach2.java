package leetcode.dp.lc_0416_partition_equal_subset_sum.java;

// Problem: Partition Equal Subset Sum
// Approach 2/3: 【Video】Detailed explanation with dynamic programming
// Source: https://leetcode.com/problems/partition-equal-subset-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #416 - Partition Equal Subset Sum (Medium)
 *
 * Given an integer array nums, return true if you can partition the array into two subsets such that the
 * sum of the elements in both subsets is equal or false otherwise.
 *
 * Example 1:
 *
 * Input: nums = [1,5,11,5]
 * Output: true
 * Explanation: The array can be partitioned as [1, 5, 5] and [11].
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,5]
 * Output: false
 * Explanation: The array cannot be partitioned into equal sum subsets.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 200
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution0416_PartitionEqualSubsetSum_Approach2 {
    public boolean canPartition(int[] nums) {
        int total = Arrays.stream(nums).sum();
        if (total % 2 != 0) return false;

        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int n : nums) {
            for (int i = target; i >= n; i--) {
                if (dp[i]) continue;
                if (dp[i - n]) dp[i] = true;
                if (dp[target]) return true;
            }
        }

        return false;        
    }
}
