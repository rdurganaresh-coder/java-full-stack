package leetcode.math_bits.lc_3591_check_if_any_element_has_prime_frequency.java;

// Problem: Check if Any Element Has Prime Frequency
// Approach 1/3: [Java/C++/Python] Easy and Concise (2,3,5,7)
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
public class Solution3591_CheckIfAnyElementHasPrimeFrequency_Approach1 {
    public boolean checkPrimeFrequency(int[] nums) {
            Map<Integer, Integer> counts = new HashMap<>();
            for (int num : nums) {
                counts.put(num, counts.getOrDefault(num, 0) + 1);
            }
    
            for (int count : counts.values()) {
                if (count == 2 || count == 3 || count == 5 || count == 7) {
                    return true;
                }
                if (count == 1 || count % 2 == 0 || count % 3 == 0 || count % 5 == 0 || count % 7 == 0) {
                    continue;
                }
                return true;
            }
            return false;
        }
}
