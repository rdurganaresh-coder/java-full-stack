package leetcode.dp.lc_0152_maximum_product_subarray.java;

// Problem: Maximum Product Subarray
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/maximum-product-subarray/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #152 - Maximum Product Subarray (Medium)
 *
 * Given an integer array nums, find a subarray that has the largest product, and return the product.
 *
 * The test cases are generated so that the answer will fit in a 32-bit integer.
 *
 * Note that the product of an array with a single element is the value of that element.
 *
 * Example 1:
 *
 * Input: nums = [2,3,-2,4]
 * Output: 6
 * Explanation: [2,3] has the largest product 6.
 *
 * Example 2:
 *
 * Input: nums = [-2,0,-1]
 * Output: 0
 * Explanation: The result cannot be 2, because [-2,-1] is not a subarray.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 2 * 10^4
 *
 * - -10 <= nums[i] <= 10
 *
 * - The product of any subarray of nums is guaranteed to fit in a 32-bit integer.
 */
public class Solution0152_MaximumProductSubarray_Approach2 {

    public int maxProduct(int[] nums) {
        if (nums.length == 1) return nums[0];

        int res = nums[0];
        int max = 1;
        int min = 1;

        for (int n : nums) {
            int tmp = max * n;
            max = Math.max(n, Math.max(tmp, min * n));
            min = Math.min(n, Math.min(tmp, min * n));
            res = Math.max(res, max);
        }
        return res;
    }
}
