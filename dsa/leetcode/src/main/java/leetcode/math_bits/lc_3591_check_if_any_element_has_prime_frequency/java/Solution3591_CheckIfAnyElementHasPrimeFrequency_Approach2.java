package leetcode.math_bits.lc_3591_check_if_any_element_has_prime_frequency.java;

// Problem: Check if Any Element Has Prime Frequency
// Approach 2/3: 0ms | beats 100% users | Easy, Simple & Elegant
// Source: https://leetcode.com/problems/check-if-any-element-has-prime-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3591 - Check if Any Element Has Prime Frequency (Easy)
 *
 * You are given an integer array nums.
 *
 * Return true if the frequency of any element of the array is prime, otherwise, return false.
 *
 * The frequency of an element x is the number of times it occurs in the array.
 *
 * A prime number is a natural number greater than 1 with only two factors, 1 and itself.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,4]
 *
 * Output: true
 *
 * Explanation:
 *
 * 4 has a frequency of two, which is a prime number.
 *
 * Example 2:
 *
 * Input: nums = [1,2,3,4,5]
 *
 * Output: false
 *
 * Explanation:
 *
 * All elements have a frequency of one.
 *
 * Example 3:
 *
 * Input: nums = [2,2,2,4,4]
 *
 * Output: true
 *
 * Explanation:
 *
 * Both 2 and 4 have a prime frequency.
 *
 * Constraints:
 *
 * - 1 <= nums.length <= 100
 *
 * - 0 <= nums[i] <= 100
 */
public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach2 {
    private boolean checkPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public boolean checkPrimeFrequency(int[] nums) {
        int[] storage = new int[101];
        for (int num : nums) {
            storage[num]++;
        }
        for (int freq : storage) {
            if (checkPrime(freq)) return true;
        }
        return false;
    }
}
