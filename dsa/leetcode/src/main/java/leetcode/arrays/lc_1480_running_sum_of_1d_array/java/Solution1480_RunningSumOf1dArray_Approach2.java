package leetcode.arrays.lc_1480_running_sum_of_1d_array.java;

// Problem: Running Sum of 1d Array
// Approach 2/2: 😼 O(n) 3 Approaches from Worst to Best fully explained
// Source: https://leetcode.com/problems/running-sum-of-1d-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1480 - Running Sum of 1d Array (Easy)
 *
 * Given an array nums. We define a running sum of an array as runningSum[i] = sum(nums[0]...nums[i]).
 *
 * Return the running sum of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4]
 * Output: [1,3,6,10]
 * Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,1,1]
 * Output: [1,2,3,4,5]
 * Explanation: Running sum is obtained as follows: [1, 1+1, 1+1+1, 1+1+1+1, 1+1+1+1+1].
 *
 * Example 3:
 *
 * Input: nums = [3,1,2,10,1]
 * Output: [3,4,6,16,17]
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - -10^6 <= nums[i] <= 10^6
 */
public class Solution1480_RunningSumOf1dArray_Approach2 {
    public int[] runningSum(int[] nums) {
        // Intuition: recalculate each prefix
        int n = nums.length;
        int[] r = new int[n];

        for(int i = 0; i < n; i++) {
            for(int j = 0; j <= i; j++) {
                r[i] += nums[j];
            }
        }
        return r;
    }
}
