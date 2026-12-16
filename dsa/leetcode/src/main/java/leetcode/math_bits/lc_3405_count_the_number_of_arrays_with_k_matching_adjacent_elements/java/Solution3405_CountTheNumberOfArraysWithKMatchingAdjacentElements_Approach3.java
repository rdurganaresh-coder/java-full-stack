package leetcode.math_bits.lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements.java;

// Problem: Count the Number of Arrays with K Matching Adjacent Elements
// Approach 3/3: Beats💯% | JAVA🚀 | With Explanation✨| Combinatorics and Modular Arithmetic💭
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
public class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach3 {
    // Modulo for all calculations
    int mod = 1_000_000_007;

    // Arrays to store factorials and modular inverses
    static long[] revs = new long[100001]; // Not used in this version
    static int[] f = new int[100001];      // Factorials

    // Main function to count good arrays
    public int countGoodArrays(int n, int m, int k) {
        // Base case: factorial[0] = 1
        if (f[0] == 0)
            f[0] = 1;

        // Formula:
        // m               --> choose value for the first element
        // pow(m-1, n-1-k) --> number of ways to keep same value (for n-1-k positions)
        // C(n-1, n-1-k)   --> choose positions to remain the same among (n-1)
        long res = m * pow(m - 1, n - 1 - k) % mod * C(n - 1, n - 1 - k) % mod;
        
        return (int) res;
    }

    // Fast exponentiation: computes (a^b) % mod
    public long pow(int a, int b) {
        long res = 1;
        long base = a;
        while (b > 0) {
            if ((b & 1) == 1)
                res = res * base % mod;
            base = base * base % mod;
            b /= 2;
        }
        return res;
    }

    // Computes nCr % mod using factorial and modular inverse
    public long C(int a, int b) {
        return (long) getF(a) * rev(getF(a - b)) % mod * rev(getF(b)) % mod;
    }

    // Computes factorial with memoization: f[a] = a!
    public long getF(int a) {
        if (f[a] != 0)
            return f[a];
        return f[a] = (int) (getF(a - 1) * a % mod);
    }

    // Modular inverse using Fermat's Little Theorem: a^(-1) ≡ a^(mod - 2)
    public long rev(long a) {
        if (a == 1)
            return a;
        return mod - mod / a * rev(mod % a) % mod;
    }
}
