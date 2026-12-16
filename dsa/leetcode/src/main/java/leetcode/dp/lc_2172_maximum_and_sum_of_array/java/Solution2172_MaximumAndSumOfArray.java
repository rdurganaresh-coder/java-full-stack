package leetcode.dp.lc_2172_maximum_and_sum_of_array.java;

// Problem: Maximum AND Sum of Array
// Approach 1/1: Maximum AND Sum using Bitmask Dynamic Programming & DFS
// Source: https://leetcode.com/problems/maximum-and-sum-of-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2172 - Maximum AND Sum of Array (Hard)
 *
 * You are given an integer array nums of length n and an integer numSlots such that 2 * numSlots >= n.
 * There are numSlots slots numbered from 1 to numSlots.
 *
 * You have to place all n integers into the slots such that each slot contains at most two numbers. The AND
 * sum of a given placement is the sum of the bitwise AND of every number with its respective slot number.
 *
 * - For example, the AND sum of placing the numbers [1, 3] into slot 1 and [4, 6] into slot 2 is equal to
 * (1 AND 1) + (3 AND 1) + (4 AND 2) + (6 AND 2) = 1 + 1 + 0 + 2 = 4.
 *
 * Return the maximum possible AND sum of nums given numSlots slots.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,6], numSlots = 3
 * Output: 9
 * Explanation: One possible placement is [1, 4] into slot 1, [2, 6] into slot 2, and [3, 5] into slot 3.
 * This gives the maximum AND sum of (1 AND 1) + (4 AND 1) + (2 AND 2) + (6 AND 2) + (3 AND 3) + (5 AND 3) =
 * 1 + 0 + 2 + 2 + 3 + 1 = 9.
 *
 * Example 2:
 *
 * Input: nums = [1,3,10,4,7,1], numSlots = 9
 * Output: 24
 * Explanation: One possible placement is [1, 1] into slot 1, [3] into slot 3, [4] into slot 4, [7] into
 * slot 7, and [10] into slot 9.
 * This gives the maximum AND sum of (1 AND 1) + (1 AND 1) + (3 AND 3) + (4 AND 4) + (7 AND 7) + (10 AND 9)
 * = 1 + 1 + 3 + 4 + 7 + 8 = 24.
 * Note that slots 2, 5, 6, and 8 are empty which is permitted.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= numSlots <= 9
 *
 * - 1 <= n <= 2 * numSlots
 *
 * - 1 <= nums[i] <= 15
 */
public class Solution2172_MaximumAndSumOfArray {
    public int maximumANDSum(int[] nums, int numSlots) {
        // Total positions available (each slot can have up to 2 numbers)
        int totalPositions = numSlots * 2;
        // Use memoization: dp[mask] stores the maximum AND sum from this state
        int[] dp = new int[1 << totalPositions];
        Arrays.fill(dp, -1);
        return dfs(nums, numSlots, 0, dp);
    }
    
    private int dfs(int[] nums, int numSlots, int mask, int[] dp) {
        int totalPositions = numSlots * 2;
        // index is the count of numbers already placed
        int index = Integer.bitCount(mask);
        if (index == nums.length) return 0;
        if (dp[mask] != -1) return dp[mask];
        
        int maxSum = 0;
        // Try to place nums[index] into any free slot position.
        for (int pos = 0; pos < totalPositions; pos++) {
            // If the current position is not used
            if ((mask & (1 << pos)) == 0) {
                // Determine slot number (1-indexed); each slot corresponds to two positions.
                int slot = pos / 2 + 1;
                // Calculate current AND value and add the result of further placements.
                int curr = (nums[index] & slot) + dfs(nums, numSlots, mask | (1 << pos), dp);
                maxSum = Math.max(maxSum, curr);
            }
        }
        
        dp[mask] = maxSum;
        return maxSum;
    }
  
}
