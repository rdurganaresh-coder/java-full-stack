package leetcode.math_bits.lc_1979_find_greatest_common_divisor_of_array.java;

// Problem: Find Greatest Common Divisor of Array
// Approach 3/3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/find-greatest-common-divisor-of-array/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1979 - Find Greatest Common Divisor of Array (Easy)
 *
 * Given an integer array nums, return the greatest common divisor of the smallest number and largest number
 * in nums.
 *
 * The greatest common divisor of two numbers is the largest positive integer that evenly divides both numbers.
 *
 * Example 1:
 *
 * Input: nums = [2,5,6,9,10]
 * Output: 2
 * Explanation:
 * The smallest number in nums is 2.
 * The largest number in nums is 10.
 * The greatest common divisor of 2 and 10 is 2.
 *
 * Example 2:
 *
 * Input: nums = [7,5,6,8,3]
 * Output: 1
 * Explanation:
 * The smallest number in nums is 3.
 * The largest number in nums is 8.
 * The greatest common divisor of 3 and 8 is 1.
 *
 * Example 3:
 *
 * Input: nums = [3,3]
 * Output: 3
 * Explanation:
 * The smallest number in nums is 3.
 * The largest number in nums is 3.
 * The greatest common divisor of 3 and 3 is 3.
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 1000
 *
 * - 1 <= nums[i] <= 1000
 */
public class Solution1979_FindGreatestCommonDivisorOfArray_Approach3 {

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public int findGCD(int[] nums) {

        int min = nums[0];
        int max = nums[0];

        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
        }

        return gcd(min, max);
    }
}
