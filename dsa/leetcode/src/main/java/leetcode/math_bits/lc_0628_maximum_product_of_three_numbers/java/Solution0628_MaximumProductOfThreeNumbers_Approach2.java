package leetcode.math_bits.lc_0628_maximum_product_of_three_numbers.java;

// Problem: Maximum Product of Three Numbers
// Approach 2/2: Clean ✅ | Simple ✨ | Beats 💯% | 2-Liner 📝| Easy to Understand 💡 
// Source: https://leetcode.com/problems/maximum-product-of-three-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #628 - Maximum Product of Three Numbers (Easy)
 *
 * You are given an integer array nums.
 *
 * Find three numbers whose product is maximum and return the maximum product.
 *
 * Example 1:
 *
 * Input: nums = [1,2,-3]
 *
 * Output: -6
 *
 * Explanation:
 *
 * The only three numbers are 1, 2, and -3, so the maximum product is 1 * 2 * -3 = -6.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 24
 *
 * Explanation:
 *
 * The largest product comes from the three greatest numbers: 2 * 3 * 4 = 24.
 *
 * Example 3:
 *
 * Input: nums = [-1,-2,-3]
 *
 * Output: -6
 *
 * Explanation:
 *
 * The only three numbers are -1, -2, and -3, so the maximum product is (-1) * (-2) * (-3) = -6.
 *
 * Constraints:
 *
 * - 3 <= nums.length <= 10^4
 *
 * - -1000 <= nums[i] <= 1000
 */
public class Solution0628_MaximumProductOfThreeNumbers_Approach2 {
    public int maximumProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        int prod1 = nums[n-1] * nums[n-2] * nums[n-3];
        int prod2 = nums[n-1] * nums[0] * nums[1];

        return Math.max(prod1, prod2);
    }
}
