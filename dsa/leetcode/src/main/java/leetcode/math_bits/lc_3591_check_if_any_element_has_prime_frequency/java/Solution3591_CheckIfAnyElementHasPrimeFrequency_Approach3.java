package leetcode.math_bits.lc_3591_check_if_any_element_has_prime_frequency.java;

// Problem: Check if Any Element Has Prime Frequency
// Approach 3/3: Contest Solution || Beginner Friendly || HashMap || Prime Number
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
public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach3 {
    public boolean checkPrimeFrequency(int[] nums) {
        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int val : freq.values()) {
            if (isPrime(val)) {
                return true;
            }
        }
        return false;
    }

    private boolean isPrime(int num) {
        if (num <= 1) return false;
        if (num == 2 || num == 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;

        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }
}
