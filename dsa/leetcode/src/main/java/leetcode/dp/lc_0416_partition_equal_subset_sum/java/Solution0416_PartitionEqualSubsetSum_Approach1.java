package leetcode.dp.lc_0416_partition_equal_subset_sum.java;

// Problem: Partition Equal Subset Sum
// Approach 1/3: 0/1 Knapsack DP |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java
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
public class Solution0416_PartitionEqualSubsetSum_Approach1 {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) totalSum += num;
        if (totalSum % 2 != 0) return false;
        int targetSum = totalSum / 2;
        boolean[] dp = new boolean[targetSum + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int currSum = targetSum; currSum >= num; currSum--) {
                dp[currSum] = dp[currSum] || dp[currSum - num];
                if (dp[targetSum]) return true;
            }
        }
        return dp[targetSum];
    }
}
