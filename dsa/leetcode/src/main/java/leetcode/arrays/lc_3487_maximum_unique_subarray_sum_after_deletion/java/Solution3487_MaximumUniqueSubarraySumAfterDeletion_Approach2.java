package leetcode.arrays.lc_3487_maximum_unique_subarray_sum_after_deletion.java;

// Problem: Maximum Unique Subarray Sum After Deletion
// Approach 2/3: Visual Explanation || Easy 100% || Proof of Greedy Approach
// Source: https://leetcode.com/problems/maximum-unique-subarray-sum-after-deletion/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3487 - Maximum Unique Subarray Sum After Deletion (Easy)
 *
 * You are given an integer array nums.
 *
 * You are allowed to delete any number of elements from nums without making it empty. After performing the
 * deletions, select a subarray of nums such that:
 *
 * - All elements in the subarray are unique.
 *
 * - The sum of the elements in the subarray is maximized.
 *
 * Return the maximum sum of such a subarray.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5]
 *
 * Output: 15
 *
 * Explanation:
 *
 * Select the entire array without deleting any element to obtain the maximum sum.
 *
 * Example 2:
 *
 * Input: nums = [1,1,0,1,1]
 *
 * Output: 1
 *
 * Explanation:
 *
 * Delete the element nums[0] == 1, nums[1] == 1, nums[2] == 0, and nums[3] == 1. Select the entire array
 * [1] to obtain the maximum sum.
 *
 * Example 3:
 *
 * Input: nums = [1,2,-1,-2,1,0,-1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * Delete the elements nums[2] == -1 and nums[3] == -2, and select the subarray [2, 1] from [1, 2, 1, 0, -1]
 * to obtain the maximum sum.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - -100 <= nums[i] <= 100
 */
public class Solution3487_MaximumUniqueSubarraySumAfterDeletion_Approach2 {
    public int maxSum(int[] nums) {
        // Check if all elements are negative
        boolean allNegative = true;
        int maxValue = Integer.MIN_VALUE;
        for (int n : nums) {
            if (n >= 0) {
                allNegative = false;
            }
            if (n > maxValue) {
                maxValue = n;
            }
        }
        if (allNegative)
            return maxValue;

        // Use a set to remove duplicates
        Set<Integer> unique = new HashSet<>();
        for (int n : nums) {
            unique.add(n);
        }

        // Sum all positive numbers from the set
        int sum = 0;
        for (int val : unique) {
            if (val > 0) {
                sum += val;
            }
        }

        return sum;
    }
}
