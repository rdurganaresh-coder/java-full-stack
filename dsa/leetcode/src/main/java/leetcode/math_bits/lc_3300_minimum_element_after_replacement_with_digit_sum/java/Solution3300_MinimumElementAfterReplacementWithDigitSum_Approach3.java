package leetcode.math_bits.lc_3300_minimum_element_after_replacement_with_digit_sum.java;

// Problem: Minimum Element After Replacement With Digit Sum
// Approach 3/3: digit sum traversal | video solution available
// Source: https://leetcode.com/problems/minimum-element-after-replacement-with-digit-sum/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3300 - Minimum Element After Replacement With Digit Sum (Easy)
 *
 * You are given an integer array nums.
 *
 * You replace each element in nums with the sum of its digits.
 *
 * Return the minimum element in nums after all replacements.
 *
 * Example 1:
 *
 * Input: nums = [10,12,13,14]
 *
 * Output: 1
 *
 * Explanation:
 *
 * nums becomes [1, 3, 4, 5] after all replacements, with minimum element 1.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4]
 *
 * Output: 1
 *
 * Explanation:
 *
 * nums becomes [1, 2, 3, 4] after all replacements, with minimum element 1.
 *
 * Example 3:
 *
 * Input: nums = [999,19,199]
 *
 * Output: 10
 *
 * Explanation:
 *
 * nums becomes [27, 10, 19] after all replacements, with minimum element 10.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 1 <= nums[i] <= 10^4
 */
public class Solution3300_MinimumElementAfterReplacementWithDigitSum_Approach3 {
    public int minElement(int[] nums) {
        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int sum = 0;

            while(num > 0) {
                sum += (num % 10);
                num /= 10;
            }

            ans = Math.min(ans, sum);
        }

        return ans;
    }
}
