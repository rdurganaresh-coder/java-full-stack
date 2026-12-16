package leetcode.binary_search.lc_1802_maximum_value_at_a_given_index_in_a_bounded_array.java;

// Problem: Maximum Value at a Given Index in a Bounded Array
// Approach 1/2: Official Editorial #1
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
public class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1 {
    private long getSum(int index, int value, int n) {
        long count = 0;
        
        // On index's left:
        // If value > index, there are index + 1 numbers in the arithmetic sequence:
        // [value - index, ..., value - 1, value].
        // Otherwise, there are value numbers in the arithmetic sequence:
        // [1, 2, ..., value - 1, value], plus a sequence of length (index - value + 1) of 1s. 
        if (value > index) {
            count += (long)(value + value - index) * (index + 1) / 2;
        } else {
            count += (long)(value + 1) * value / 2 + index - value + 1;
        };
        // On index's right:
        // If value >= n - index, there are n - index numbers in the arithmetic sequence:
        // [value, value - 1, ..., value - n + 1 + index].
        // Otherwise, there are value numbers in the arithmetic sequence:
        // [value, value - 1, ..., 1], plus a sequence of length (n - index - value) of 1s. 
        if (value >= n - index) {
            count += (long)(value + value - n + 1 + index) * (n - index) / 2;
        } else {
            count += (long)(value + 1) * value / 2 + n - index - value;
        }   
        
        return count - value;
        
    }
    public int maxValue(int n, int index, int maxSum) {
        int left = 1, right = maxSum;
        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (getSum(index, mid, n) <= maxSum) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        
        return left;
    }
}
