package leetcode.math_bits.lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements.java;

// Problem: Count the Number of Arrays with K Matching Adjacent Elements
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3405 - Count the Number of Arrays with K Matching Adjacent Elements (Hard)
 *
 * You are given three integers n, m, k. A good array arr of size n is defined as follows:
 *
 * - Each element in arr is in the inclusive range [1, m].
 *
 * - Exactly k indices i (where 1 <= i < n) satisfy the condition arr[i - 1] == arr[i].
 *
 * Return the number of good arrays that can be formed.
 *
 * Since the answer may be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 3, m = 2, k = 1
 *
 * Output: 4
 *
 * Explanation:
 *
 * - There are 4 good arrays. They are [1, 1, 2], [1, 2, 2], [2, 1, 1] and [2, 2, 1].
 *
 * - Hence, the answer is 4.
 *
 * Example 2:
 *
 * Input: n = 4, m = 2, k = 2
 *
 * Output: 6
 *
 * Explanation:
 *
 * - The good arrays are [1, 1, 1, 2], [1, 1, 2, 2], [1, 2, 2, 2], [2, 1, 1, 1], [2, 2, 1, 1] and [2, 2, 2, 1].
 *
 * - Hence, the answer is 6.
 *
 * Example 3:
 *
 * Input: n = 5, m = 2, k = 0
 *
 * Output: 2
 *
 * Explanation:
 *
 * - The good arrays are [1, 2, 1, 2, 1] and [2, 1, 2, 1, 2]. Hence, the answer is 2.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - 1 <= m <= 10^5
 *
 * - 0 <= k <= n - 1
 */
public class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1 {

    static final int MOD = (int) 1e9 + 7;
    static final int MX = 100000;
    static long[] fact = new long[MX];
    static long[] invFact = new long[MX];

    static long qpow(long x, int n) {
        long res = 1;
        while (n > 0) {
            if ((n & 1) == 1) {
                res = (res * x) % MOD;
            }
            x = (x * x) % MOD;
            n >>= 1;
        }
        return res;
    }

    static {
        fact[0] = 1;
        for (int i = 1; i < MX; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
        invFact[MX - 1] = qpow(fact[MX - 1], MOD - 2);
        for (int i = MX - 1; i > 0; i--) {
            invFact[i - 1] = (invFact[i] * i) % MOD;
        }
    }

    long comb(int n, int m) {
        return (((fact[n] * invFact[m]) % MOD) * invFact[n - m]) % MOD;
    }

    public int countGoodArrays(int n, int m, int k) {
        return (int) ((((comb(n - 1, k) * m) % MOD) * qpow(m - 1, n - k - 1)) %
            MOD);
    }
}
