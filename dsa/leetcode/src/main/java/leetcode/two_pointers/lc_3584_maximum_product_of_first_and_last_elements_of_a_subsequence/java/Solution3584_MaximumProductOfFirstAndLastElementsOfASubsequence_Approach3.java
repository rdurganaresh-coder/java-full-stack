package leetcode.two_pointers.lc_3584_maximum_product_of_first_and_last_elements_of_a_subsequence.java;

// Problem: Maximum Product of First and Last Elements of a Subsequence
// Approach 3/3: EASY TWO POINTER APPROACH - BEATS 100%
// Source: https://leetcode.com/problems/maximum-product-of-first-and-last-elements-of-a-subsequence/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3584 - Maximum Product of First and Last Elements of a Subsequence (Medium)
 *
 * You are given an integer array nums and an integer m.
 *
 * Return the maximum product of the first and last elements of any subsequence of nums of size m.
 *
 * Example 1:
 *
 * Input: nums = [-1,-9,2,3,-2,-3,1], m = 1
 *
 * Output: 81
 *
 * Explanation:
 *
 * The subsequence [-9] has the largest product of the first and last elements: -9 * -9 = 81. Therefore, the
 * answer is 81.
 *
 * Example 2:
 *
 * Input: nums = [1,3,-5,5,6,-4], m = 3
 *
 * Output: 20
 *
 * Explanation:
 *
 * The subsequence [-5, 6, -4] has the largest product of the first and last elements.
 *
 * Example 3:
 *
 * Input: nums = [2,-1,2,-6,5,2,-5,7], m = 2
 *
 * Output: 35
 *
 * Explanation:
 *
 * The subsequence [5, 7] has the largest product of the first and last elements.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 10^5
 *
 * - -10^5 <= nums[i] <= 10^5
 *
 * - 1 <= m <= nums.length
 */
public class Solution3584_MaximumProductOfFirstAndLastElementsOfASubsequence_Approach3 {
    public long maximumProduct(int[] nums, int m) {
        int n = nums.length;
        int left = n - m;
        int right = n - 1;

        long minVal = Long.MAX_VALUE;
        long maxVal = Long.MIN_VALUE;
        long result = Long.MIN_VALUE;

        while (left >= 0) {
            minVal = Math.min(minVal, nums[right]);
            maxVal = Math.max(maxVal, nums[right]);

            long num = nums[left];
            long prod1 = num * minVal;
            long prod2 = num * maxVal;

            result = Math.max(result, Math.max(prod1, prod2));

            left--;
            right--;
        }

        return result;
    }
};
