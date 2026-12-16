package leetcode.dp.lc_3519_count_numbers_with_non_decreasing_digits.java;

// Problem: Count Numbers with Non-Decreasing Digits
// Approach 3/3: Digit DP Solution
// Source: https://leetcode.com/problems/count-numbers-with-non-decreasing-digits/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3519 - Count Numbers with Non-Decreasing Digits (Hard)
 *
 * You are given two integers, l and r, represented as strings, and an integer b. Return the count of
 * integers in the inclusive range [l, r] whose digits are in non-decreasing order when represented in base
 * b.
 *
 * An integer is considered to have non-decreasing digits if, when read from left to right (from the most
 * significant digit to the least significant digit), each digit is greater than or equal to the previous
 * one.
 *
 * Since the answer may be too large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: l = "23", r = "28", b = 8
 *
 * Output: 3
 *
 * Explanation:
 *
 * - The numbers from 23 to 28 in base 8 are: 27, 30, 31, 32, 33, and 34.
 *
 * - Out of these, 27, 33, and 34 have non-decreasing digits. Hence, the output is 3.
 *
 * Example 2:
 *
 * Input: l = "2", r = "7", b = 2
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The numbers from 2 to 7 in base 2 are: 10, 11, 100, 101, 110, and 111.
 *
 * - Out of these, 11 and 111 have non-decreasing digits. Hence, the output is 2.
 *
 * Constraints:
 *
 * - 1 <= l.length <= r.length <= 100
 *
 * - 2 <= b <= 10
 *
 * - l and r consist only of digits.
 *
 * - The value represented by l is less than or equal to the value represented by r.
 *
 * - l and r do not contain leading zeros.
 */
public class Solution3519_CountNumbersWithNonDecreasingDigits_Approach3 {
    private long[][][][] dp; // DP array: dp[pos][leading][tight][previous]
    private final long mod = 1_000_000_007; // Modulo for results
    private String number; // Current number in base 'b'
    private int b; // Base 'b'

    /**
     * Count numbers with non-decreasing digits in the range [l, r] in base 'b'.
     */
    public int countNumbers(String l, String r, int b) {
        this.b = b;
        l = decrement(l); // Decrement l to handle inclusive range
        String lb = toBase(l, b);
        String rb = toBase(r, b);

        long high = counter(rb); // Count numbers <= r
        long low = counter(lb); // Count numbers < l

        return (int) ((high - low + mod) % mod); // Return result modulo 10^9 + 7
    }

    /**
     * Count valid non-decreasing numbers <= n in base 'b'.
     */
    private long counter(String n) {
        this.number = n;
        int len = n.length();
        dp = new long[len + 1][2][2][b]; // Initialize DP table

        // Initialize DP array to -1 (unvisited)
        for (int i = 0; i <= len; i++)
            for (int j = 0; j < 2; j++)
                for (int k = 0; k < 2; k++)
                    for (int p = 0; p < b; p++)
                        dp[i][j][k][p] = -1;

        return helper(0, 1, 1, 0); // Start DP from position 0
    }

    /**
     * Recursive function to count valid numbers from position 'pos'.
     */
    private long helper(int pos, int leading, int tight, int prev) {
        if (pos == number.length()) return 1; // Base case: reached end
        if (dp[pos][leading][tight][prev] != -1) return dp[pos][leading][tight][prev]; // Memoization

        int limit = tight == 1 ? number.charAt(pos) - '0' : b - 1; // Determine limit for current digit
        long count = 0;

        for (int digit = 0; digit <= limit; digit++) {
            int newLeading = (leading == 1 && digit == 0) ? 1 : 0;
            int newTight = (tight == 1 && digit == limit) ? 1 : 0;

            if (newLeading == 1 || digit >= prev) { // Non-decreasing check
                int newPrev = (newLeading == 1) ? 0 : digit;
                count = (count + helper(pos + 1, newLeading, newTight, newPrev)) % mod; // Recursion
            }
        }

        return dp[pos][leading][tight][prev] = count; // Memoize result
    }

    /**
     * Decrement a number string by 1.
     */
    public String decrement(String num) {
        if (num.equals("0")) return "0"; // Handle '0' case

        StringBuilder sb = new StringBuilder(num);
        int i = sb.length() - 1;

        while (i >= 0) {
            char c = sb.charAt(i);
            if (c > '0') {
                sb.setCharAt(i, (char)(c - 1)); // Decrement current digit
                break;
            } else {
                sb.setCharAt(i, '9'); // Borrow from previous digit
                i--;
            }
        }

        int start = 0;
        while (start < sb.length() - 1 && sb.charAt(start) == '0') {
            start++; // Remove leading zeros
        }
        return sb.substring(start); // Return result
    }

    /**
     * Convert decimal number string to base 'b'.
     */
    public String toBase(String decimalStr, int base) {
        java.math.BigInteger num = new java.math.BigInteger(decimalStr);
        return num.toString(base); // Convert to base 'b'
    }
}
