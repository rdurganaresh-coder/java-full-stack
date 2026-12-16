package leetcode.binary_search.lc_0878_nth_magical_number.java;

// Problem: Nth Magical Number
// Approach 1/2:  Beats 100% 🔥. Efficient Binary Search for Finding the Nth Magical Number 💡🎯
// Source: https://leetcode.com/problems/nth-magical-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #878 - Nth Magical Number (Hard)
 *
 * A positive integer is magical if it is divisible by either a or b.
 *
 * Given the three integers n, a, and b, return the n^th magical number. Since the answer may be very large,
 * return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 1, a = 2, b = 3
 * Output: 2
 *
 * Example 2:
 *
 * Input: n = 4, a = 2, b = 3
 * Output: 6
 *
 * Constraints:
 *
 * - 1 <= n <= 10^9
 *
 * - 2 <= a, b <= 4 * 10^4
 */
public class Solution0878_NthMagicalNumber_Approach1 {
    public int nthMagicalNumber(int n, int a, int b) {
        int mod = 1_000_000_007;
        long lcm = lcm(a, b);
        long low = Math.min(a, b), high = (long) 1e18;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            long count = mid / a + mid / b - mid / lcm;

            if (count >= n) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return (int) (low % mod);
    }

    private long lcm(int a, int b) {
        return (long) a * b / gcd(a, b);
    }

    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}
