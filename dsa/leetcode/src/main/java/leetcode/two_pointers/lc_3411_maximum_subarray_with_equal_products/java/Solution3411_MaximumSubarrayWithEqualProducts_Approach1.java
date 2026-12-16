package leetcode.two_pointers.lc_3411_maximum_subarray_with_equal_products.java;

// Problem: Maximum Subarray With Equal Products
// Approach 1/3: Official Editorial #1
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
public class Solution3411_MaximumSubarrayWithEqualProducts_Approach1 {

    public int maxLength(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            long prodVal = nums[i];
            long gcdVal = nums[i];
            long lcmVal = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                prodVal = prodVal * nums[j];
                gcdVal = gcd(gcdVal, nums[j]);
                lcmVal = (lcmVal * nums[j]) / gcd(lcmVal, nums[j]);
                if (prodVal > gcdVal * lcmVal) {
                    break;
                }
                if (prodVal == gcdVal * lcmVal) {
                    res = Math.max(res, j - i + 1);
                }
            }
        }
        return res;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
