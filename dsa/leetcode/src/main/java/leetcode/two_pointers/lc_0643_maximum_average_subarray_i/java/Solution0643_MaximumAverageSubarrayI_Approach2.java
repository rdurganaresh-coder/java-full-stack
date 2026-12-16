package leetcode.two_pointers.lc_0643_maximum_average_subarray_i.java;

// Problem: Maximum Average Subarray I
// Approach 2/3: Sliding Window || 🔍 Best Approach with O(n) || Java
// Source: https://leetcode.com/problems/maximum-average-subarray-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #643 - Maximum Average Subarray I (Easy)
 *
 * You are given an integer array nums consisting of n elements, and an integer k.
 *
 * Find a contiguous subarray whose length is equal to k that has the maximum average value and return this
 * value. Any answer with a calculation error less than 10^-5 will be accepted.
 *
 * Example 1:
 *
 * Input: nums = [1,12,-5,-6,50,3], k = 4
 * Output: 12.75000
 * Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
 *
 * Example 2:
 *
 * Input: nums = [5], k = 1
 * Output: 5.00000
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= k <= n <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 */
public class Solution0643_MaximumAverageSubarrayI_Approach2 {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;

        // Compute initial window sum
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        double maxSum = sum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {
            sum = sum - nums[i - k] + nums[i]; // Remove leftmost, add rightmost
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum / k; // Return the maximum average
    }
}
