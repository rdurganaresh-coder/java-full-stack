package leetcode.binary_search.lc_1802_maximum_value_at_a_given_index_in_a_bounded_array.java;

// Problem: Maximum Value at a Given Index in a Bounded Array
// Approach 2/2: [Beats 100% 🔥] | Using Basic Maths | Java, Python, C++, JavaScript
// Source: https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1802 - Maximum Value at a Given Index in a Bounded Array (Medium)
 *
 * You are given three positive integers: n, index, and maxSum. You want to construct an array nums
 * (0-indexed) that satisfies the following conditions:
 *
 * - nums.length == n
 *
 * - nums[i] is a positive integer where 0 <= i < n.
 *
 * - abs(nums[i] - nums[i+1]) <= 1 where 0 <= i < n-1.
 *
 * - The sum of all the elements of nums does not exceed maxSum.
 *
 * - nums[index] is maximized.
 *
 * Return nums[index] of the constructed array.
 *
 * Note that abs(x) equals x if x >= 0, and -x otherwise.
 *
 * Example 1:
 *
 * Input: n = 4, index = 2,  maxSum = 6
 * Output: 2
 * Explanation: nums = [1,2,2,1] is one array that satisfies all the conditions.
 * There are no arrays that satisfy all the conditions and have nums[2] == 3, so 2 is the maximum nums[2].
 *
 * Example 2:
 *
 * Input: n = 6, index = 1,  maxSum = 10
 * Output: 3
 *
 * Constraints:
 *
 * - 1 <= n <= maxSum <= 10^9
 *
 * - 0 <= index < n
 */
public class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2 {
    public int maxValue(int n, int index, int maxSum) {
        int l = 0, r = maxSum, result = 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (isValid(n, index, maxSum, mid)) {
                l = mid + 1;
                result = mid;
            } else {
                r = mid - 1;
            }
        }
        return result;
    }

    static boolean isValid(int n, int index, int maxSum, int mid) {
        long left = 0, right = 0;

        if (mid > index) {
            long first = mid - index;
            long last = mid - 1;
            left = (first + last) * index / 2;
        } else {
            long ones = index - (mid - 1);
            left = (long)mid * (mid - 1) / 2 + ones;
        }

        int rightCount = n - index - 1;
        if (mid > rightCount) {
            long first = mid - 1;
            long last = mid - rightCount;
            right = (first + last) * rightCount / 2;
        } else {
            long ones = rightCount - (mid - 1);
            right = (long)mid * (mid - 1) / 2 + ones;
        }

        return left + mid + right <= maxSum;
    }
}
