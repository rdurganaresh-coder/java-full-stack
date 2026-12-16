package leetcode.arrays.lc_1800_maximum_ascending_subarray_sum.java;

// Problem: Maximum Ascending Subarray Sum
// Approach 3/3: 3 line Solution | Explained | Example Walk-through | 100% BEATS
// Source: https://leetcode.com/problems/maximum-ascending-subarray-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1800 - Maximum Ascending Subarray Sum (Easy)
 *
 * Given an array of positive integers nums, return the maximum possible sum of an strictly increasing
 * subarray in nums.
 *
 * A subarray is defined as a contiguous sequence of numbers in an array.
 *
 * Example 1:
 *
 * Input: nums = [10,20,30,5,10,50]
 * Output: 65
 * Explanation: [5,10,50] is the ascending subarray with the maximum sum of 65.
 *
 * Example 2:
 *
 * Input: nums = [10,20,30,40,50]
 * Output: 150
 * Explanation: [10,20,30,40,50] is the ascending subarray with the maximum sum of 150.
 *
 * Example 3:
 *
 * Input: nums = [12,17,15,13,10,11,12]
 * Output: 33
 * Explanation: [10,11,12] is the ascending subarray with the maximum sum of 33.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 100
 */
public class Solution1800_MaximumAscendingSubarraySum_Approach3 {
    public int maxAscendingSum(int[] nums) {
        int curr = nums[0], ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            curr = nums[i] > nums[i - 1] ? curr + nums[i] : nums[i];
            ans = Math.max(ans, curr);
        }
        return ans;
    }
}
