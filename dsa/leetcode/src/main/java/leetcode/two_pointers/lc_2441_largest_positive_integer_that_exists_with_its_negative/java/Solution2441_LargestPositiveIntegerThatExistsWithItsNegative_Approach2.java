package leetcode.two_pointers.lc_2441_largest_positive_integer_that_exists_with_its_negative.java;

// Problem: Largest Positive Integer That Exists With Its Negative
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/largest-positive-integer-that-exists-with-its-negative/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2441 - Largest Positive Integer That Exists With Its Negative (Easy)
 *
 * Given an integer array nums that does not contain any zeros, find the largest positive integer k such
 * that -k also exists in the array.
 *
 * Return the positive integer k. If there is no such integer, return -1.
 *
 * Example 1:
 *
 * Input: nums = [-1,2,-3,3]
 * Output: 3
 * Explanation: 3 is the only valid k we can find in the array.
 *
 * Example 2:
 *
 * Input: nums = [-1,10,6,7,-7,1]
 * Output: 7
 * Explanation: Both 1 and 7 have their corresponding negative values in the array. 7 has a larger value.
 *
 * Example 3:
 *
 * Input: nums = [-10,8,6,7,-2,-3]
 * Output: -1
 * Explanation: There is no a single valid k, we return -1.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - -1000 <= nums[i] <= 1000
 *
 * - nums[i] != 0
 */
public class Solution2441_LargestPositiveIntegerThatExistsWithItsNegative_Approach2 {
    public int findMaxK(int[] nums) {
        // Sort the input array in ascending order
        Arrays.sort(nums);

        int lo = 0;
        int hi = nums.length - 1;
        while (lo < hi) {
            
            // If the negation of the element at lo is equal to the element at hi
            if (-nums[lo] == nums[hi]) {
                return nums[hi];
            }

            // If the negation of element at lo is greater than element at hi
            else if (-nums[lo] > nums[hi]) { 
                ++lo;
            } 
            
            // If the negation of element at lo is smaller than element at hi
            else {
                --hi; 
            }
        }
        return -1;
    }
}
