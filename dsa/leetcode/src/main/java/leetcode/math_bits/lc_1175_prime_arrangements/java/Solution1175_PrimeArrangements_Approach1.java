package leetcode.math_bits.lc_1175_prime_arrangements.java;

// Problem: Prime Arrangements
// Approach 1/2:  👑 Learn Sieve of Eratosthenes || Beats 100% 0ms
// Source: https://leetcode.com/problems/prime-arrangements/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1175 - Prime Arrangements (Easy)
 *
 * Return the number of permutations of 1 to n so that prime numbers are at prime indices (1-indexed.)
 *
 * (Recall that an integer is prime if and only if it is greater than 1, and cannot be written as a product
 * of two positive integers both smaller than it.)
 *
 * Since the answer may be large, return the answer modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 5
 * Output: 12
 * Explanation: For example [1,2,5,4,3] is a valid permutation, but [5,2,3,4,1] is not because the prime
 * number 5 is at index 1.
 *
 * Example 2:
 *
 * Input: n = 100
 * Output: 682289015
 *
 * Constraints:
 *
 * - 1 <= n <= 100
 */
public class Solution1175_PrimeArrangements_Approach1 {
    static boolean[] isPrime = sieve();
    static int[] prefixPrime = set();

    public static int numPrimeArrangements(int n) {
        int mod = 1_000_000_007;
        long proX = 1;
        long proY = 1;
        int x = prefixPrime[n];
        int y = n - x;

        for (int i = x; i > 1; i--) {
            proX = (proX * i) % mod;
        }
        for (int i = y; i > 1; i--) {
            proY = (proY * i) % mod;
        }
        return (int) ((proX * proY) % mod);
    }

    static boolean[] sieve() {
        boolean[] prime = new boolean[101];
        for (int i = 2; i <= 100; i++) prime[i] = true;

        for (int i = 2; i * i <= 100; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= 100; j += i) {
                    prime[j] = false;
                }
            }
        }
        return prime;
    }

    static int[] set() {
        int[] pp = new int[101];
        for (int i = 2; i <= 100; i++) {
            pp[i] = isPrime[i] ? pp[i - 1] + 1 : pp[i - 1];
        }
        return pp;
    }
}
