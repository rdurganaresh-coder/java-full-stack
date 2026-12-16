package leetcode.math_bits.lc_2507_smallest_value_after_replacing_with_sum_of_prime_factors.java;

// Problem: Smallest Value After Replacing With Sum of Prime Factors
// Approach 1/1: Smallest Value After Prime Factor Sum (2507Q)
// Source: https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2507 - Smallest Value After Replacing With Sum of Prime Factors (Medium)
 *
 * You are given a positive integer n.
 *
 * Continuously replace n with the sum of its prime factors.
 *
 * - Note that if a prime factor divides n multiple times, it should be included in the sum as many times as
 * it divides n.
 *
 * Return the smallest value n will take on.
 *
 * Example 1:
 *
 * Input: n = 15
 * Output: 5
 * Explanation: Initially, n = 15.
 * 15 = 3 * 5, so replace n with 3 + 5 = 8.
 * 8 = 2 * 2 * 2, so replace n with 2 + 2 + 2 = 6.
 * 6 = 2 * 3, so replace n with 2 + 3 = 5.
 * 5 is the smallest value n will take on.
 *
 * Example 2:
 *
 * Input: n = 3
 * Output: 3
 * Explanation: Initially, n = 3.
 * 3 is the smallest value n will take on.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 */
public class Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors {
    public int smallestValue(int n) {
        while (true) {
            int original = n, sum = 0, temp = n;
            for (int i = 2; i * i <= temp; i++) {
                while (temp % i == 0) {
                    sum += i;
                    temp /= i;
                }
            }
            if (temp > 1) sum += temp;
            if (sum == original) return sum;
            n = sum;
        }
    }
}
