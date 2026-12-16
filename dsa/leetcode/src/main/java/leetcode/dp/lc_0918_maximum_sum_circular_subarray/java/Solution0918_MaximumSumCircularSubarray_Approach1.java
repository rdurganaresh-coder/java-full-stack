package leetcode.dp.lc_0918_maximum_sum_circular_subarray.java;

// Problem: Maximum Sum Circular Subarray
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-sum-circular-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #918 - Maximum Sum Circular Subarray (Medium)
 *
 * Given a circular integer array nums of length n, return the maximum possible sum of a non-empty subarray
 * of nums.
 *
 * A circular array means the end of the array connects to the beginning of the array. Formally, the next
 * element of nums[i] is nums[(i + 1) % n] and the previous element of nums[i] is nums[(i - 1 + n) % n].
 *
 * A subarray may only include each element of the fixed buffer nums at most once. Formally, for a subarray
 * nums[i], nums[i + 1], ..., nums[j], there does not exist i <= k1, k2 <= j with k1 % n == k2 % n.
 *
 * Example 1:
 *
 * Input: nums = [1,-2,3,-2]
 * Output: 3
 * Explanation: Subarray [3] has maximum sum 3.
 *
 * Example 2:
 *
 * Input: nums = [5,-3,5]
 * Output: 10
 * Explanation: Subarray [5,5] has maximum sum 5 + 5 = 10.
 *
 * Example 3:
 *
 * Input: nums = [-3,-2,-3]
 * Output: -2
 * Explanation: Subarray [-2] has maximum sum -2.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 3 * 10^4
 *
 * - -3 * 10^4 <= nums[i] <= 3 * 10^4
 */
public class Solution0918_MaximumSumCircularSubarray_Approach1 {
    // This is the solution to Maximum Subarray, which is the maximum "normal sum"
    // The algorithm is known as Kadane's algorithm
    public int maxSubArray(int[] nums) {
        int currMax = nums[0];
        int maxSum = nums[0];
    
        for (int i = 1; i < nums.length; i++) {
            int num = nums[i];
            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);
        }
        
        return maxSum;
    }
}
