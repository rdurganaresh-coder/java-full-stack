package leetcode.dp.lc_0494_target_sum.java;

// Problem: Target Sum
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/target-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #494 - Target Sum (Medium)
 *
 * You are given an integer array nums and an integer target.
 *
 * You want to build an expression out of nums by adding one of the symbols '+' and '-' before each integer
 * in nums and then concatenate all the integers.
 *
 * - For example, if nums = [2, 1], you can add a '+' before 2 and a '-' before 1 and concatenate them to
 * build the expression "+2-1".
 *
 * Return the number of different expressions that you can build, which evaluates to target.
 *
 * Example 1:
 *
 * Input: nums = [1,1,1,1,1], target = 3
 * Output: 5
 * Explanation: There are 5 ways to assign symbols to make the sum of nums be target 3.
 * -1 + 1 + 1 + 1 + 1 = 3
 * +1 - 1 + 1 + 1 + 1 = 3
 * +1 + 1 - 1 + 1 + 1 = 3
 * +1 + 1 + 1 - 1 + 1 = 3
 * +1 + 1 + 1 + 1 - 1 = 3
 *
 * Example 2:
 *
 * Input: nums = [1], target = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 20
 *
 * - 0 <= nums[i] <= 1000
 *
 * - 0 <= sum(nums[i]) <= 1000
 *
 * - -1000 <= target <= 1000
 */
public class Solution0494_TargetSum_Approach3 {

    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = Arrays.stream(nums).sum();
        int[][] dp = new int[nums.length][2 * totalSum + 1];

        // Initialize the first row of the DP table
        dp[0][nums[0] + totalSum] = 1;
        dp[0][-nums[0] + totalSum] += 1;

        // Fill the DP table
        for (int index = 1; index < nums.length; index++) {
            for (int sum = -totalSum; sum <= totalSum; sum++) {
                if (dp[index - 1][sum + totalSum] > 0) {
                    dp[index][sum + nums[index] + totalSum] += dp[index -
                        1][sum + totalSum];
                    dp[index][sum - nums[index] + totalSum] += dp[index -
                        1][sum + totalSum];
                }
            }
        }

        // Return the result if the target is within the valid range
        return Math.abs(target) > totalSum
            ? 0
            : dp[nums.length - 1][target + totalSum];
    }
}
