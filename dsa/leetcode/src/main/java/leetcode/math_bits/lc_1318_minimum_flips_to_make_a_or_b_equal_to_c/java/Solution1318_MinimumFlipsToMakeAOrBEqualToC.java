package leetcode.math_bits.lc_1318_minimum_flips_to_make_a_or_b_equal_to_c.java;

// Problem: Minimum Flips to Make a OR b Equal to c
// Approach 1/1: 💡Easiest & Simplest Approach |✅Beats 100%[0ms]
// Source: https://leetcode.com/problems/minimum-flips-to-make-a-or-b-equal-to-c/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1318 - Minimum Flips to Make a OR b Equal to c (Medium)
 *
 * Given 3 positives numbers a, b and c. Return the minimum flips required in some bits of a and b to make (
 * a OR b == c ). (bitwise OR operation).
 *
 * Flip operation consists of change any single bit 1 to 0 or change the bit 0 to 1 in their binary
 * representation.
 *
 * Example 1:
 *
 * Input: a = 2, b = 6, c = 5
 * Output: 3
 * Explanation: After flips a = 1 , b = 4 , c = 5 such that (a OR b == c)
 *
 * Example 2:
 *
 * Input: a = 4, b = 2, c = 7
 * Output: 1
 *
 * Example 3:
 *
 * Input: a = 1, b = 2, c = 3
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= a <= 10^9
 *
 * - 1 <= b <= 10^9
 *
 * - 1 <= c <= 10^9
 */
public class Solution1318_MinimumFlipsToMakeAOrBEqualToC {
    public int minFlips(int a, int b, int c) {
        int count = 0;
        while (a != 0 || b != 0 || c != 0) {
            int abit = a & 1;
            int bbit = b & 1;
            int cbit = c & 1;

            if (cbit == 0) {
                if (abit == 1) count++;
                if (bbit == 1) count++;
            } else {
                if (abit == 0 && bbit == 0) count++;
            }

            a >>= 1;
            b >>= 1;
            c >>= 1;
        }
        return count;
    }
}
