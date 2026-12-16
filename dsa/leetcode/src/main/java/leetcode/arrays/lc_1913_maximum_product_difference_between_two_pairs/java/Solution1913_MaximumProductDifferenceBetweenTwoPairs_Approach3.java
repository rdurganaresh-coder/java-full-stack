package leetcode.arrays.lc_1913_maximum_product_difference_between_two_pairs.java;

// Problem: Maximum Product Difference Between Two Pairs
// Approach 3/3: [C++/C#/Java/C/JavaScript/TypeScript] - O(N) Solutions || Easy to understand
// Source: https://leetcode.com/problems/maximum-product-difference-between-two-pairs/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1913 - Maximum Product Difference Between Two Pairs (Easy)
 *
 * The product difference between two pairs (a, b) and (c, d) is defined as (a * b) - (c * d).
 *
 * - For example, the product difference between (5, 6) and (2, 7) is (5 * 6) - (2 * 7) = 16.
 *
 * Given an integer array nums, choose four distinct indices w, x, y, and z such that the product difference
 * between pairs (nums[w], nums[x]) and (nums[y], nums[z]) is maximized.
 *
 * Return the maximum such product difference.
 *
 * Example 1:
 *
 * Input: nums = [5,6,2,7,4]
 * Output: 34
 * Explanation: We can choose indices 1 and 3 for the first pair (6, 7) and indices 2 and 4 for the second
 * pair (2, 4).
 * The product difference is (6 * 7) - (2 * 4) = 34.
 *
 * Example 2:
 *
 * Input: nums = [4,2,5,9,7,4,8]
 * Output: 64
 * Explanation: We can choose indices 3 and 6 for the first pair (9, 8) and indices 1 and 5 for the second
 * pair (2, 4).
 * The product difference is (9 * 8) - (2 * 4) = 64.
 *
 * Constraints:
 *
 * - 4 <= nums.length <= 10^4
 *
 * - 1 <= nums[i] <= 10^4
 */
public class Solution1913_MaximumProductDifferenceBetweenTwoPairs_Approach3 {
    public int maxProductDifference(int[] nums) {
        int max1 = 0, max2 = 0, min1 = Integer.MAX_VALUE, min2 = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max1 || nums[i] > max2) {
                max2 = Math.max(max1, max2);
                max1 = nums[i];
            }
            if (nums[i] < min1 || nums[i] < min2) {
                min2 = Math.min(min1, min2);
                min1 = nums[i];
            }
        }
        return (max1 * max2) - (min1 * min2);
    }
}
