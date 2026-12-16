package leetcode.math_bits.lc_2447_number_of_subarrays_with_gcd_equal_to_k.java;

// Problem: Number of Subarrays With GCD Equal to K
// Approach 1/3: 2447
// Source: https://leetcode.com/problems/number-of-subarrays-with-gcd-equal-to-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2447 - Number of Subarrays With GCD Equal to K (Medium)
 *
 * Given an integer array nums and an integer k, return the number of subarrays of nums where the greatest
 * common divisor of the subarray's elements is k.
 *
 * A subarray is a contiguous non-empty sequence of elements within an array.
 *
 * The greatest common divisor of an array is the largest integer that evenly divides all the array elements.
 *
 * Example 1:
 *
 * Input: nums = [9,3,1,2,6,3], k = 3
 * Output: 4
 * Explanation: The subarrays of nums where 3 is the greatest common divisor of all the subarray's elements are:
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 * - [9,3,1,2,6,3]
 *
 * Example 2:
 *
 * Input: nums = [4], k = 7
 * Output: 0
 * Explanation: There are no subarrays of nums where 7 is the greatest common divisor of all the subarray's
 * elements.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 1000
 *
 * - 1 <= nums[i], k <= 10^9
 */
public class Solution2447_NumberOfSubarraysWithGcdEqualToK_Approach1 {
    public int subarrayGCD(int[] arr, int k) {
        int count = 0;
        for (int sp = 0; sp < arr.length; sp++) {
            int ans = 0;
            for (int ep = sp; ep < arr.length; ep++) {
                ans = gcd(ans, arr[ep]);
                if (ans < k) {
                    break;
                }
                if (ans == k) {
                    count++;
                }
            }
        }
        return count;
    }

    int gcd(int a, int b) {
        if (a == 0) {
            return b;
        }
        int temp = gcd(b % a, a);
        return temp;
    }
}
