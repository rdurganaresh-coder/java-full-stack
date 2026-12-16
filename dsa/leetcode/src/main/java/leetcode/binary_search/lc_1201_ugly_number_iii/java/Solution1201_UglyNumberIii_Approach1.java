package leetcode.binary_search.lc_1201_ugly_number_iii.java;

// Problem: Ugly Number III
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/ugly-number-iii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1201 - Ugly Number III (Medium)
 *
 * An ugly number is a positive integer that is divisible by a, b, or c.
 *
 * Given four integers n, a, b, and c, return the n^th ugly number.
 *
 * Example 1:
 *
 * Input: n = 3, a = 2, b = 3, c = 5
 * Output: 4
 * Explanation: The ugly numbers are 2, 3, 4, 5, 6, 8, 9, 10... The 3^rd is 4.
 *
 * Example 2:
 *
 * Input: n = 4, a = 2, b = 3, c = 4
 * Output: 6
 * Explanation: The ugly numbers are 2, 3, 4, 6, 8, 9, 10, 12... The 4^th is 6.
 *
 * Example 3:
 *
 * Input: n = 5, a = 2, b = 11, c = 13
 * Output: 10
 * Explanation: The ugly numbers are 2, 4, 6, 8, 10, 11, 12, 13... The 5^th is 10.
 *
 * Constraints:
 *
 * - 1 <= n, a, b, c <= 10^9
 *
 * - 1 <= a * b * c <= 10^18
 *
 * - It is guaranteed that the result will be in range [1, 2 * 10^9].
 */
public class Solution1201_UglyNumberIii_Approach1 {

    public int nthUglyNumber(int n, int a, int b, int c) {
        // Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        long lab = lcm(a, b);
        long lac = lcm(a, c);
        long lbc = lcm(b, c);
        long labc = lcm(lab, c);

        // Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        long lo = 1,
            hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            if (countUgly(mid, a, b, c, lab, lac, lbc, labc) >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    // Inclusion-exclusion: count the ugly numbers in [1, x].
    private long countUgly(
        long x,
        long a,
        long b,
        long c,
        long lab,
        long lac,
        long lbc,
        long labc
    ) {
        return x / a + x / b + x / c - x / lab - x / lac - x / lbc + x / labc;
    }

    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }
}
