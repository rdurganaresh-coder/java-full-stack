package leetcode.math_bits.lc_2954_count_the_number_of_infection_sequences.java;

// Problem: Count the Number of Infection Sequences
// Approach 1/1: Optimizing Sequence Counting with Combinatorics and Modular Math in Java
// Source: https://leetcode.com/problems/count-the-number-of-infection-sequences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2954 - Count the Number of Infection Sequences (Hard)
 *
 * You are given an integer n and an array sick sorted in increasing order, representing positions of
 * infected people in a line of n people.
 *
 * At each step, one uninfected person adjacent to an infected person gets infected. This process continues
 * until everyone is infected.
 *
 * An infection sequence is the order in which uninfected people become infected, excluding those initially
 * infected.
 *
 * Return the number of different infection sequences possible, modulo 10^9+7.
 *
 * Example 1:
 *
 * Input: n = 5, sick = [0,4]
 *
 * Output: 4
 *
 * Explanation:
 *
 * There is a total of 6 different sequences overall.
 *
 * - Valid infection sequences are [1,2,3], [1,3,2], [3,2,1] and [3,1,2].
 *
 * - [2,3,1] and [2,1,3] are not valid infection sequences because the person at index 2 cannot be infected
 * at the first step.
 *
 * Example 2:
 *
 * Input: n = 4, sick = [1]
 *
 * Output: 3
 *
 * Explanation:
 *
 * There is a total of 6 different sequences overall.
 *
 * - Valid infection sequences are [0,2,3], [2,0,3] and [2,3,0].
 *
 * - [3,2,0], [3,0,2], and [0,3,2] are not valid infection sequences because the infection starts at the
 * person at index 1, then the order of infection is 2, then 3, and hence 3 cannot be infected earlier than
 * 2.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - 1 <= sick.length <= n - 1
 *
 * - 0 <= sick[i] <= n - 1
 *
 * - sick is sorted in increasing order.
 */
public class Solution2954_CountTheNumberOfInfectionSequences {
    static final long MOD = 1_000_000_007;

    long[] fact, invFact;

    // fast power
    long modPow(long a, long b) {
        long res = 1;
        while (b > 0) {
            if ((b & 1) == 1) res = res * a % MOD;
            a = a * a % MOD;
            b >>= 1;
        }
        return res;
    }

    void precompute(int n) {
        fact = new long[n + 1];
        invFact = new long[n + 1];

        fact[0] = 1;
        for (int i = 1; i <= n; i++)
            fact[i] = fact[i - 1] * i % MOD;

        invFact[n] = modPow(fact[n], MOD - 2);
        for (int i = n - 1; i >= 0; i--)
            invFact[i] = invFact[i + 1] * (i + 1) % MOD;
    }

    public int numberOfSequence(int n, int[] sick) {
        int m = sick.length;
        precompute(n);

        long res = fact[n - m];
        long power = 0;

        // first gap
        int gap = sick[0];
        res = res * invFact[gap] % MOD;

        // middle gaps
        for (int i = 1; i < m; i++) {
            gap = sick[i] - sick[i - 1] - 1;
            res = res * invFact[gap] % MOD;
            if (gap > 0) power += gap - 1;
        }

        // last gap
        gap = n - sick[m - 1] - 1;
        res = res * invFact[gap] % MOD;

        res = res * modPow(2, power) % MOD;
        return (int) res;
    }
}
