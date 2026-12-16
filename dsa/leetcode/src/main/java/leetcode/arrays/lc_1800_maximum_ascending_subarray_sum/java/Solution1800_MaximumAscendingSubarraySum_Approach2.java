package leetcode.arrays.lc_1800_maximum_ascending_subarray_sum.java;

// Problem: Maximum Ascending Subarray Sum
// Approach 2/3: Official Editorial #2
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
public class Solution1800_MaximumAscendingSubarraySum_Approach2 {

    public int maxAscendingSum(int[] nums) {
        int maxSum = 0;
        int currentSubarraySum = nums[0];

        // Loop through the array starting from the second element
        for (int currentIdx = 1; currentIdx < nums.length; ++currentIdx) {
            if (nums[currentIdx] <= nums[currentIdx - 1]) {
                // If the current element is not greater than the previous one,
                // update maxSum
                maxSum = Math.max(maxSum, currentSubarraySum);
                // Reset the sum for the next ascending subarray
                currentSubarraySum = 0;
            }
            currentSubarraySum += nums[currentIdx];
        }

        // Final check after the loop ends to account for the last ascending
        // subarray
        return Math.max(maxSum, currentSubarraySum);
    }
}
