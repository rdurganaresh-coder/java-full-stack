package leetcode.two_pointers.lc_3411_maximum_subarray_with_equal_products.java;

// Problem: Maximum Subarray With Equal Products
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-subarray-with-equal-products/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3411 - Maximum Subarray With Equal Products (Easy)
 *
 * You are given an array of positive integers nums.
 *
 * An array arr is called product equivalent if prod(arr) == lcm(arr) * gcd(arr), where:
 *
 * - prod(arr) is the product of all elements of arr.
 *
 * - gcd(arr) is the GCD of all elements of arr.
 *
 * - lcm(arr) is the LCM of all elements of arr.
 *
 * Return the length of the longest product equivalent subarray of nums.
 *
 * Example 1:
 *
 * Input: nums = [1,2,1,2,1,1,1]
 *
 * Output: 5
 *
 * Explanation:
 *
 * The longest product equivalent subarray is [1, 2, 1, 1, 1], where prod([1, 2, 1, 1, 1]) = 2, gcd([1, 2,
 * 1, 1, 1]) = 1, and lcm([1, 2, 1, 1, 1]) = 2.
 *
 * Example 2:
 *
 * Input: nums = [2,3,4,5,6]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The longest product equivalent subarray is [3, 4, 5].
 *
 * Example 3:
 *
 * Input: nums = [1,2,3,1,4,5,1]
 *
 * Output: 5
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 10
 */
public class Solution3411_MaximumSubarrayWithEqualProducts_Approach2 {

    public int maxLength(int[] nums) {
        int res = 2;
        int prodVal = 1;
        int n = nums.length;
        int start = 0,
            end = 0;

        while (end < n) {
            while (gcd(prodVal, nums[end]) > 1) {
                prodVal /= nums[start];
                start++;
            }
            prodVal *= nums[end];
            res = Math.max(res, end - start + 1);
            end++;
        }
        return res;
    }

    private int gcd(int num1, int num2) {
        while (num2 != 0) {
            int temp = num1;
            num1 = num2;
            num2 = temp % num2;
        }
        return num1;
    }
}
