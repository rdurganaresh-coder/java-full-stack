package leetcode.math_bits.lc_1330_reverse_subarray_to_maximize_array_value.java;

// Problem: Reverse Subarray To Maximize Array Value
// Approach 1/3: Java 9 Lines of Code | TC: O(n) SC: O(1) | Prefix, Suffix, Middle 2*(maxMin - minMax) | Py C++ JS Kt
// Source: https://leetcode.com/problems/reverse-subarray-to-maximize-array-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1330 - Reverse Subarray To Maximize Array Value (Hard)
 *
 * You are given an integer array nums. The value of this array is defined as the sum of |nums[i] - nums[i +
 * 1]| for all 0 <= i < nums.length - 1.
 *
 * You are allowed to select any subarray of the given array and reverse it. You can perform this operation
 * only once.
 *
 * Find maximum possible value of the final array.
 *
 * Example 1:
 *
 * Input: nums = [2,3,1,5,4]
 * Output: 10
 * Explanation: By reversing the subarray [3,1,5] the array becomes [2,5,1,3,4] whose value is 10.
 *
 * Example 2:
 *
 * Input: nums = [2,4,9,24,2,1,10]
 * Output: 68
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 3 * 10^4
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * - The answer is guaranteed to fit in a 32-bit integer.
 */
public class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach1 {
    public int maxValueAfterReverse(int[] nums) {
        int valWithoutReverse = 0, improvementByReversing = 0, secondMin = Integer.MAX_VALUE, secondMax = Integer.MIN_VALUE, n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            int currDiff = Math.abs(nums[i] - nums[i + 1]);
            valWithoutReverse += currDiff;
            improvementByReversing = Math.max(improvementByReversing, Math.abs(nums[i + 1] - nums[0]) - currDiff); // Reverse nums[0] to nums[i]
            improvementByReversing = Math.max(improvementByReversing, Math.abs(nums[i] - nums[n - 1]) - currDiff); // Reverse nums[i+1] to nums[n-1]
            secondMin = Math.min(secondMin, Math.max(nums[i], nums[i + 1])); // Keep track of the second min
            secondMax = Math.max(secondMax, Math.min(nums[i], nums[i + 1])); // Keep track of the second max
        } // The last possible improvementByReversing is reversing [secondMin...secondMax] in: ... firstMin [secondMin ... secondMax] firstMax ...
        return valWithoutReverse + Math.max(improvementByReversing, 2 * (secondMax - secondMin)); // 2*(secondMax-secondMin) could be achieved by reversing [secondMin...secondMax]
    }
}
