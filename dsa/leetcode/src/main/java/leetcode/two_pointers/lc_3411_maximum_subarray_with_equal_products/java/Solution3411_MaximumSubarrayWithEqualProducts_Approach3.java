package leetcode.two_pointers.lc_3411_maximum_subarray_with_equal_products.java;

// Problem: Maximum Subarray With Equal Products
// Approach 3/3: ✅ Two Can Share a Prime, Three Can't | Proof | One Pass | O(nlogv)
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
public class Solution3411_MaximumSubarrayWithEqualProducts_Approach3 {
    public int maxLength(int[] nums) {
        int best = 2, left = 0, product = 1;
        for (int right = 0; right < nums.length; right++) {
            int x = nums[right];
            while (gcd(product, x) > 1)
                product /= nums[left++];
            product *= x;
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
