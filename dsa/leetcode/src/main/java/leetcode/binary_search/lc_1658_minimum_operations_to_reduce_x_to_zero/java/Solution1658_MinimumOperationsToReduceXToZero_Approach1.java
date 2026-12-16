package leetcode.binary_search.lc_1658_minimum_operations_to_reduce_x_to_zero.java;

// Problem: Minimum Operations to Reduce X to Zero
// Approach 1/2: ᯓ★ 100% Beats ⚡︎ • Master Sliding Window ★ Less Theory • Pookie POTD! ✈︎
// Source: https://leetcode.com/problems/minimum-operations-to-reduce-x-to-zero/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1658 - Minimum Operations to Reduce X to Zero (Medium)
 *
 * You are given an integer array nums and an integer x. In one operation, you can either remove the
 * leftmost or the rightmost element from the array nums and subtract its value from x. Note that this
 * modifies the array for future operations.
 *
 * Return the minimum number of operations to reduce x to exactly 0 if it is possible, otherwise, return -1.
 *
 * Example 1:
 *
 * Input: nums = [1,1,4,2,3], x = 5
 * Output: 2
 * Explanation: The optimal solution is to remove the last two elements to reduce x to zero.
 *
 * Example 2:
 *
 * Input: nums = [5,6,7,8,9], x = 4
 * Output: -1
 *
 * Example 3:
 *
 * Input: nums = [3,2,20,1,1,3], x = 10
 * Output: 5
 * Explanation: The optimal solution is to remove the last three elements and the first two elements (5
 * operations in total) to reduce x to zero.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^4
 *
 * - 1 <= x <= 10^9
 */
public class Solution1658_MinimumOperationsToReduceXToZero_Approach1 {
    public int minOperations(int[] nums, int x) {

        int n = nums.length;
        int total = 0;
        for (int num : nums) total += num;

        int target = total - x;

        if (target < 0) return -1;
        if (target == 0) return n;

        int left = 0;
        int sum = 0;
        int longest = -1;

        for (int right = 0; right < n; right++) {
            sum += nums[right];

            while (left <= right && sum > target)
                sum -= nums[left++];

            if (sum == target)
                longest = Math.max(longest, right - left + 1);
        }

        return longest == -1 ? -1 : n - longest;
    }
}
