package leetcode.math_bits.lc_2523_closest_prime_numbers_in_range.java;

// Problem: Closest Prime Numbers in Range
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/closest-prime-numbers-in-range/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2523 - Closest Prime Numbers in Range (Medium)
 *
 * Given two positive integers left and right, find the two integers num1 and num2 such that:
 *
 * - left <= num1 < num2 <= right .
 *
 * - Both num1 and num2 are prime numbers.
 *
 * - num2 - num1 is the minimum amongst all other pairs satisfying the above conditions.
 *
 * Return the positive integer array ans = [num1, num2]. If there are multiple pairs satisfying these
 * conditions, return the one with the smallest num1 value. If no such numbers exist, return [-1, -1].
 *
 * Example 1:
 *
 * Input: left = 10, right = 19
 * Output: [11,13]
 * Explanation: The prime numbers between 10 and 19 are 11, 13, 17, and 19.
 * The closest gap between any pair is 2, which can be achieved by [11,13] or [17,19].
 * Since 11 is smaller than 17, we return the first pair.
 *
 * Example 2:
 *
 * Input: left = 4, right = 6
 * Output: [-1,-1]
 * Explanation: There exists only one prime number in the given range, so the conditions cannot be satisfied.
 *
 * Constraints:
 *
 * - 1 <= left <= right <= 10^6
 */
public class Solution2523_ClosestPrimeNumbersInRange_Approach2 {

    public int[] closestPrimes(int left, int right) {
        // Step 1: Handle special (2, 3) case
        if (left <= 2 && right >= 3)
            return new int[] {2, 3};

        int prevPrime = -1, closestA = -1, closestB = -1;
        int minDifference = (int) 1e6;

        // Step 2: Iterate and find primes
        for (int candidate = left; candidate <= right; candidate++) {
            if (isPrime(candidate)) {
                if (prevPrime != -1) {
                    int difference = candidate - prevPrime;
                    if (difference < minDifference) {
                        minDifference = difference;
                        closestA = prevPrime;
                        closestB = candidate;
                    }
                    // Twin prime optimization
                    if (difference == 2)
                        return new int[] {prevPrime, candidate};
                }
                prevPrime = candidate;
            }
        }

        // Step 3: Return result
        return new int[] {closestA, closestB};
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;
        if (number == 2 || number == 3) return true;
        if (number % 2 == 0) return false;
        for (int divisor = 3; divisor * divisor <= number; divisor += 2) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
