package leetcode.math_bits.lc_1922_count_good_numbers.java;

// Problem: Count Good Numbers
// Approach 2/3: 🔥🌀 NARUTO VIDEO 🔥🌀 - STEP BY STEP SIMPLE EASIEST EXPLANATION🧠
// Source: https://leetcode.com/problems/count-good-numbers/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1922 - Count Good Numbers (Medium)
 *
 * A digit string is good if the digits (0-indexed) at even indices are even and the digits at odd indices
 * are prime (2, 3, 5, or 7).
 *
 * - For example, "2582" is good because the digits (2 and 8) at even positions are even and the digits (5
 * and 2) at odd positions are prime. However, "3245" is not good because 3 is at an even index but is not
 * even.
 *
 * Given an integer n, return the total number of good digit strings of length n. Since the answer may be
 * large, return it modulo 10^9 + 7.
 *
 * A digit string is a string consisting of digits 0 through 9 that may contain leading zeros.
 *
 * Example 1:
 *
 * Input: n = 1
 * Output: 5
 * Explanation: The good numbers of length 1 are "0", "2", "4", "6", "8".
 *
 * Example 2:
 *
 * Input: n = 4
 * Output: 400
 *
 * Example 3:
 *
 * Input: n = 50
 * Output: 564908303
 *
 * Constraints:
 *
 * - 1 <= n <= 10^15
 */
public class Solution1922_CountGoodNumbers_Approach2 {
    static final int MOD = 1000000007;

    public int countGoodNumbers(long chakraLength) {
        long evenPositions = (chakraLength + 1) / 2; // like left side of scroll
        long oddPositions = chakraLength / 2;        // right side of scroll
        long evenWays = fastPower(5, evenPositions); // 5 even digits
        long oddWays = fastPower(4, oddPositions);   // 4 prime digits

        return (int)((evenWays * oddWays) % MOD);
    }

    // Chakra Power Boost: Fast Exponentiation
    long fastPower(long base, long power) {
        long result = 1;
        base %= MOD;

        while (power > 0) {
            if (power % 2 == 1) {
                result = (result * base) % MOD; // apply current jutsu
            }
            base = (base * base) % MOD; // double chakra burst
            power /= 2; // halve the turns
        }
        return result;
    }
}
