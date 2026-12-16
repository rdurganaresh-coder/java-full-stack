package leetcode.math_bits.lc_1330_reverse_subarray_to_maximize_array_value.java;

// Problem: Reverse Subarray To Maximize Array Value
// Approach 3/3: my coding journey day 1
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
public class Solution1330_ReverseSubarrayToMaximizeArrayValue_Approach3 {
    public int maxValueAfterReverse(int[] nums) {
        int n = nums.length;
        int total = 0;
        int mn = Integer.MAX_VALUE, mx = Integer.MIN_VALUE;
        for (int i = 0; i + 1 < n; ++i) {
            int a = nums[i], b = nums[i + 1];
            total += Math.abs(a - b);
            mn = Math.min(mn, Math.max(a, b));
            mx = Math.max(mx, Math.min(a, b));
        }
        int diff = Math.max(0, (mx - mn) * 2);
        for (int i = 0; i + 1 < n; ++i) {
            int a = nums[i], b = nums[i + 1];
            int head = -Math.abs(a - b) + Math.abs(nums[0] - b);
            int tail = -Math.abs(a - b) + Math.abs(nums[n - 1] - a);
            diff = Math.max(diff, Math.max(head, tail));
        }
        return total + diff;
    }
}
