package leetcode.dp.lc_1749_maximum_absolute_sum_of_any_subarray.java;

// Problem: Maximum Absolute Sum of Any Subarray
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1749 - Maximum Absolute Sum of Any Subarray (Medium)
 *
 * You are given an integer array nums. The absolute sum of a subarray [nums_l, nums_l+1, ..., nums_r-1,
 * nums_r] is abs(nums_l + nums_l+1 + ... + nums_r-1 + nums_r).
 *
 * Return the maximum absolute sum of any (possibly empty) subarray of nums.
 *
 * Note that abs(x) is defined as follows:
 *
 * - If x is a negative integer, then abs(x) = -x.
 *
 * - If x is a non-negative integer, then abs(x) = x.
 *
 * Example 1:
 *
 * Input: nums = [1,-3,2,3,-4]
 * Output: 5
 * Explanation: The subarray [2,3] has absolute sum = abs(2+3) = abs(5) = 5.
 *
 * Example 2:
 *
 * Input: nums = [2,-5,1,-4,3,-2]
 * Output: 8
 * Explanation: The subarray [-5,1,-4] has absolute sum = abs(-5+1-4) = abs(-8) = 8.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^4 <= nums[i] <= 10^4
 */
public class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach1 {

    public int maxAbsoluteSum(int[] nums) {
        int minPrefixSum = Integer.MAX_VALUE, maxPrefixSum = Integer.MIN_VALUE;
        int prefixSum = 0, maxAbsSum = 0;

        for (int i = 0; i < nums.length; i++) {
            // Prefix sum from index 0 to i
            prefixSum += nums[i];

            // Minimum & Maximum prefix sum we have seen so far
            minPrefixSum = Math.min(minPrefixSum, prefixSum);
            maxPrefixSum = Math.max(maxPrefixSum, prefixSum);

            if (prefixSum >= 0) {
                // If the prefixSum is positive, we will get the difference between prefixSum &
                // minPrefixSum
                maxAbsSum = Math.max(
                    maxAbsSum,
                    Math.max(prefixSum, prefixSum - minPrefixSum)
                );
            } else if (prefixSum <= 0) {
                // If the prefixSum is negative, we will get the absolute difference between
                // prefixSum & maxPrefixSum
                maxAbsSum = Math.max(
                    maxAbsSum,
                    Math.max(
                        Math.abs(prefixSum),
                        Math.abs(prefixSum - maxPrefixSum)
                    )
                );
            }
        }

        return maxAbsSum;
    }
}
