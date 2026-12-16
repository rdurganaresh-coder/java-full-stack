package leetcode.arrays.lc_0665_non_decreasing_array.java;

// Problem: Non-decreasing Array
// Approach 1/1: NeetCode Optimal Java
// Source: https://leetcode.com/problems/non-decreasing-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #665 - Non-decreasing Array (Medium)
 *
 * Given an array nums with n integers, your task is to check if it could become non-decreasing by modifying
 * at most one element.
 *
 * We define an array is non-decreasing if nums[i] <= nums[i + 1] holds for every i (0-based) such that (0
 * <= i <= n - 2).
 *
 * Example 1:
 *
 * Input: nums = [4,2,3]
 * Output: true
 * Explanation: You could modify the first 4 to 1 to get a non-decreasing array.
 *
 * Example 2:
 *
 * Input: nums = [4,2,1]
 * Output: false
 * Explanation: You cannot get a non-decreasing array by modifying at most one element.
 *
 * Constraints:
 *
 * - n == nums.length
 *
 * - 1 <= n <= 10^4
 *
 * - -10^5 <= nums[i] <= 10^5
 */
public class Solution0665_NonDecreasingArray {
    public boolean checkPossibility(int[] nums) {
        boolean changed = false;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] <= nums[i+1])
                continue;
            if (changed)
                return false;

            if (i == 0 || nums[i+1] >= nums[i-1])
                nums[i] = nums[i+1];
            else
                nums[i+1] = nums[i];
            
            changed = true;
        } 

        return true;
    }
}
